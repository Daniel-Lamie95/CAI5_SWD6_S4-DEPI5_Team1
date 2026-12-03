package pages;

import org.openqa.selenium.WebDriver;

public class SauceDemoMain {
    private WebDriver driver;

    public SauceDemoMain(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoginPageDisplayed() {
        return driver.getCurrentUrl().contains("https://www.saucedemo.com/");
    }






}
