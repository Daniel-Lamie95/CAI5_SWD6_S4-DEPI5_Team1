package tests;

import basetest.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;

public class CartSmokeTest extends BaseTest {
    CartPage cartPage;

    @BeforeMethod
    public void prepare() {
        // The cart is saved in the browser, so clear it before every test
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear();");
        cartPage = new CartPage(driver);
        loginPage.loginByStandardUser();
    }

    // SMK_05: Added product and price match inside Cart page
    @Test(priority = 0)
    public void verifyProductAndPriceInCart() {
        String expectedName = "Sauce Labs Backpack";
        String expectedPrice = "$29.99";

        String priceInInventory = cartPage.getBackpackPriceFromInventory();
        cartPage.addBackpackToCart();
        cartPage.openCart();

        Assert.assertTrue(cartPage.isCartPageDisplayed());
        Assert.assertEquals(cartPage.getCartItemName(), expectedName);
        Assert.assertEquals(cartPage.getCartItemPrice(), expectedPrice);
        Assert.assertEquals(cartPage.getCartItemPrice(), priceInInventory);
    }

    // SMK_06: Removing item from Cart clears item & badge
    @Test(priority = 1)
    public void verifyRemoveItemClearsCartAndBadge() {
        cartPage.addBackpackToCart();
        cartPage.openCart();
        Assert.assertEquals(cartPage.getCartItemsCount(), 1);

        cartPage.removeItem();

        Assert.assertEquals(cartPage.getCartItemsCount(), 0);
        Assert.assertFalse(cartPage.isBadgeDisplayed());
    }
}