package steps;

import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import pages.CheckoutPage;
import pages.CartPage;
import hooks.Hooks;
import pages.InventoryPage;
import pages.LoginPage;

public class CheckoutSteps {

    CartPage cartPage = new CartPage(Hooks.driver);
    CheckoutPage checkoutPage = new CheckoutPage(Hooks.driver);

    @Given("el usuario tiene productos en el carrito")
    public void usuarioTieneProductos() {

        LoginPage loginPage = new LoginPage(Hooks.driver);
        InventoryPage inventoryPage = new InventoryPage(Hooks.driver);

        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addProduct();
        inventoryPage.goToCart();
    }

    @When("el usuario completa el formulario con datos validos")
    public void completarFormulario() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutForm("Juan", "Perez", "12345");
        checkoutPage.clickContinue();
    }

    @When("el usuario intenta continuar sin completar datos")
    public void el_usuario_intenta_continuar_sin_completar_datos() {

        cartPage.clickCheckout();   // entra al checkout
        checkoutPage.clickContinue(); // intenta continuar vacío
    }

    @And("confirma la compra")
    public void confirmarCompra() {
        checkoutPage.clickFinish();
    }

    @Then("debe visualizar mensaje de compra exitosa")
    public void validarCompraExitosa() {
        Assertions.assertTrue(checkoutPage.isSuccessMessageDisplayed());
    }

    @When("el usuario completa nombre y apellido pero no codigo postal")
    public void el_usuario_completa_nombre_y_apellido_pero_no_codigo_postal() {

        cartPage.clickCheckout();

        checkoutPage.ingresarNombre("Maria");
        checkoutPage.ingresarApellido("Huertas");
        checkoutPage.ingresarCodigoPostal("");
        checkoutPage.clickContinue();
    }

    @Then("debe visualizar mensaje de error de checkout")
    public void validarErrorCheckout() {
        Assertions.assertTrue(checkoutPage.isErrorDisplayed());
    }
}