package com.example.fastfoodservice.dto;

public class Estadisticas {
    public int totalPedidos;
        public double totalMonto;
        public int totalRegistrados;
        public int totalDespachados;
        public int totalCancelados;

    public Estadisticas(int t, double m, int r, int d, int c) {
        this.totalPedidos = t;
        this.totalMonto = m;
        this.totalRegistrados = r;
        this.totalDespachados = d;
        this.totalCancelados = c;
    }
}
