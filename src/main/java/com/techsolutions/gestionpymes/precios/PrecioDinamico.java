package com.techsolutions.gestionpymes.precios;


public class PrecioDinamico implements EstrategiaPrecio {
    private double factorDemanda; // Ej: 1.2 si hay alta demanda
    public PrecioDinamico(double factorDemanda) { this.factorDemanda = factorDemanda; }
    public double calcularPrecio(double precioBase) { return precioBase * factorDemanda; }
}