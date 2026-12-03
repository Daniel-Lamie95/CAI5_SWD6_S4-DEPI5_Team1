package stepdefinitions;

import hooks.Hook;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.InventoryPage;
import pages.LoginPage;
import pages.SauceDemoMain;

public class LoginStepDef {
    SauceDemoMain sauceDemoMain;
    LoginPage loginPage;
    InventoryPage inventoryPage;

    @Given("User is on the login page")
    public void userIsOnTheLoginPage() {
        loginPage = new LoginPage(Hook.getDriver());
        sauceDemoMain = new SauceDemoMain(Hook.getDriver());
        inventoryPage = new InventoryPage(Hook.getDriver());
        Assert.assertTrue(sauceDemoMain.isLoginPageDisplayed());
    }

    @When("User enter username: standard_user and password: secret_sauce")
    public void userEntersValidCredentials() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
    }

    @And("User click on login button")
    public void userClicksOnLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("User should be redirected to the inventory page")
    public void userShouldBeRedirectedToTheProductsPage() {
        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed());
    }

















}