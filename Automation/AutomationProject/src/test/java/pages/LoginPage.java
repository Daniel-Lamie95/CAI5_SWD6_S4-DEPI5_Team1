package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    //Title of the page
    By actualTitleofPage = By.cssSelector(".login_logo");
    String expectedTitle = "Swag Labs";
    // UserName field
    By usernameField = By.xpath("//*[@id=\"user-name\"]");
    // Password field
    By passwordField = By.xpath("//*[@id=\"password\"]");
    // Login button
    By loginButton = By.cssSelector("input[class = \"submit-button btn_action\"]");

    //Error message
    By ActualerrorMessage = By.cssSelector(".error-message-container");
    String ExpectederrorMessage = "Epic sadface: Username and password do not match any user in this service";


    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Title Methods
    public String getTitleOfPage() {
        return driver.findElement(actualTitleofPage).getText();
    }

    public String getExpectedTitle() {
        return expectedTitle;
    }

    // Username Methods
    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    // Password Methods
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    // Login Methods
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public InventoryPage LoginBy(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        return new InventoryPage(driver);
    }

    public String getActualerrorMessage() {
        return driver.findElement(ActualerrorMessage).getText();
    }

    public String getExpectederrorMessage() {
        return ExpectederrorMessage;
    }


    //For Convenience
    public InventoryPage LoginByStandardUser() {
        return LoginBy("standard_user", "secret_sauce");
    }
}
