package com.example.pagos;

// Pago con Tarjeta de Crédito
public class TarjetaCredito extends MetodoPago {
    private String numeroTarjeta;

    public TarjetaCredito(String nombre, String numeroTarjeta) {
        super(nombre);
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public boolean procesarPago(int unidades) {
        if (unidades > 0 && numeroTarjeta.length() > 10) {
            System.out.println("Pagando " + unidades + " unidades con Tarjeta de Crédito (" + ocultarTarjeta(numeroTarjeta) + ")");
            return true;
        }
        System.out.println("Error en pago con Tarjeta de Crédito");
        return false;
    }

    private String ocultarTarjeta(String tarjeta) {
        return "** ** ** " + tarjeta.substring(tarjeta.length() - 4);
    }
}
