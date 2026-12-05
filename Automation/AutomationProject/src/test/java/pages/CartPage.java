package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;

    // Locators
    By cartLink = By.cssSelector(".shopping_cart_link");
    By cartBadge = By.cssSelector(".shopping_cart_badge");
    By cartItems = By.cssSelector(".cart_item");
    By itemName = By.cssSelector(".cart_item .inventory_item_name");
    By itemPrice = By.cssSelector(".cart_item .inventory_item_price");
    By removeButtons = By.cssSelector("[data-test^='remove-']");
    By checkoutButton = By.cssSelector("#checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Navigation
    public CartPage openCart() {
        driver.findElement(cartLink).click();
        return this;
    }

    public boolean isCartPageDisplayed() {
        return driver.getCurrentUrl().contains("/cart.html");
    }

    // Cart content
    public int getCartItemsCount() {
        return driver.findElements(cartItems).size();
    }

    public boolean isCartEmpty() {
        return getCartItemsCount() == 0;
    }

    public String getCartItemName() {
        return driver.findElement(itemName).getText();
    }

    public String getCartItemPrice() {
        return driver.findElement(itemPrice).getText();
    }

    // Badge (findElements so it doesn't throw when the badge is absent)
    public boolean isCartBadgeDisplayed() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

    // Actions
    public CartPage removeFirstItem() {
        driver.findElements(removeButtons).get(0).click();
        return this;
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }
}