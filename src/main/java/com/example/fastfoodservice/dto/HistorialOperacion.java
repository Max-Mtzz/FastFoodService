package com.example.fastfoodservice.dto;

public class HistorialOperacion {
    String tipoOperacion; // CREAR, CANCELAR, DESPACHAR
    Pedido pedidoAntes;
    Pedido pedidoDespues;

    public HistorialOperacion(String tipoOperacion, Pedido pedidoAntes, Pedido pedidoDespues) {
        this.tipoOperacion = tipoOperacion;
        this.pedidoAntes = pedidoAntes == null ? null : new Pedido(pedidoAntes);
        //Guarda memoria para un nuevo objeto y clona uno por uno los datos creando un nuevo objeto independiente
        this.pedidoDespues = pedidoDespues == null ? null : new Pedido(pedidoDespues);
    }

    public String getTipoOperacion() { 
        return tipoOperacion; 
    }

    public Pedido getPedidoAntes() { 
        return pedidoAntes; 
    }
    
    public Pedido getPedidoDespues() { 
        return pedidoDespues; 
    }
}