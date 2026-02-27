package steps;

import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import pages.LoginPage;
import pages.InventoryPage;
import hooks.Hooks;

public class LoginSteps {

    LoginPage loginPage = new LoginPage(Hooks.driver);
    InventoryPage inventoryPage = new InventoryPage(Hooks.driver);

    @Given("el usuario inicia sesion correctamente")
    public void el_usuario_inicia_sesion_correctamente() {
        loginPage.login("standard_user", "secret_sauce");
        Assertions.assertTrue(inventoryPage.isInventoryDisplayed());
    }

    @When("el usuario ingresa credenciales validas")
    public void loginValido() {
        loginPage.login("standard_user", "secret_sauce");
    }

    @When("el usuario ingresa usuario bloqueado")
    public void el_usuario_ingresa_usuario_bloqueado() {
        loginPage.login("locked_out_user", "secret_sauce");
    }

    @When("el usuario ingresa password incorrecto")
    public void el_usuario_ingresa_password_incorrecto() {
        loginPage.login("standard_user", "password_incorrecto");
    }

    @When("el usuario intenta iniciar sesion sin credenciales")
    public void el_usuario_intenta_iniciar_sesion_sin_credenciales() {
        loginPage.login("", "");
    }

    @Then("debe visualizar el inventario")
    public void validarInventario() {
        Assertions.assertTrue(inventoryPage.isInventoryDisplayed());
    }

    @Then("debe visualizar mensaje de error de login")
    public void validarError() {
        Assertions.assertTrue(loginPage.isErrorDisplayed());
    }
}