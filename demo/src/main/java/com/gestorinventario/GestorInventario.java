package com.gestorinventario;

/**
 * Concentra las reglas de negocio del módulo de inventario: cálculo de precios
 * con descuento, verificación de existencias y generación de códigos de lote.
 *
 * @author Rodrigo Irineo Yupit Colli
 * @version 1.1
 */
public class GestorInventario {

    /**
     * Calcula el precio final de un producto aplicando primero el descuento
     * porcentual y, después, el beneficio de cliente frecuente.
     *
     * @param precioBase          precio original del producto; debe ser mayor
     *                            o igual a cero
     * @param porcentajeDescuento descuento a aplicar expresado en porcentaje
     *                            debe estar entre 0 y 100, ambos incluidos
     * @param esClienteFrecuente  {@code true} si el cliente tiene derecho al
     *                            5 % adicional
     * @return el precio final tras aplicar los descuentos
     * @throws IllegalArgumentException si {@code precioBase} es negativo o si
     *                                  {@code porcentajeDescuento} está fuera
     *                                  del rango 0-100
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Indica si las existencias alcanzan para surtir un pedido.
     *
     * @param stockActual        unidades disponibles en inventario
     * @param cantidadSolicitada unidades que pide el cliente; debe ser mayor
     *                           que cero para que el pedido sea válido
     * @return {@code true} si {@code stockActual >= cantidadSolicitada} y los
     *         datos son coherentes; {@code false} en cualquier otro caso
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera el código identificador de un lote con el formato
     * {@code CATEGORIA-NUMERO}.
     *
     * @param categoria categoría del producto; puede ser {@code null} o estar
     *                  en blanco
     * @param numero    consecutivo del lote; debe ser mayor que cero
     * @return el código del lote (por ejemplo, {@code "ELEC-7"}), o
     *         {@code null} si la categoría es nula o está en blanco
     * @throws IllegalArgumentException si la categoría es válida pero
     *                                  {@code numero} es menor o igual a cero
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El numero de lote debe ser mayor que cero");
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}