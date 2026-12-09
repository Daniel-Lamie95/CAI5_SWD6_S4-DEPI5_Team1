package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutInfoPage {
    private WebDriver driver;

    private By firstNameField = By.cssSelector("#first-name");
    private By lastNameField = By.cssSelector("#last-name");
    private By postalCodeField = By.cssSelector("#postal-code");
    private By continueButton = By.cssSelector("#continue");
    private By errorMessage = By.cssSelector("[data-test=\"error\"]");
    String expectedErrorMessage = "Error: First Name is required";
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    public CheckoutInfoPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterFirstName(String firstName) {
        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        driver.findElement(postalCodeField).clear();
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    public void fillShippingInfo(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    public CheckoutOverviewPage clickContinuetoOverview() {
        driver.findElement(continueButton).click();

        if (isErrorDisplayed()) {
            return null;
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/checkout-step-two.html"));
        return new CheckoutOverviewPage(driver);
    }

    public boolean isErrorDisplayed() {
        return !driver.findElements(errorMessage).isEmpty()
                && driver.findElement(errorMessage).isDisplayed();
    }

    public String getErrorMessageText() {
        ExpectedConditions.visibilityOfElementLocated(errorMessage);
        return driver.findElement(errorMessage).getText();
    }

    public String getExpectedErrorMessage() {
        return expectedErrorMessage;
    }
}