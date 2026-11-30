package com.gestorinventario;

public class Main {
    public static void main(String[] args) {
        GestorInventario inventario = new GestorInventario();

        double finalprecio = inventario.calcularPrecioFinal(1000, 0.7, false);
        System.out.println(finalprecio);
    }
}