package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CatalogPage {
    private WebDriver driver;

    private By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private By cartBadge = By.className("shopping_cart_badge");
    private By sortDropdown = By.className("product_sort_container");
    private By productPrices = By.className("inventory_item_price");

    public CatalogPage(WebDriver driver) {
        this.driver = driver;
    }

    private WebElement waitForElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void addFirstProductToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(addBackpackButton)).click();
    }

    public String getCartBadgeText() {
        return waitForElement(cartBadge).getText();
    }

    public void selectSortOption(String option) {
        Select sort = new Select(waitForElement(sortDropdown));
        sort.selectByValue(option);
    }

    public double getFirstProductPrice() {
        List<WebElement> prices = driver.findElements(productPrices);
        return Double.parseDouble(prices.get(0).getText().replace("$", ""));
    }

    public double getLastProductPrice() {
        List<WebElement> prices = driver.findElements(productPrices);
        return Double.parseDouble(prices.get(prices.size() - 1).getText().replace("$", ""));
    }

    public boolean iscatalogPageDisplayed() {
        return driver.getCurrentUrl().contains("/inventory.html");
    }
}
