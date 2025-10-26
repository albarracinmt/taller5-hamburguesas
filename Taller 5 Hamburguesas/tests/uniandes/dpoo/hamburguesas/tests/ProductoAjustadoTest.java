package uniandes.dpoo.hamburguesas.tests;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.*;

public class ProductoAjustadoTest {

	 private ProductoMenu base;
	    private ProductoAjustado ajustado;

	    @BeforeEach
	    void setUp() {
	        base = new ProductoMenu("Base", 12000);
	        ajustado = new ProductoAjustado(base);
	        ajustado.agregarIngrediente(new Ingrediente("Queso", 2000));
	    }

	    @Test
	    void testPrecio() {
	        assertEquals(14000, ajustado.getPrecio());
	    }

	    @Test
	    void testTexto() {
	        String t = ajustado.generarTextoFactura();
	        assertTrue(t.contains("Base"));
	    }
}
