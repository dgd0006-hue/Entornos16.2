package tests;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.LoginPage;
import pages.InventoryPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InventoryTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        loginPage.loginCompleto("standard_user", "secret_sauce");

        inventoryPage = new InventoryPage(driver);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void anadirUnProductoAlCarrito() {
        inventoryPage.anadirProductoAlCarrito("Sauce Labs Backpack");

        assertEquals("1", inventoryPage.obtenerNumeroProductosCarrito());
    }

    @Test
    public void anadirDosProductosAlCarrito() {
        inventoryPage.anadirProductoAlCarrito("Sauce Labs Backpack");
        inventoryPage.anadirProductoAlCarrito("Sauce Labs Bike Light");

        assertEquals("2", inventoryPage.obtenerNumeroProductosCarrito());
    }

    @Test
    public void botonCambiaTrasAnadirProducto() {
        inventoryPage.anadirProductoAlCarrito("Sauce Labs Backpack");

        assertTrue(inventoryPage.botonRemoveVisibleParaProducto("Sauce Labs Backpack"));
    }
}
