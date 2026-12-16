package qa.saucedemo;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PasosCompra {
    // Serenity inyecta la página con el navegador que administra para el escenario.
    private PaginaSauceDemo tienda;

    private record Producto(String id, String nombre) {}
    private static final List<Producto> PRODUCTOS = List.of(
            new Producto("sauce-labs-backpack", "Sauce Labs Backpack"),
            new Producto("sauce-labs-bike-light", "Sauce Labs Bike Light"));
    private static final List<String> NOMBRES = PRODUCTOS.stream().map(Producto::nombre).toList();

    // Cada anotación enlaza un paso en español del escenario con código ejecutable.
    @Dado("que ingreso a SauceDemo con {string} y {string}")
    public void ingreso(String usuario, String contrasena) {
        tienda.ingresar(usuario, contrasena);
    }

    @Cuando("agrego dos productos al carrito")
    public void agregoDosProductos() {
        for (Producto producto : PRODUCTOS) {
            tienda.agregarProducto(producto.id());
        }
    }

    @Y("abro el carrito")
    public void abroElCarrito() {
        tienda.abrirCarrito(PRODUCTOS.size());
    }

    @Entonces("veo una unidad de cada producto seleccionado")
    public void verificoElCarrito() {
        tienda.verificarCarrito(NOMBRES);
    }

    @Cuando("completo mis datos de compra con {string}, {string} y {string}")
    public void completoMisDatos(String nombre, String apellido, String codigoPostal) {
        tienda.completarFormulario(nombre, apellido, codigoPostal);
    }

    @Entonces("el resumen incluye los dos productos seleccionados")
    public void verificoElResumen() {
        tienda.verificarProductos(NOMBRES);
    }

    @Cuando("finalizo la compra")
    public void finalizoLaCompra() {
        tienda.finalizarCompra();
    }

    @Entonces("veo la confirmación {string}")
    public void verificoLaConfirmacion(String esperado) {
        String visible = tienda.leerConfirmacion().strip();
        // SauceDemo puede mostrar mayúsculas distintas y una exclamación final.
        String normalizado = visible.endsWith("!") ? visible.substring(0, visible.length() - 1) : visible;
        assertTrue(esperado.equalsIgnoreCase(normalizado),
                () -> "Confirmación esperada: " + esperado + " | Visible: " + visible);
    }
}

