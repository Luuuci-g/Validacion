package com.example.pagos;

// Pago con Mercado Pago
public class MercadoPago extends MetodoPago {
    private String email;

    public MercadoPago(String nombre, String email) {
        super(nombre);
        this.email = email;
    }

    @Override
    public boolean procesarPago(int unidades) {
        if (unidades > 0 && email.contains("@")) {
            System.out.println("Pagando " + unidades + " unidades con Mercado Pago (email: " + email + ")");
            return true;
        }
        System.out.println("Error en pago con Mercado Pago");
        return false;
    }
}
