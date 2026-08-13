package com.techsolutions.gestionpymes.pagos;

public interface PasarelaPago {
    boolean pagar(double monto);
    boolean isHabilitada();
    void setHabilitada(boolean habilitada);
}