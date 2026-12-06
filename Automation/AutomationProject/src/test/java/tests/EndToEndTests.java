package tests;

import basetest.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckoutInfoPage;
import pages.InventoryPage;

import java.time.Duration;

public class EndToEndTests extends BaseTest {

    @Test
    public void validEndToEndPurchaseFlow() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 1: Login
        InventoryPage inventoryPage = loginPage.loginByStandardUser();
        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed());

        // Step 2 & 3: Add first available item & open cart -> checkout
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[id^='add-to-cart']"))).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();

        // Step 4: Fill shipping info & continue
        CheckoutInfoPage checkoutInfoPage = new CheckoutInfoPage(driver);
        checkoutInfoPage.fillShippingInfo("Test", "User", "12345");
        checkoutInfoPage.clickContinue();
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout-step-two.html"));

        // Step 5: Finish order & verify confirmation
        wait.until(ExpectedConditions.elementToBeClickable(By.id("finish"))).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout-complete.html"));
        String confirmationText = driver.findElement(By.className("complete-header")).getText();
        Assert.assertEquals(confirmationText, "Thank you for your order!");
    }

    @Test
    public void invalidEndToEndCheckoutBlockedFlow() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 1: Login
        InventoryPage inventoryPage = loginPage.loginByStandardUser();
        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed());

        // Step 2-4: Reach checkout step one & submit missing required info
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[id^='add-to-cart']"))).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();

        CheckoutInfoPage checkoutInfoPage = new CheckoutInfoPage(driver);
        checkoutInfoPage.fillShippingInfo("", "User", "12345");
        checkoutInfoPage.clickContinue();

        // Assert error message blocks order completion
        Assert.assertTrue(checkoutInfoPage.isErrorDisplayed());
        Assert.assertEquals(checkoutInfoPage.getErrorMessageText(), "Error: First Name is required");
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout-step-one.html"));
    }
}