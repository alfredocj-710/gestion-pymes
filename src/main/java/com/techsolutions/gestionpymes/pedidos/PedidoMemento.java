package com.techsolutions.gestionpymes.pedidos;

public class PedidoMemento {
    public String estado;
    public double total;

    public PedidoMemento(String estado, double total) {
        this.estado = estado;
        this.total = total;
    }
}