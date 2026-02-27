package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class InventoryPage extends BasePage {

    private By inventoryContainer = By.id("inventory_container");
    private By addFirstProduct = By.cssSelector(".inventory_item button");
    private By cartIcon = By.className("shopping_cart_link");
    private By sortDropdown = By.className("product_sort_container");
    private By productPrices = By.className("inventory_item_price");
    private By menuButton = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isInventoryDisplayed() {
        return driver.findElement(inventoryContainer).isDisplayed();
    }

    public void addFirstProduct() {
        driver.findElement(By.cssSelector(".btn_inventory")).click();
    }

    public void addProduct() {
        driver.findElement(By.cssSelector(".btn_inventory")).click();
    }

    public void goToCart() {
        driver.findElement(By.className("shopping_cart_link")).click();
    }

    public void sortByPriceLowToHigh() {
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByValue("lohi"); // low to high
    }

    public boolean isSortedByPriceLowToHigh() {

        List<Double> actualPrices = new ArrayList<>();

        List<org.openqa.selenium.WebElement> priceElements =
                driver.findElements(productPrices);

        for (org.openqa.selenium.WebElement element : priceElements) {
            String priceText = element.getText().replace("$", "");
            actualPrices.add(Double.parseDouble(priceText));
        }

        List<Double> sortedPrices = new ArrayList<>(actualPrices);
        Collections.sort(sortedPrices);

        return actualPrices.equals(sortedPrices);
    }

    public void logout() {
        driver.findElement(menuButton).click();
        driver.findElement(logoutLink).click();
    }
}