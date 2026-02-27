package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private By cartItem = By.className("cart_item");
    private By checkoutButton = By.id("checkout");
    private By continueShoppingButton = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductInCart() {
        return driver.findElement(cartItem).isDisplayed();
    }

    public void removeProduct() {
        driver.findElement(By.cssSelector(".cart_button")).click();
    }

    public boolean isCartEmpty() {
        return driver.findElements(By.className("cart_item")).isEmpty();
    }

    public void clickCheckout() {
        driver.findElement(By.id("checkout")).click();
    }

    public boolean isCartPageDisplayed() {
        return driver.findElement(By.className("title"))
                .getText()
                .equals("Your Cart");
    }

    public boolean isProductDisplayed() {
        return !driver.findElements(By.className("cart_item")).isEmpty();
    }
}