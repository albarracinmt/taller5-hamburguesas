package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.nio.file.*;
import java.io.File;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;

public class RestauranteTest {

    private Restaurante r;
    private Path data;

    @BeforeEach
    void setUp() {
        r = new Restaurante();
        data = Paths.get(System.getProperty("user.dir"), "data");
    }

    @Test
    void testCargaArchivos() throws Exception {
        File ingredientes = data.resolve("ingredientes.txt").toFile();
        File menu        = data.resolve("menu.txt").toFile();
        File combos      = data.resolve("combos.txt").toFile();

        r.cargarInformacionRestaurante(ingredientes, menu, combos);

        assertFalse(r.getMenuBase().isEmpty());
        assertNotNull(r.getIngredientes());
        assertNotNull(r.getCombos());
    }

    @Test
    void testFlujoPedido() throws Exception {
        testCargaArchivos();

        r.iniciarPedido("Cliente", "Calle 1");
        r.getPedidoEnCurso().agregarProducto(r.getMenuBase().get(0));
        r.cerrarYGuardarPedido();

        assertNull(r.getPedidoEnCurso());
    }
}