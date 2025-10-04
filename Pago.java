package com.example.pagos;

// Clase que maneja el pago 
public class Pago {
    // Procesar un pago con método específico
    public boolean hacerPago(MetodoPago metodo, int unidades) {
        if (metodo == null) {
            System.out.println("Método de pago no válido");
            return false;
        }
        if (unidades <= 0) {
            System.out.println("La cantidad debe ser mayor a 0");
            return false;
        }
        System.out.println("Intentando pago con " + metodo.getNombre());
        return metodo.procesarPago(unidades);
    }
}
