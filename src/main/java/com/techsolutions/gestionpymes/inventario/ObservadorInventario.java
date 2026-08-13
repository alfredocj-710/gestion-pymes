package com.techsolutions.gestionpymes.inventario;

// Observer
public interface ObservadorInventario {
    public void actualizar(String producto, int stockActual, int stockMinimo);
}