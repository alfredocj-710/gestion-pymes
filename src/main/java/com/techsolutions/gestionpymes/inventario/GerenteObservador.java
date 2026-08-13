package com.techsolutions.gestionpymes.inventario;

// Observadores Concretos
public class GerenteObservador implements ObservadorInventario {
    public void actualizar(String p, int sA, int sM) {
        System.out.println("ALERTA GERENTE: El producto " + p + " tiene stock " + sA + " (Mínimo: " + sM + ")");
    }
}