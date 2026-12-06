package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    private WebDriver driver;

    // Inventory page
    By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    By inventoryPrice = By.className("inventory_item_price");

    // Cart icon and badge
    By cartIcon = By.className("shopping_cart_link");
    By cartBadge = By.className("shopping_cart_badge");

    // Cart page
    By cartItem = By.className("cart_item");
    By itemName = By.className("inventory_item_name");
    By itemPrice = By.className("inventory_item_price");
    By removeButton = By.id("remove-sauce-labs-backpack");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Waits until the element is visible (max 10 seconds), then returns it
    private WebElement waitForElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Inventory methods
    public String getBackpackPriceFromInventory() {
        // Backpack is the first product on the inventory page
        return waitForElement(inventoryPrice).getText();
    }

    public void addBackpackToCart() {
        waitForElement(addBackpackButton).click();
    }

    // Cart methods
    public void openCart() {
        waitForElement(cartIcon).click();
    }

    public boolean isCartPageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.urlContains("/cart.html"));
    }

    public int getCartItemsCount() {
        return driver.findElements(cartItem).size();
    }

    public String getCartItemName() {
        return waitForElement(itemName).getText();
    }

    public String getCartItemPrice() {
        return waitForElement(itemPrice).getText();
    }

    public void removeItem() {
        waitForElement(removeButton).click();
    }

    // findElements returns an empty list when the badge is not there, so no exception
    public boolean isBadgeDisplayed() {
        return driver.findElements(cartBadge).size() > 0;
    }
}