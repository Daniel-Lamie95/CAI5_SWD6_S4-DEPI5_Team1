package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class LoginPageTests extends basetest.BaseTest {

    @BeforeMethod
    public void setUp() {
        loginPage = sauceDemoMain.gotoLoginPage();
        Assert.assertEquals(loginPage.getTitleOfPage(), loginPage.getExpectedTitle());
    }


    @Test
    public void validLogin(){
        loginPage.LoginBy("standard_user", "secret_sauce");
    }

    @Test
    public void invalidLogin(){
        loginPage.LoginBy("invalid_user", "invalid_password");
        Assert.assertTrue(loginPage.getActualerrorMessage().contains(loginPage.getExpectederrorMessage()));
    }

    @Test
    public void lockedUserLogin(){
        loginPage.LoginBy("locked_out_user", "secret_sauce");
    }













}
