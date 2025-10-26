package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.nio.file.*;
import org.junit.jupiter.api.io.TempDir;
import uniandes.dpoo.hamburguesas.mundo.*;

public class PedidoTest {

    private Pedido pedido;

    @BeforeEach
    void setUp() {
        pedido = new Pedido("Cliente", "Calle 1");
    }

    @Test
    void testTotal() {
        pedido.agregarProducto(new ProductoMenu("Hamburguesa", 10000));
        pedido.agregarProducto(new ProductoMenu("Papas", 5000));
        assertTrue(pedido.getPrecioTotalPedido() >= 15000);
    }

    @Test
    void testTextoFactura() {
        pedido.agregarProducto(new ProductoMenu("Hamburguesa", 10000));
        String t = pedido.generarTextoFactura();
        assertTrue(t.contains("Cliente"));
        assertTrue(t.contains("Hamburguesa"));
    }

    @TempDir Path tmp;

    @Test
    void testGuardarFactura() throws Exception {
        pedido.agregarProducto(new ProductoMenu("Hamburguesa", 10000));
        Path f = tmp.resolve("factura.txt");
        pedido.guardarFactura(f.toFile());
        assertTrue(Files.exists(f));
        assertTrue(Files.readString(f).contains("Cliente"));
    }
}