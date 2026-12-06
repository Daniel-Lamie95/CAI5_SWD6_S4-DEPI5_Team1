package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BurgerMenuComponent {
    private WebDriver driver;
    private WebDriverWait wait;

    By burgerMenuButton = By.cssSelector("#react-burger-menu-btn");
    By logoutLink = By.cssSelector("#logout_sidebar_link");
    By resetAppStateLink = By.cssSelector("#reset_sidebar_link");

    public BurgerMenuComponent(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(burgerMenuButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutLink));
    }

    public LoginPage clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
        return new LoginPage(driver);
    }

    public void clickResetAppState() {
        wait.until(ExpectedConditions.elementToBeClickable(resetAppStateLink)).click();
    }
}