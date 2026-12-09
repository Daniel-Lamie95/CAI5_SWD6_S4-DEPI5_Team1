package tests;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckoutInfoPage;
import pages.InventoryPage;

public class EndToEndTests extends BaseTest {

    @Test
    public void validEndToEndPurchaseFlow() {
        // Step 1 (Member 1 - Done): Login
        loginPage.loginByStandardUser();

        cartPage = new pages.CartPage(driver);
        cartPage.addBackpackToCart();

        checkoutInfoPage = cartPage.goToCheckoutStepOne();
        checkoutInfoPage.fillShippingInfo("Daniel", "Adel", "12345");

        checkoutOverviewPage = checkoutInfoPage.clickContinuetoOverview();

        checkoutCompletePage = checkoutOverviewPage.clickFinishButton();

        String completeText = checkoutCompletePage.getActualCompleteText();
        String expectedCompleteText = checkoutCompletePage.getExpectedCompleteText();
        Assert.assertEquals(completeText, expectedCompleteText);

    }


    /*
    @Test
    public void invalidEndToEndCheckoutBlockedFlow() {
        // Step 1 (Member 1 - Done): Login
        loginPage.loginByStandardUser();

        cartPage = new pages.CartPage(driver);
        cartPage.addBackpackToCart();

        checkoutInfoPage = cartPage.goToCheckoutStepOne();
        checkoutInfoPage.fillShippingInfo("", "", "");

        String actualErrorMessage = checkoutInfoPage.getErrorMessageText();
        String expectedErrorMessage = checkoutInfoPage.getExpectedErrorMessage();
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage);
    }
    */



}