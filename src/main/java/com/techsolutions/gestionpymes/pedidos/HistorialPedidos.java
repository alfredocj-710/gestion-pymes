package com.techsolutions.gestionpymes.pedidos;

import java.util.Stack;

public class HistorialPedidos {
    private Stack<ComandoPedido> historial = new Stack<>();

    public void ejecutarComando(ComandoPedido cmd) {
        cmd.ejecutar();
        historial.push(cmd);
    }

    public void deshacerUltimoComando() {
        if (!historial.isEmpty()) {
            historial.pop().deshacer();
        }
    }
}