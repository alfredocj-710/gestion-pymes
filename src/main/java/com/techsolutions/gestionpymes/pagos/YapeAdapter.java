package com.techsolutions.gestionpymes.pagos;

public class YapeAdapter implements PasarelaPago {
    private boolean habilitada = true;

    @Override
    public boolean pagar(double monto) {
        System.out.println("Procesando pago en Yape: S/" + monto);
        return true; // Simulamos que el pago siempre es exitoso
    }

    @Override
    public boolean isHabilitada() {
        return habilitada;
    }

    @Override
    public void setHabilitada(boolean habilitada) {
        this.habilitada = habilitada;
    }
}