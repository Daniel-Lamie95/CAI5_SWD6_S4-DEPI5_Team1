
package stepdefinitions;

import hooks.Hook;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.BurgerMenuComponent;
import pages.InventoryPage;
import pages.LoginPage;

import java.time.Duration;

public class SessionSmokeStepDef {

    LoginPage loginPage;
    InventoryPage inventoryPage;
    BurgerMenuComponent burgerMenuComponent;
    WebDriverWait wait;

    @Given("user is logged in to SauceDemo")
    public void userIsLoggedInToSauceDemo() {
        wait = new WebDriverWait(Hook.getDriver(), Duration.ofSeconds(20));

        loginPage = new LoginPage(Hook.getDriver());
        inventoryPage = loginPage.loginByStandardUser();
        burgerMenuComponent = new BurgerMenuComponent(Hook.getDriver());

        wait.until(ExpectedConditions.urlContains("/inventory.html"));

        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed(),
                "User should be logged in");
    }

    @When("user logs out")
    public void userLogsOut() {
        burgerMenuComponent.openMenu();
        loginPage = burgerMenuComponent.clickLogout();

        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));
    }

    @Then("user should be redirected to the login page")
    public void userShouldBeRedirectedToLoginPage() {
        Assert.assertEquals(Hook.getDriver().getCurrentUrl(),
                "https://www.saucedemo.com/");
    }

    @When("user opens the inventory page directly")
    public void userOpensInventoryPageDirectly() {
        Hook.getDriver().get("https://www.saucedemo.com/inventory.html");

        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));
    }

    @Then("user should not access the inventory page")
    public void userShouldNotAccessInventoryPage() {
        Assert.assertFalse(inventoryPage.isInventoryPageDisplayed(),
                "Logged-out user must not access inventory page");
    }

    @And("user should see the access denied message")
    public void userShouldSeeAccessDeniedMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".error-message-container")));

        Assert.assertTrue(loginPage.getActualerrorMessage()
                        .contains("when you are logged in"),
                "Access denied message was not displayed");
    }

    @When("user adds a product to the cart")
    public void userAddsProductToCart() {
        By addToCartButton =
                By.cssSelector("#add-to-cart-sauce-labs-backpack");

        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    @Then("cart badge should show one item")
    public void cartBadgeShouldShowOneItem() {
        By cartBadge = By.cssSelector(".shopping_cart_badge");

        Assert.assertEquals(
                wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge))
                        .getText(), "1");
    }

    @When("user resets the application state")
    public void userResetsApplicationState() {
        burgerMenuComponent.openMenu();
        burgerMenuComponent.clickResetAppState();
    }

    @Then("cart badge should disappear")
    public void cartBadgeShouldDisappear() {
        By cartBadge = By.cssSelector(".shopping_cart_badge");

        Assert.assertTrue(
                wait.until(ExpectedConditions.invisibilityOfElementLocated(cartBadge)),
                "Cart badge should disappear after reset");
    }

    @And("user should remain logged in")
    public void userShouldRemainLoggedIn() {
        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed(),
                "User should remain logged in after reset");
    }
}
