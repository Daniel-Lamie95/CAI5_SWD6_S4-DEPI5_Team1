package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CatalogPage;
import pages.InventoryPage;


public class LoginPageTests extends basetest.BaseTest {


    @Test
    public void validLogin(){
        InventoryPage inventoryPage = loginPage.loginBy("standard_user", "secret_sauce");
        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed());
    }

    @Test
    public void invalidLogin(){
        loginPage.loginBy("invalid_user", "invalid_password");
        Assert.assertFalse(loginPage.isLoggedIn(), "Invalid credentials unexpectedly logged the user in");
        Assert.assertTrue(loginPage.getActualerrorMessage().contains(loginPage.getExpectederrorMessage()));
    }

    @Test
    public void lockedUserLogin(){
        loginPage.loginBy("locked_out_user", "secret_sauce");
        Assert.assertFalse(loginPage.isLoggedIn(), "Locked-out user unexpectedly logged in");
        Assert.assertTrue(loginPage.getActualerrorMessage().contains(loginPage.getLockedUserErrorMessage()),
                "Expected locked-out user error message was not displayed");
    }













}
