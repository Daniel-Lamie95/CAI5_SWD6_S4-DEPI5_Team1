package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    //Title of the page
    By actualTitleofPage = By.cssSelector(".login_logo");
    String expectedTitle = "Swag Labs";
    // UserName field
    By usernameField = By.cssSelector("#user-name");
    // Password field
    By passwordField = By.cssSelector("#password");
    // Login button
    By loginButton = By.cssSelector("#login-button");

    //Error message
    By actualerrorMessage = By.cssSelector(".error-message-container");
    String expectederrorMessage = "Epic sadface: Username and password do not match any user in this service";

    //Locked-out user error message
    String lockedUserErrorMessage = "Epic sadface: Sorry, this user has been locked out.";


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

    public InventoryPage loginBy(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        return new InventoryPage(driver);
    }

    public String getActualerrorMessage() {
        return driver.findElement(actualerrorMessage).getText();
    }

    public String getExpectederrorMessage() {
        return expectederrorMessage;
    }

    public String getLockedUserErrorMessage() {
        return lockedUserErrorMessage;
    }

    public boolean isLoggedIn() {
        return driver.getCurrentUrl().contains("/inventory.html");
    }


    //For Convenience
    public InventoryPage loginByStandardUser() {
        return loginBy("standard_user", "secret_sauce");
    }
}
