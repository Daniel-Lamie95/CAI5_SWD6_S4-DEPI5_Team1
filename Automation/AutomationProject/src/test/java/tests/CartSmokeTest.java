package tests;


import basetest.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;

public class CartSmokeTest extends BaseTest {

    private CartPage cartPage;

    // Inventory locators kept here so we don't touch Member 2's InventoryPage
    private final By addBackpackButton = By.cssSelector("#add-to-cart-sauce-labs-backpack");
    private final By backpackName = By.xpath("//div[@class='inventory_item_name ' and text()='Sauce Labs Backpack']");
    private final By backpackPrice = By.xpath(
            "//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item']//div[@class='inventory_item_price']");

    @BeforeMethod(dependsOnMethods = "goToLoginPage")
    public void resetCartState() {
        // Cart is stored in the browser, so wipe it to keep each test independent
        driver.manage().deleteAllCookies();
        ((JavascriptExecutor) driver).executeScript(
                "window.localStorage.clear(); window.sessionStorage.clear();");
        driver.navigate().refresh();
        cartPage = new CartPage(driver);
    }

    // SMK_05: Added product and price match inside Cart page
    @Test
    public void verifyAddedItemAndPriceInCart() {
        loginPage.loginByStandardUser();

        String inventoryName = "Sauce Labs Backpack";
        String inventoryPrice = driver.findElement(backpackPrice).getText();
        Assert.assertEquals(inventoryPrice, "$29.99", "Unexpected Backpack price on inventory page");

        driver.findElement(addBackpackButton).click();
        cartPage.openCart();

        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page was not displayed");
        Assert.assertEquals(cartPage.getCartItemsCount(), 1, "Cart should contain exactly 1 item");
        Assert.assertEquals(cartPage.getCartItemName(), inventoryName, "Cart item name mismatch");
        Assert.assertEquals(cartPage.getCartItemPrice(), inventoryPrice, "Cart item price mismatch");
    }

    // SMK_06: Removing item from Cart clears item & badge
    @Test
    public void verifyRemovingItemClearsCartAndBadge() {
        loginPage.loginByStandardUser();

        driver.findElement(addBackpackButton).click();
        cartPage.openCart();
        Assert.assertEquals(cartPage.getCartItemsCount(), 1, "Precondition failed: 1 item should be in cart");

        cartPage.removeFirstItem();

        Assert.assertTrue(cartPage.isCartEmpty(), "Cart item list should be empty after removal");
        Assert.assertFalse(cartPage.isCartBadgeDisplayed(), "Cart badge should not be displayed after removal");
    }
}
