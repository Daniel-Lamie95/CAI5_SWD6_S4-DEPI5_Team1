package tests;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutCompleteTest extends BaseTest {

    @BeforeMethod
    public void goToCheckoutCompletePage() {
        loginPage.loginByStandardUser();

        cartPage = new pages.CartPage(driver);
        cartPage.addBackpackToCart();

        checkoutInfoPage = cartPage.goToCheckoutStepOne();
        checkoutInfoPage.fillShippingInfo("Daniel", "Adel", "12345");

        checkoutOverviewPage = checkoutInfoPage.clickContinuetoOverview();
        checkoutCompletePage = checkoutOverviewPage.clickFinishButton();

        assert checkoutCompletePage.isCheckoutCompletePageDisplayed();
    }



    @Test
    public void testCheckoutCompletePage() {
        String completeText = checkoutCompletePage.getActualCompleteText();
        String expectedCompleteText = checkoutCompletePage.getExpectedCompleteText();
        Assert.assertEquals(completeText, expectedCompleteText);
    }




}
