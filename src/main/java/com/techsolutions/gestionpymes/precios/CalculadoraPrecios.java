package com.techsolutions.gestionpymes.precios;


public class CalculadoraPrecios {
    private EstrategiaPrecio estrategia;

    public void setEstrategia(EstrategiaPrecio estrategia) {
        this.estrategia = estrategia;
    }

    public double obtenerPrecioFinal(double precioBase) {
        return estrategia.calcularPrecio(precioBase);
    }
}