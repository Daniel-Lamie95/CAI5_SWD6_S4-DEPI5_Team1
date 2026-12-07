package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    private WebDriver driver;
    By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    By inventoryPrice = By.className("inventory_item_price");
    By cartIcon = By.className("shopping_cart_link");
    By cartBadge = By.className("shopping_cart_badge");
    By cartItem = By.className("cart_item");
    By itemName = By.className("inventory_item_name");
    By itemPrice = By.className("inventory_item_price");
    By removeButton = By.id("remove-sauce-labs-backpack");
    By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }
    private WebElement waitForElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public String getBackpackPriceFromInventory() {
        return waitForElement(inventoryPrice).getText();
    }
    public void addBackpackToCart() {
        waitForElement(addBackpackButton).click();
    }
    public void openCart() {
        waitForElement(cartIcon).click();
    }
    public CheckoutInfoPage clickCheckout() {
        waitForElement(checkoutButton).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/checkout-step-one.html"));
        return new CheckoutInfoPage(driver);
    }
    public CheckoutInfoPage goToCheckoutStepOne() {
        openCart();
        return clickCheckout();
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
    public boolean isBadgeDisplayed() {
        return driver.findElements(cartBadge).size() > 0;
    }
}
