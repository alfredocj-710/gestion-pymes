package com.techsolutions.gestionpymes.precios;

public class PrecioDescuento implements EstrategiaPrecio {
    private double porcentaje; // Ej: 0.10 para 10%
    public PrecioDescuento(double porcentaje) { this.porcentaje = porcentaje; }
    public double calcularPrecio(double precioBase) { return precioBase - (precioBase * porcentaje); }
}
