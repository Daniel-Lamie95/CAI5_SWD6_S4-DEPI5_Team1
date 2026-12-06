package tests;

import basetest.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BurgerMenuComponent;
import pages.InventoryPage;

import java.time.Duration;

public class SessionSmokeTest extends BaseTest {
    private BurgerMenuComponent burgerMenuComponent;
    private WebDriverWait wait;

    String loginPageUrl = "https://www.saucedemo.com/";
    String protectedInventoryUrl = "https://www.saucedemo.com/inventory.html";
    String expectedAccessDeniedMessage = "when you are logged in";

    By addToCartButton = By.cssSelector("#add-to-cart-sauce-labs-backpack");
    By cartBadge = By.cssSelector(".shopping_cart_badge");

    @BeforeMethod
    public void createComponents() {
        burgerMenuComponent = new BurgerMenuComponent(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test(priority = 1)
    public void logout() {
        InventoryPage inventoryPage = loginPage.loginByStandardUser();
        wait.until(ExpectedConditions.urlContains("/inventory.html"));
        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed(), "User should be logged in before logout");

        burgerMenuComponent.openMenu();
        loginPage = burgerMenuComponent.clickLogout();
        wait.until(ExpectedConditions.urlToBe(loginPageUrl));
        Assert.assertEquals(loginPage.getTitleOfPage(), loginPage.getExpectedTitle(),
                "Logout should redirect the user to the login page");

        driver.get(protectedInventoryUrl);
        wait.until(ExpectedConditions.urlToBe(loginPageUrl));
        Assert.assertFalse(inventoryPage.isInventoryPageDisplayed(),
                "Logged-out user must not be able to open the inventory page directly");
        Assert.assertTrue(loginPage.getActualerrorMessage().contains(expectedAccessDeniedMessage),
                "Expected access denied message was not displayed on the login page");
    }

    @Test(priority = 2)
    public void resetAppState() {
        InventoryPage inventoryPage = loginPage.loginByStandardUser();
        wait.until(ExpectedConditions.urlContains("/inventory.html"));

        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText(), "1",
                "Cart badge should show one item before resetting the app state");

        burgerMenuComponent.openMenu();
        burgerMenuComponent.clickResetAppState();

        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfElementLocated(cartBadge)),
                "Cart badge should disappear after Reset App State");
        Assert.assertTrue(driver.findElements(cartBadge).isEmpty(),
                "Cart count should be zero after Reset App State");
        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed(),
                "User should remain logged in after Reset App State");
    }
}