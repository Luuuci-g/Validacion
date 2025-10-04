package com.example.pagos;

// Pago por Transferencia Bancaria
public class TransferenciaBancaria extends MetodoPago {
    private String cuenta;

    public TransferenciaBancaria(String nombre, String cuenta) {
        super(nombre);
        this.cuenta = cuenta;
    }

    @Override
    public boolean procesarPago(int unidades) {
        if (unidades > 0 && cuenta != null) {
            System.out.println("Pagando " + unidades + " unidades por Transferencia Bancaria (cuenta: " + cuenta + ")");
            return true;
        }
        System.out.println("Error en pago por Transferencia Bancaria");
        return false;
    }
}
