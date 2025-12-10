package com.example.fastfoodservice.response;

import com.example.fastfoodservice.dto.Pedido;

public class RollbackResult {
    public String operacionRevertida;
    public Pedido pedido;

    //Se devuelve una copia del pedido para evitar modificar el original
    public RollbackResult(String op, Pedido p) {
        this.operacionRevertida = op;
        this.pedido = new Pedido(p);
    }
}
