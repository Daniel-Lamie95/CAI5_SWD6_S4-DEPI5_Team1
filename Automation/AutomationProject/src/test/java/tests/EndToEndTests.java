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
        InventoryPage inventoryPage = loginPage.loginByStandardUser();
        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed());

        // Step 2 (Member 2): Add item to cart & open cart


        // Step 3 (Member 3): Proceed to checkout


        // Step 4 (Member 4): Fill shipping info & continue
        CheckoutInfoPage checkoutInfoPage = new CheckoutInfoPage(driver);
        checkoutInfoPage.fillShippingInfo("Gerges", "Nabil", "12345");
        checkoutInfoPage.clickContinue();

        // Step 5 (Member 5): Finish order & verify confirmation

    }

    @Test
    public void invalidEndToEndCheckoutBlockedFlow() {
        // Step 1 (Member 1 - Done): Login
        InventoryPage inventoryPage = loginPage.loginByStandardUser();

        // Step 2-4 (Members 2-4): Reach checkout step one & submit missing required info
        // Assert error message blocks order completion
        CheckoutInfoPage checkoutInfoPage = new CheckoutInfoPage(driver);
        checkoutInfoPage.fillShippingInfo("", "Nabil", "12345");
        checkoutInfoPage.clickContinue();
        Assert.assertTrue(checkoutInfoPage.isErrorDisplayed(),
                "Expected error message when required shipping info is missing");
    }
}