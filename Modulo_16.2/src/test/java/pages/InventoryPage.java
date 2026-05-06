package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private WebDriver driver;

    private By contadorCarrito = By.className("shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void anadirProductoAlCarrito(String nombreProducto) {
        String idBoton = "add-to-cart-" + nombreProducto
                .toLowerCase()
                .replace(" ", "-");

        driver.findElement(By.id(idBoton)).click();
    }

    public String obtenerNumeroProductosCarrito() {
        return driver.findElement(contadorCarrito).getText();
    }

    public boolean apareceTextoEnPantalla(String texto) {
        return driver.getPageSource().contains(texto);
    }

    public boolean botonRemoveVisibleParaProducto(String nombreProducto) {
        String idBoton = "remove-" + nombreProducto
                .toLowerCase()
                .replace(" ", "-");

        return driver.findElement(By.id(idBoton)).isDisplayed();
    }
}
