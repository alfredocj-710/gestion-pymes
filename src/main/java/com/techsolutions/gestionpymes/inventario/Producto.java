package com.techsolutions.gestionpymes.inventario;

import java.util.ArrayList;
import java.util.List;

public class Producto {
    private String nombre;
    private int stock;
    private int stockMinimo;
    private double precio; // NUEVO ATRIBUTO
    private List<ObservadorInventario> observadores = new ArrayList<>();

    public Producto(String nombre, int stock, int stockMinimo, double precio) {
        this.nombre = nombre;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
        this.precio = precio;
    }

    public void agregarObservador(ObservadorInventario o) {
        observadores.add(o);
    }

    public void setStock(int nuevoStock) {
        this.stock = nuevoStock;
        if (this.stock < this.stockMinimo) {
            notificarObservadores();
        }
    }

    private void notificarObservadores() {
        for (ObservadorInventario o : observadores) {
            o.actualizar(nombre, stock, stockMinimo);
        }
    }

    // Getters
    public String getNombre() { return nombre; }
    public int getStock() { return stock; }
    public int getStockMinimo() { return stockMinimo; }
    public double getPrecio() { return precio; } // NUEVO

    // Setters
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }
    public void setPrecio(double precio) { this.precio = precio; } // NUEVO
}