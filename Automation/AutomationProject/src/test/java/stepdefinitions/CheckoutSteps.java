package stepdefinitions;

import hooks.Hook;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.CheckoutInfoPage;

public class CheckoutSteps {
    private WebDriver driver;
    private CheckoutInfoPage checkoutInfoPage;

    @Given("the user is logged in and on the checkout step one page")
    public void userIsOnCheckoutStepOnePage() {
        driver = Hook.getDriver();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        driver.get("https://www.saucedemo.com/checkout-step-one.html");
        checkoutInfoPage = new CheckoutInfoPage(driver);
    }

    @When("the user enters first name {string}, last name {string}, and postal code {string}")
    public void userEntersShippingInfo(String firstName, String lastName, String postalCode) {
        checkoutInfoPage.fillShippingInfo(firstName, lastName, postalCode);
    }

    @And("clicks the continue button")
    public void userClicksContinueButton() {
        checkoutInfoPage.clickContinue();
    }

    @And("finishes the order on the overview page")
    public void userFinishesOrder() {
        driver.findElement(By.id("finish")).click();
    }

    @Then("the user should be redirected to the checkout step two page")
    public void userRedirectedToCheckoutStepTwo() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout-step-two.html"));
    }

    @Then("an error message {string} should be displayed")
    public void errorMessageShouldBeDisplayed(String expectedError) {
        Assert.assertTrue(checkoutInfoPage.isErrorDisplayed());
        Assert.assertEquals(checkoutInfoPage.getErrorMessageText(), expectedError);
    }

    @And("the user should remain on the checkout step one page")
    public void userRemainsOnCheckoutStepOne() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout-step-one.html"));
    }

    @Then("the user should see the order confirmation message {string}")
    public void userSeesOrderConfirmation(String expectedMessage) {
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout-complete.html"));
        String actualMessage = driver.findElement(By.className("complete-header")).getText();
        Assert.assertEquals(actualMessage, expectedMessage);
    }
}