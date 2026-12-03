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
}
