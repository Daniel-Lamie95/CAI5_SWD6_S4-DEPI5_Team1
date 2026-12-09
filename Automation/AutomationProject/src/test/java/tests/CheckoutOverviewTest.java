package tests;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.math.BigDecimal;

public class CheckoutOverviewTest extends BaseTest {

    @BeforeMethod
    public void goToCheckoutOverviewPage() {
        loginPage.loginByStandardUser();

        cartPage = new pages.CartPage(driver);
        cartPage.addBackpackToCart();

        checkoutInfoPage = cartPage.goToCheckoutStepOne();
        checkoutInfoPage.fillShippingInfo("Daniel", "Adel", "12345");

        checkoutOverviewPage = checkoutInfoPage.clickContinuetoOverview();
        Assert.assertTrue(checkoutOverviewPage.isCheckoutOverviewDisplayed());
    }

    @Test
    public void verifyTotalPrice() {
        BigDecimal actualTotalPrice = checkoutOverviewPage.getActualTotal();
        BigDecimal expectedTotal = checkoutOverviewPage.getExpectedTotal();

        Assert.assertEquals(actualTotalPrice, expectedTotal);
    }






}
