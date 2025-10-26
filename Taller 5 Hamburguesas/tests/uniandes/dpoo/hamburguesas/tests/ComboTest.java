package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Combo;

public class ComboTest {

    private ProductoMenu p1, p2, p3;
    private Combo combo;

    @BeforeEach
    void setUp() {
        p1 = new ProductoMenu("Hamburguesa", 15000);
        p2 = new ProductoMenu("Papas", 5000);
        p3 = new ProductoMenu("Gaseosa", 4000);

        ArrayList<ProductoMenu> items = new ArrayList<>();
        items.add(p1);
        items.add(p2);
        items.add(p3);

        combo = new Combo("Combo 1", 0.10, items);
    }

    @Test
    void testPrecioConDescuento() {
        int suma = p1.getPrecio() + p2.getPrecio() + p3.getPrecio();
        int esperado = (int) Math.round(suma * (1 - 0.10));
        assertEquals(esperado, combo.getPrecio());
    }

    @Test
    void testGenerarTextoFactura() {
        String t = combo.generarTextoFactura();
        assertTrue(t.contains("Combo 1"));
        assertTrue(t.matches("(?s).*\\t\\d+.*"));
    }
}