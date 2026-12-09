package basetest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.InventoryPage;
import pages.LoginPage;
import pages.SauceDemoMain;
import pages.*;
import tests.*;

public class BaseTest {
    protected WebDriver driver;
    protected SauceDemoMain sauceDemoMain;
    protected LoginPage loginPage;
    protected CartPage cartPage;
    protected CatalogPage catalogPage;
    protected CheckoutOverviewPage checkoutOverviewPage;
    protected CheckoutInfoPage checkoutInfoPage;
    protected CheckoutCompletePage checkoutCompletePage;
    protected CheckoutFormTest checkoutFormTest;
    protected InventoryPage inventoryPage;

    @BeforeClass
    public void setup(){
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        sauceDemoMain = new SauceDemoMain(driver);
    }

    @BeforeMethod
    public void goToLoginPage() {
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }





}
