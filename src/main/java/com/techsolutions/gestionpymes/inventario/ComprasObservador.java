package com.techsolutions.gestionpymes.inventario;

public class ComprasObservador implements ObservadorInventario {
    public void actualizar(String p, int sA, int sM) {
        System.out.println("ALERTA COMPRAS: Generar orden de compra para " + p);
    }
}