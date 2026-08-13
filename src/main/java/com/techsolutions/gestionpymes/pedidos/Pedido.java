package com.techsolutions.gestionpymes.pedidos;

public class Pedido {
    public String estado = "CREADO";
    public double total = 0;

    public void procesar(double monto) {
        this.estado = "PROCESADO";
        this.total = monto;
    }

    public void aplicarDescuento(double pct) {
        this.total -= (this.total * pct);
    }

    public void cancelar() {
        this.estado = "CANCELADO";
    }

    public PedidoMemento guardar() {
        return new PedidoMemento(estado, total);
    }

    public void restaurar(PedidoMemento m) {
        this.estado = m.estado;
        this.total = m.total;
    }
}