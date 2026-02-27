package steps;

import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import pages.InventoryPage;
import hooks.Hooks;

public class LogoutSteps {

    InventoryPage inventoryPage = new InventoryPage(Hooks.driver);

    @When("el usuario cierra sesion")
    public void el_usuario_cierra_sesion() {
        inventoryPage.logout();
    }

    @When("el usuario intenta navegar al inventario")
    public void el_usuario_intenta_navegar_al_inventario() {
        Hooks.driver.get("https://www.saucedemo.com/inventory.html");
    }

    @Then("debe regresar a la pagina de login")
    public void debe_regresar_a_la_pagina_de_login() {
        Assertions.assertTrue(
                Hooks.driver.getCurrentUrl().contains("saucedemo.com")
        );
    }
}