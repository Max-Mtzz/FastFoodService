package com.example.fastfoodservice.service;

import org.springframework.stereotype.Service;

import com.example.fastfoodservice.datastructure.ArrayQueue;
import com.example.fastfoodservice.datastructure.ArrayStack;
import com.example.fastfoodservice.datastructure.SinglyLinkedList;
import com.example.fastfoodservice.dto.Estadisticas;
import com.example.fastfoodservice.dto.HistorialOperacion;
import com.example.fastfoodservice.dto.Pedido;
import com.example.fastfoodservice.dto.PedidoRequest;
import com.example.fastfoodservice.response.BadRequestException;
import com.example.fastfoodservice.response.NotFoundException;
import com.example.fastfoodservice.response.RollbackResult;

//Indica que esta clase es un servicio
@Service
public class PedidoService {

    //Lista enlazada que almacena los pedidos
    private final SinglyLinkedList lista = new SinglyLinkedList();

    //Cola que gestiona el orden de despacho de los pedidos
    private final ArrayQueue cola = new ArrayQueue(8);

    //Pila que almacena el historial de operaciones
    private final ArrayStack stack = new ArrayStack(16);

    //Variable que permite generar IDs para los pedidos
    private int nextId = 1;

    //Método sincronizado para generar un nuevo ID
    private synchronized int generatedId() {
        return nextId++;
    }

    //Crear Pedido
    public Pedido crearPedido(PedidoRequest request) {

        //Validación si el nombre del cliente no esta vacío
        if (request.getNombreCliente() == null || request.getNombreCliente().trim().isEmpty()) {
            throw new BadRequestException("El nombre del cliente no debe estar vacío");
        }

        //Validación si la descripcion no esta vacía
        if (request.getDescripcion() == null || request.getDescripcion().trim().isEmpty()) {
            throw new BadRequestException("La descripción no puede estar vacía");
        }

        //Validación si el monto no es mayor a 0
        if (request.getMonto() <= 0) {
            throw new BadRequestException("El monto debe ser mayor a 0");
        }

        //Creamos un nuevo pedido con los datos recibidos
        Pedido p = new Pedido(
                generatedId(),
                request.getNombreCliente(),
                request.getDescripcion(),
                request.getMonto(),
                "REGISTRADO");

        //Agregamos el pedido a la lista principal
        lista.add(p);
        //Agregamos el pedido a la cola de despacho
        cola.offer(p);
        //Guardamos la operación en el historial
        stack.push(new HistorialOperacion("CREAR", null, p));

        //Retornamos el pedido
        return p;
    }

    //Método para devolver todos los pedidos como arreglo
    public Pedido[] listarPedidos() {
        return lista.toArray();
    }

    //Método para buscar un pedido por su ID
    public Pedido obtenerId(int id) {
        Pedido p = lista.findById(id);

        //Si no existe el pedido se lanza excepción 404
        if (p == null) {
            throw new NotFoundException("Pedido no encontrado: " + id);
        }
        return p;
    }

    //Método para cancelar un pedido por ID
    public Pedido cancelarPedido(int id) {

        //Buscamos el pedido en la lista
        Pedido p = lista.findById(id);

        //Si no existe se lanza excepción
        if (p == null) {
            throw new NotFoundException("Pedido no encontrado: " + id);
        }

        //Se crea una copia del pedido antes del cambio
        Pedido antes = new Pedido(p);

        //Se cambia el estado del pedido a CANCELADO
        p.setEstado("CANCELADO");

        //Se elimina el pedido de la cola de despacho
        cola.removeById(id);

        //Se guarda la operación en el historial
        stack.push(new HistorialOperacion("CANCELAR", antes, p));

        return p;
    }

    //Despacha el siguiente pedido en la cola
    public Pedido despachar() {

        //Si la cola está vacía no hay pedidos para despachar
        if (cola.isEmpty()) {
            throw new BadRequestException("No hay pedidos por despachar");
        }

        //Se obtiene el siguiente pedido en la cola
        Pedido p = cola.poll();

        //Validación adicional por si las moscas
        if (p == null) {
            throw new BadRequestException("No hay pedidos por despachar");
        }

        //Se crea una copia del pedido antes del despacho
        Pedido antes = new Pedido(p);

        //Se cambia el estado del pedido a DESPACHADO
        p.setEstado("DESPACHADO");

        //Se registra la operación en la pila de historial
        stack.push(new HistorialOperacion("DESPACHAR", antes, p));

        return p;
    }

    //Método para generar estadisticas del sistema
    public Estadisticas estadisticas() {

        //Se obtienen todos los pedidos en un arreglo
        Pedido[] arr = lista.toArray();

        int totalPedidos = arr.length;
        double totalMonto = 0.0;
        int reg = 0;
        int desp = 0;
        int canc = 0;

        //Se recorren todos los pedidos
        for (Pedido pedido : arr) {
            totalMonto += pedido.getMonto();

            //Se cuenta el total por estado
            switch (pedido.getEstado()) {
                case "REGISTRADO": 
                    reg++; 
                break;
                case "DESPACHADO": 
                    desp++; 
                break;
                case "CANCELADO": 
                    canc++; 
                break;
            }
        }

        //Se regresa un objeto con las estadisticas calculadas
        return new Estadisticas(totalPedidos, totalMonto, reg, desp, canc);
    }

    //Calcula el monto total usando el método recursivo
    public double totalRecursivo() {
        return lista.montoTotal();
    }

    //Revierte la ultima operación realizada
    public RollbackResult rollbackUltima() {

        //Si no hay operaciones en el historial, no se puede revertir
        if (stack.isEmpty()) {
            throw new BadRequestException("No hay operaciones para revertir");
        }

        //Se obtiene la ultima operación realizada
        HistorialOperacion op = stack.pop();
        String tipo = op.getTipoOperacion();

        //Si la operación fue un CREAR
        if ("CREAR".equals(tipo)) {
            Pedido creado = op.getPedidoDespues();

            //Se elimina el pedido de la lista y de la cola
            lista.remove(creado.getId());
            cola.removeById(creado.getId());

            return new RollbackResult(tipo, creado);

        //Si la operación fue un CANCELAR
        } else if ("CANCELAR".equals(tipo)) {

            Pedido antes = op.getPedidoAntes();
            Pedido p = lista.findById(antes.getId());

            //Validamos que el pedido no este vacío
            if (p == null) {
                throw new NotFoundException("Pedido no encontrado al revertir CANCELAR" + antes.getId());
            }

            //Se regresa el estado anterior
            p.setEstado(antes.getEstado());

            //Si vuelve a ser valido para la cola se reencola
            if ("REGISTRADO".equals(p.getEstado())) {
                cola.offer(p);
            }

            return new RollbackResult(tipo, p);

        //Si la operación fue un DESPACHAR
        } else if ("DESPACHAR".equals(tipo)) {

            Pedido antes = op.getPedidoAntes();
            Pedido p = lista.findById(antes.getId());

            if (p == null) {
                throw new NotFoundException("Pedido no encontrado al revertir DESPACHAR " + antes.getId());
            }

            //Se restaura el estado anterior
            p.setEstado(antes.getEstado());

            //Se reencola si corresponde
            if ("REGISTRADO".equals(p.getEstado())) {
                cola.offer(p);
            }

            return new RollbackResult(tipo, p);

        } else {
            throw new BadRequestException("Tipo de operación desconocida: " + tipo);
        }
    }
}