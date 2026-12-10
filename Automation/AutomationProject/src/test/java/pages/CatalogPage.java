package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CatalogPage {
    private WebDriver driver;

    private By pageTitle = By.className("title");
    private By inventoryItems = By.className("inventory_item");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private By removeBackpackButton = By.id("remove-sauce-labs-backpack");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartLink = By.className("shopping_cart_link");
    private By sortDropdown = By.className("product_sort_container");

    // Product details page locators
    private By detailsName = By.className("inventory_details_name");
    private By detailsPrice = By.className("inventory_details_price");
    private By detailsDesc = By.className("inventory_details_desc");
    private By backToProductsButton = By.id("back-to-products");

    public CatalogPage(WebDriver driver) {
        this.driver = driver;
    }

    private WebElement waitForElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private WebElement waitForClickable(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    private By productButtonLocator(String productName) {
        return By.xpath("//div[@class='inventory_item'][.//div[@class='inventory_item_name' and normalize-space()='"
                + productName + "']]//button");
    }

    private By productTitleLocator(String productName) {
        return By.xpath("//div[@class='inventory_item_name' and normalize-space()='" + productName + "']");
    }

    public boolean iscatalogPageDisplayed() {
        return isCatalogPageDisplayed();
    }

    public boolean isCatalogPageDisplayed() {
        return driver.getCurrentUrl().contains("/inventory.html");
    }

    public String getCatalogTitle() {
        return waitForElement(pageTitle).getText();
    }

    public int getProductsCount() {
        waitForElement(inventoryItems);
        return driver.findElements(inventoryItems).size();
    }

    public void addFirstProductToCart() {
        waitForClickable(addBackpackButton).click();
    }

    public void removeFirstProductFromCart() {
        waitForClickable(removeBackpackButton).click();
    }

    public void addProductToCartByName(String productName) {
        waitForClickable(productButtonLocator(productName)).click();
    }

    public void removeProductFromCartByName(String productName) {
        waitForClickable(productButtonLocator(productName)).click();
    }

    public String getProductButtonText(String productName) {
        return waitForElement(productButtonLocator(productName)).getText();
    }

    public boolean isAddBackpackButtonDisplayed() {
        return !driver.findElements(addBackpackButton).isEmpty()
                && driver.findElement(addBackpackButton).isDisplayed();
    }

    public boolean isRemoveBackpackButtonDisplayed() {
        return !driver.findElements(removeBackpackButton).isEmpty()
                && driver.findElement(removeBackpackButton).isDisplayed();
    }

    public boolean isCartBadgeDisplayed() {
        return !driver.findElements(cartBadge).isEmpty()
                && driver.findElement(cartBadge).isDisplayed();
    }

    public String getCartBadgeText() {
        return waitForElement(cartBadge).getText();
    }

    public CartPage openCart() {
        waitForClickable(cartLink).click();
        return new CartPage(driver);
    }

    public void selectSortOption(String option) {
        Select sort = new Select(waitForElement(sortDropdown));
        sort.selectByValue(option);
    }

    public List<Double> getAllProductPrices() {
        waitForElement(productPrices);
        List<WebElement> elements = driver.findElements(productPrices);
        List<Double> prices = new ArrayList<>();

        for (WebElement el : elements) {
            prices.add(Double.parseDouble(
                    el.getText().replace("$", "").trim()
            ));
        }

        return prices;
    }

    public List<String> getAllProductNames() {
        waitForElement(productNames);
        List<WebElement> elements = driver.findElements(productNames);
        List<String> names = new ArrayList<>();

        for (WebElement el : elements) {
            names.add(el.getText().trim());
        }

        return names;
    }

    public String getProductPriceByName(String productName) {
        By priceLocator = By.xpath(
                "//div[contains(@class,'inventory_item_name') and normalize-space()='"
                        + productName
                        + "']/ancestor::div[contains(@class,'inventory_item')][1]"
                        + "//div[contains(@class,'inventory_item_price')]"
        );

        return waitForElement(priceLocator).getText().trim();
    }

    public double getFirstProductPrice() {
        List<Double> prices = getAllProductPrices();
        return prices.get(0);
    }

    public double getLastProductPrice() {
        List<Double> prices = getAllProductPrices();
        return prices.get(prices.size() - 1);
    }

    public boolean isPricesSortedLowToHigh() {
        List<Double> prices = getAllProductPrices();

        for (int i = 0; i < prices.size() - 1; i++) {
            if (prices.get(i) > prices.get(i + 1)) {
                return false;
            }
        }

        return !prices.isEmpty();
    }

    public boolean isPricesSortedHighToLow() {
        List<Double> prices = getAllProductPrices();

        for (int i = 0; i < prices.size() - 1; i++) {
            if (prices.get(i) < prices.get(i + 1)) {
                return false;
            }
        }

        return !prices.isEmpty();
    }

    public boolean isNamesSortedAtoZ() {
        List<String> names = getAllProductNames();

        for (int i = 0; i < names.size() - 1; i++) {
            if (names.get(i).compareToIgnoreCase(names.get(i + 1)) > 0) {
                return false;
            }
        }

        return !names.isEmpty();
    }

    public boolean isNamesSortedZtoA() {
        List<String> names = getAllProductNames();

        for (int i = 0; i < names.size() - 1; i++) {
            if (names.get(i).compareToIgnoreCase(names.get(i + 1)) < 0) {
                return false;
            }
        }

        return !names.isEmpty();
    }

    public void openProductDetails(String productName) {
        waitForClickable(productTitleLocator(productName)).click();
    }

    public boolean isProductDetailsPageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(
                ExpectedConditions.urlContains("/inventory-item.html")
        );
    }

    public String getProductDetailsName() {
        return waitForElement(detailsName).getText().trim();
    }

    public String getProductDetailsPrice() {
        return waitForElement(detailsPrice).getText().trim();
    }

    public boolean isProductDetailsDescriptionDisplayed() {
        String text = waitForElement(detailsDesc).getText().trim();
        return !text.isEmpty();
    }

    public void clickBackToProducts() {
        waitForClickable(backToProductsButton).click();
    }
}
