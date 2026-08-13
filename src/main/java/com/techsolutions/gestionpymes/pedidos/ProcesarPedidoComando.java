package com.techsolutions.gestionpymes.pedidos;

public class ProcesarPedidoComando implements ComandoPedido {
    private Pedido pedido;
    private PedidoMemento memento;
    private double monto;

    public ProcesarPedidoComando(Pedido p, double monto) {
        this.pedido = p;
        this.monto = monto;
    }

    public void ejecutar() {
        this.memento = pedido.guardar(); // Guarda estado antes de cambiar
        pedido.procesar(monto);
    }

    public void deshacer() {
        if (memento != null) pedido.restaurar(memento);
    }
}