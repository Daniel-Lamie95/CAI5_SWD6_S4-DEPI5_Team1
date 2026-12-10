package tests;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutInfoPage;
import pages.InventoryPage;

public class EndToEndTests extends BaseTest {


    @Test(priority = 0)
    public void validEndToEndFlow() {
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

    @Test(priority = 1)
    public void invalidEndToEndFlow(){
        loginPage.loginBy("Daniel", "12345");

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


}