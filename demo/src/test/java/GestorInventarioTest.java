import com.gestorinventario.GestorInventario;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GestorInventarioTest {
    @Test
    void calcularPrecioFinalDescuentosValidosEInvalidos() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        double sinDescuento = gestor.calcularPrecioFinal(200.0, 0.0, false);
        double descuentoTotal = gestor.calcularPrecioFinal(200.0, 100.0, false);
        double clienteFrecuente = gestor.calcularPrecioFinal(100.0, 20.0, true);

        // Assert
        assertEquals(200.0, sinDescuento);
        assertEquals(0.0, descuentoTotal);
        assertEquals(76.0, clienteFrecuente);
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, -10.0, false));
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, 150.0, false));
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(-1.0, 10.0, false));
    }

    @Test
    void hayStockSuficienteCasosNormalesYLimite() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        boolean stockExacto = gestor.hayStockSuficiente(10, 10);
        boolean stockMayor = gestor.hayStockSuficiente(15, 10);
        boolean stockMenor = gestor.hayStockSuficiente(5, 10);
        boolean cantidadCero = gestor.hayStockSuficiente(10, 0);
        boolean stockNegativo = gestor.hayStockSuficiente(-1, 5);

        // Assert
        assertTrue(stockExacto);
        assertTrue(stockMayor);
        assertFalse(stockMenor);
        assertFalse(cantidadCero);
        assertFalse(stockNegativo);
    }

    @Test
    void generarCodigoLoteCategoriaYNumeroValidosEInvalidos() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        String codigoNormal = gestor.generarCodigoLote("  elec ", 7);
        String categoriaNula = gestor.generarCodigoLote(null, 7);
        String categoriaVacia = gestor.generarCodigoLote("   ", 7);

        // Assert
        assertEquals("ELEC-7", codigoNormal);
        assertNull(categoriaNula);
        assertNull(categoriaVacia);
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("ELEC", 0));
        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("ELEC", -5));
    }
}
