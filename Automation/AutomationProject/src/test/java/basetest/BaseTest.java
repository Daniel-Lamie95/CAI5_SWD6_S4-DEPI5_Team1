package basetest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import pages.SauceDemoMain;

public class BaseTest {
    protected WebDriver driver;
    protected SauceDemoMain sauceDemoMain;
    protected LoginPage loginPage;

    @BeforeClass
    public void setup(){
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        sauceDemoMain = new SauceDemoMain(driver);
    }

    @BeforeMethod
    public LoginPage GoToLoginPage() {
        driver.get("https://www.saucedemo.com/");
        return new LoginPage(driver);
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }





}
