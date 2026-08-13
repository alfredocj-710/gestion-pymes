package com.techsolutions.gestionpymes.reportes;

public class ReporteProxy {
    private ReporteFinancieroReal reporteReal;
    private String rolUsuario;
    private String resumenFinanciero;

    public ReporteProxy(String rolUsuario, String resumenFinanciero) {
        this.rolUsuario = rolUsuario;
        this.resumenFinanciero = resumenFinanciero;
    }

    public String generarReporte() {
        if ("GERENTE".equals(rolUsuario) || "CONTADOR".equals(rolUsuario) || "ADMINISTRADOR".equals(rolUsuario)) {
            if (reporteReal == null) {
                reporteReal = new ReporteFinancieroReal(resumenFinanciero);
            }
            return reporteReal.generarReporte();
        } else {
            throw new SecurityException("Acceso denegado. Rol no autorizado.");
        }
    }
}