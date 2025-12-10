package com.example.fastfoodservice.response;

import com.example.fastfoodservice.dto.Pedido;

public class apiMessage {

    public String mensaje;
    public Pedido pedido;

    public apiMessage(String mensaje, Pedido pedido) {
        this.mensaje = mensaje;
        this.pedido = pedido;
    }
 
}
