package com.example.pagos;

public class Main {
    public static void main(String[] args) {
        Pago pago = new Pago();

        MetodoPago mp = new MercadoPago("Mercado Pago", "usuario@example.com");
        MetodoPago tb = new TransferenciaBancaria("Transferencia", "123456789");
        MetodoPago tc = new TarjetaCredito("Tarjeta Visa", "4111111111111111");

        pago.hacerPago(mp, 5);    // Pago con Mercado Pago
        pago.hacerPago(tb, 3);    // Pago por Transferencia
        pago.hacerPago(tc, 2);    // Pago con Tarjeta de Crédito

        pago.hacerPago(mp, -1);   // Prueba con cantidad inválida
    }
}