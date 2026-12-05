package tests;

import basetest.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutInfoPage;

public class CheckoutFormTest extends BaseTest {
    private CheckoutInfoPage checkoutInfoPage;

    @BeforeMethod
    public void navigateToCheckoutStepOne() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        driver.get("https://www.saucedemo.com/checkout-step-one.html");
        checkoutInfoPage = new CheckoutInfoPage(driver);
    }

    @Test(priority = 1)
    public void testValidShippingInfoAdvances() {
        checkoutInfoPage.fillShippingInfo("Gerges", "Nabil", "12588");
        checkoutInfoPage.clickContinue();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/checkout-step-two.html"),
                "Valid buyer should advance to checkout-step-two.html"
        );
    }

    @Test(priority = 2)
    public void testEmptyRequiredFieldBlocksStep() {
        checkoutInfoPage.fillShippingInfo("", "Nabil", "12588");
        checkoutInfoPage.clickContinue();

        Assert.assertTrue(
                checkoutInfoPage.isErrorDisplayed(),
                "Error message [data-test=\"error\"] should be displayed when a required field is empty"
        );
        Assert.assertEquals(
                checkoutInfoPage.getErrorMessageText(),
                "Error: First Name is required"
        );
        Assert.assertTrue(
                driver.getCurrentUrl().contains("/checkout-step-one.html"),
                "Incomplete form must block advancing from checkout-step-one.html"
        );
    }
}