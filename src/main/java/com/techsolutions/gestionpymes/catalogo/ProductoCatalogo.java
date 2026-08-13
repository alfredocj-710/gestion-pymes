package com.techsolutions.gestionpymes.catalogo;

import java.util.List;
import java.util.NoSuchElementException;

// Producto
public class ProductoCatalogo {
    private String id;
    private String nombre;
    public ProductoCatalogo(String id, String nombre) { this.id = id; this.nombre = nombre; }
    public String getNombre() { return nombre; }
}