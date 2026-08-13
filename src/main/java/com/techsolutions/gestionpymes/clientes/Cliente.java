package com.techsolutions.gestionpymes.clientes;

public class Cliente {
    private String documento;
    private String nombre;

    public Cliente(String documento, String nombre) {
        this.documento = documento;
        this.nombre = nombre;
    }

    public String getDocumento() { return documento; }
    public String getNombre() { return nombre; }
}