package com.techsolutions.gestionpymes.pagos;

public class PayPalAdapter implements PasarelaPago {
    private boolean habilitada = true;
    private PayPalSDK sdk = new PayPalSDK();

    @Override
    public boolean pagar(double monto) {
        return sdk.processPayment(monto).equals("PAYMENT_SUCCESS_PAYPAL");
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