package steps;

import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import pages.CartPage;
import pages.LoginPage;
import pages.InventoryPage;
import hooks.Hooks;

public class CartSteps {

    InventoryPage inventoryPage = new InventoryPage(Hooks.driver);
    CartPage cartPage = new CartPage(Hooks.driver);
    LoginPage loginPage = new LoginPage(Hooks.driver);

    @Given("el usuario tiene un producto en el carrito")
    public void el_usuario_tiene_un_producto_en_el_carrito() {
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addFirstProduct();
        inventoryPage.goToCart();
    }

    @Then("el producto debe visualizarse en el carrito")
    public void el_producto_debe_visualizarse_en_el_carrito() {
        inventoryPage.goToCart();
        Assertions.assertTrue(cartPage.isProductDisplayed());
    }

    @When("el usuario elimina el producto del carrito")
    public void el_usuario_elimina_el_producto_del_carrito() {
        cartPage.removeProduct();
    }

    @Then("el carrito debe quedar vacio")
    public void el_carrito_debe_quedar_vacio() {
        Assertions.assertTrue(cartPage.isCartEmpty());
    }

    @When("el usuario intenta hacer checkout sin productos")
    public void checkoutSinProductos() {
        inventoryPage.goToCart();
        cartPage.clickCheckout();
    }

    @Then("debe navegar a la pagina de checkout")
    public void validarCheckoutPage() {
        Assertions.assertTrue(
                Hooks.driver.getCurrentUrl().contains("checkout-step-one")
        );
    }
}