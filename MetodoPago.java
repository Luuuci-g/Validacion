package com.example.pagos;

// Clase que define un método de pago
public abstract class MetodoPago {
    private String nombre;

    public MetodoPago(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Cada método de pago debe implementar cómo procesa un pago de 'unidades'
    public abstract boolean procesarPago(int unidades);
}