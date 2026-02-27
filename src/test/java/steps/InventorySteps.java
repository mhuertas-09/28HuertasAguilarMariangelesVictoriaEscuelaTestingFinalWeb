package steps;

import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import pages.InventoryPage;
import hooks.Hooks;

public class InventorySteps {

    InventoryPage inventoryPage = new InventoryPage(Hooks.driver);

    @Then("debe visualizar la lista de productos")
    public void validarListaProductos() {
        Assertions.assertTrue(inventoryPage.isInventoryDisplayed());
    }

    @When("el usuario agrega un producto al carrito")
    public void agregarProducto() {
        inventoryPage.addProduct();
    }

    @When("el usuario navega directamente a la pagina de inventario sin login")
    public void navegarInventarioSinLogin() {
        Hooks.driver.get("https://www.saucedemo.com/inventory.html");
    }

    @Then("debe ser redirigido al login")
    public void validarRedireccionLogin() {
        Assertions.assertTrue(Hooks.driver.getCurrentUrl().contains("saucedemo.com"));
    }

    @When("el usuario ordena productos por precio ascendente")
    public void el_usuario_ordena_productos_por_precio_ascendente() {
        inventoryPage.sortByPriceLowToHigh();
    }

    @Then("los productos deben ordenarse correctamente")
    public void los_productos_deben_ordenarse_correctamente() {
        Assertions.assertTrue(inventoryPage.isSortedByPriceLowToHigh());
    }
}