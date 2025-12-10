package com.example.fastfoodservice.dto;

public class Pedido {
    
    //Identificador unico del pedido
    int id;
    //Nombre del cliente que realizo el pedido
    String nombreCliente;
    //Descripción del pedido
    String descripcion;
    //Monto total del pedido
    double monto;
    //Estado actual del pedido REGISTRADO, DESPACHADO, CANCELADO
    String estado;

    //Constructor principal que inicializa todos los atributos del pedido
    public Pedido(int id, String nombreCliente, String descripcion, double monto, String estado) {
        this.id = id;
        this.nombreCliente = nombreCliente;
        this.descripcion = descripcion;
        this.monto = monto;
        this.estado = estado;
    }

    //Constructor copia que crea un nuevo Pedido a partir de otro Pedido
    //Sirve para guardar una copia del estado de un pedido para rollback
    public Pedido(Pedido p) {
        this.id = p.id;
        this.nombreCliente = p.nombreCliente;
        this.descripcion = p.descripcion;
        this.monto = p.monto;
        this.estado = p.estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
}