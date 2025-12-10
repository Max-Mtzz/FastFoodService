package com.example.fastfoodservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fastfoodservice.dto.Pedido;
import com.example.fastfoodservice.dto.PedidoRequest;
import com.example.fastfoodservice.response.RollbackResult;
import com.example.fastfoodservice.response.apiMessage;
import com.example.fastfoodservice.response.totalMontoResponse;
import com.example.fastfoodservice.service.PedidoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


//Indica que esta clase es un controlador REST
@RestController
//Define la ruta base para los endpoints de este controlador
@RequestMapping("/api/pedidos")
public class PedidoController {

    //Inyección del servicio
    private final PedidoService service;

    //Constructor que recibe el servicio por inyección de dependencias
    public PedidoController(PedidoService service){
        this.service = service;
    }

    //Endpoint para crear un nuevo pedido
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody PedidoRequest request){
        //Se manda la petición al servicio para crear el pedido
        Pedido p = service.crearPedido(request);

        //Se retorna la respuesta con código 201 (CREATED)
        return ResponseEntity.status(HttpStatus.CREATED).body(p);
    }

    //Endpoint para listar todos los pedidos
    @GetMapping
    public ResponseEntity<?> listar(){
        //Se obtienen todos los pedidos del servicio
        Pedido[] arr = service.listarPedidos();

        //Se retorna la lista con código 200 (OK)
        return ResponseEntity.ok(arr);
    }

    // Endpoint para obtener un pedido por su id
    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable int id){
        //Se busca el pedido por su id
        Pedido p = service.obtenerId(id);

        //Se retorna el pedido encontrado
        return ResponseEntity.ok(p);
    }    

    //Endpoint para cancelar un pedido por su id
    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelar(@PathVariable int id){
        //Se cancela el pedido desde el servicio
        Pedido p = service.cancelarPedido(id);

        //Se retorna un mensaje junto con el pedido cancelado
        return ResponseEntity.ok(new apiMessage("Pedido cancelado correctamente ",p));
    }

    //Endpoint para despachar el siguiente pedido en la cola
    @PostMapping("/despachar")
    public ResponseEntity<?> despacharSiguiente(){
        //Se despacha el siguiente pedido disponible
        Pedido p = service.despachar();

        //Se retorna un mensaje junto con el pedido despachado
        return ResponseEntity.ok(new apiMessage("Pedido despachado correctamente ",p));
    }

    //Endpoint para obtener estadísticas de los pedidos
    @GetMapping("/estadisticas")
    public ResponseEntity<?> estadisticas(){
        //Se retornan las estadísticas calculadas por el servicio
        return ResponseEntity.ok(service.estadisticas());
    }

    //Endpoint para obtener el total del monto usando recursividad
    @GetMapping("/total")
    public ResponseEntity<?> total() {
        //Se construye un objeto con el total recursivo y se muestra
        return ResponseEntity.ok(new totalMontoResponse(service.totalRecursivo()));
    }

    //Endpoint para hacer rollback de la última operación
    @PostMapping("/rollback")
    public ResponseEntity<?> rollback(){
        //Se ejecuta el rollback desde el servicio
        RollbackResult res = service.rollbackUltima();

        //Se retorna el resultado del rollback
        return ResponseEntity.ok(res);
    }
}