package stepdefinitions;

import hooks.Hook;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.*;

import java.math.BigDecimal;

public class CheckoutOverviewStepDef {
    LoginPage loginPage;
    InventoryPage inventoryPage;
    CartPage cartPage;
    CheckoutInfoPage checkoutInfoPage;
    CheckoutOverviewPage checkoutOverviewPage;
    CheckoutCompletePage checkoutCompletePage;

    @Given("User is on the checkout overview page")
    public void userIsOnTheCheckoutOverviewPage() {
        loginPage = new LoginPage(Hook.getDriver());
        inventoryPage = new InventoryPage(Hook.getDriver());
        cartPage = new CartPage(Hook.getDriver());
        checkoutInfoPage = new CheckoutInfoPage(Hook.getDriver());
        checkoutOverviewPage = new CheckoutOverviewPage(Hook.getDriver());


        loginPage.loginByStandardUser();

        cartPage.addBackpackToCart();

        checkoutInfoPage = cartPage.goToCheckoutStepOne();
        checkoutInfoPage.fillShippingInfo("Daniel", "Adel", "12345");

        checkoutOverviewPage = checkoutInfoPage.clickContinuetoOverview();

        Assert.assertTrue(checkoutOverviewPage.isCheckoutOverviewDisplayed());
    }

    @Then("User should see the checkout overview page with the correct items and prices")
    public void userShouldSeeTheCheckoutOverviewPageWithTheCorrectItemsAndPrices() {
        BigDecimal actualTotalPrice = checkoutOverviewPage.getActualTotal();
        BigDecimal expectedTotal = checkoutOverviewPage.getExpectedTotal();

        Assert.assertEquals(actualTotalPrice, expectedTotal);
    }

    @When("User clicks on the {string} button")
    public void userClicksOnTheButton(String button) {
        checkoutCompletePage = checkoutOverviewPage.clickFinishButton();

    }

    @Then("User should be redirected to the checkout complete page with a confirmation message")
    public void userShouldBeRedirectedToTheCheckoutCompletePageWithAConfirmationMessage() {
        String completeText = checkoutCompletePage.getActualCompleteText();
        String expectedCompleteText = checkoutCompletePage.getExpectedCompleteText();
        Assert.assertEquals(completeText, expectedCompleteText);
    }






}