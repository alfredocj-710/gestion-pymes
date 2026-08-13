package com.techsolutions.gestionpymes.pagos;

public class PlinAdapter implements PasarelaPago {
    private boolean habilitada = true;

    @Override
    public boolean pagar(double monto) {
        System.out.println("Procesando pago en Plin: S/" + monto);
        return true; // Simulamos éxito
    }

    @Override
    public boolean isHabilitada() { return habilitada; }

    @Override
    public void setHabilitada(boolean habilitada) { this.habilitada = habilitada; }
}