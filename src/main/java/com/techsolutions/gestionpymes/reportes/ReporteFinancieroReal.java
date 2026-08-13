package com.techsolutions.gestionpymes.reportes;

public class ReporteFinancieroReal {
    private String resumenFinanciero;

    public ReporteFinancieroReal(String resumenFinanciero) {
        this.resumenFinanciero = resumenFinanciero;
    }

    public String generarReporte() {
        return resumenFinanciero;
    }
}