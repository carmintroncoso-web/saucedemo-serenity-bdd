package qa.saucedemo;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DefaultUrl("https://www.saucedemo.com/")
public class PaginaSauceDemo extends PageObject {
    private static final By TITULO = elemento("title");
    private static final By PRODUCTO = elemento("inventory-item");
    private static final By NOMBRE = elemento("inventory-item-name");

    /** Centraliza el acceso a los atributos data-test de la aplicación. */
    private static By elemento(String identificador) {
        return By.cssSelector("[data-test='" + identificador + "']");
    }

    /** Abre la URL configurada en serenity.conf y envía el formulario de acceso. */
    public void ingresar(String usuario, String contrasena) {
        open();
        $(elemento("username")).waitUntilVisible().type(usuario);
        $(elemento("password")).type(contrasena);
        $(elemento("login-button")).click();
        verificarPantalla("Products");
    }

    /** Localiza el botón de un producto por su identificador y lo agrega al carrito. */
    public void agregarProducto(String identificador) {
        $(elemento("add-to-cart-" + identificador)).waitUntilClickable().click();
    }

    /** Verifica el contador antes de abrir la pantalla del carrito. */
    public void abrirCarrito(int cantidadEsperada) {
        assertEquals(String.valueOf(cantidadEsperada),
                $(elemento("shopping-cart-badge")).waitUntilVisible().getText(),
                "Cantidad indicada en el icono del carrito");
        $(elemento("shopping-cart-link")).click();
        verificarPantalla("Your Cart");
    }

    /** Comprueba los nombres y que cada fila indique una unidad. */
    public void verificarCarrito(List<String> nombresEsperados) {
        verificarProductos(nombresEsperados);
        for (WebElement fila : getDriver().findElements(PRODUCTO)) {
            assertEquals("1", fila.findElement(elemento("item-quantity")).getText(),
                    "Cantidad de " + fila.findElement(NOMBRE).getText());
        }
    }

    /** Compara los nombres ordenados para comprobar contenido y cantidad de filas. */
    public void verificarProductos(List<String> nombresEsperados) {
        $(NOMBRE).waitUntilVisible();
        List<String> nombresVisibles = getDriver().findElements(NOMBRE).stream()
                .map(WebElement::getText)
                .sorted()
                .toList();
        assertEquals(nombresEsperados.stream().sorted().toList(), nombresVisibles,
                "Productos visibles");
    }

    /** Completa los campos obligatorios y confirma que se abrió el resumen. */
    public void completarFormulario(String nombre, String apellido, String codigoPostal) {
        $(elemento("checkout")).click();
        verificarPantalla("Checkout: Your Information");
        $(elemento("firstName")).type(nombre);
        $(elemento("lastName")).type(apellido);
        $(elemento("postalCode")).type(codigoPostal);
        $(elemento("continue")).click();
        verificarPantalla("Checkout: Overview");
    }

    /** Confirma el pedido y comprueba que la compra llegó a su pantalla final. */
    public void finalizarCompra() {
        $(elemento("finish")).click();
        verificarPantalla("Checkout: Complete!");
    }

    /** Devuelve el texto que verá la persona compradora al finalizar. */
    public String leerConfirmacion() {
        return $(elemento("complete-header")).waitUntilVisible().getText();
    }

    /** Espera a que el título sea visible y verifica la pantalla actual. */
    private void verificarPantalla(String tituloEsperado) {
        assertEquals(tituloEsperado, $(TITULO).waitUntilVisible().getText(),
                "Título de la pantalla");
    }
}

