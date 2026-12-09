package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage {
    WebDriver driver;

    By ActualTitleofPage = By.cssSelector(".title");
    String expectedTitle = "Checkout: Complete!";
    By actualCompleteText = By.cssSelector(".complete-text");
    String expectedCompleteText = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";


    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isCheckoutCompletePageDisplayed() {
        return driver.getCurrentUrl().contains("/checkout-complete.html");
    }

    // Methods to get actual and expected Title of the page
    public String getExpectedTitleofPage() {
        return expectedTitle;
    }

    public String getActualTitleofPage() {
        return driver.findElement(ActualTitleofPage).getText();
    }

    // Methods to get actual and expected Complete Text
    public String getExpectedCompleteText() {
        return expectedCompleteText;
    }
    public String getActualCompleteText() {
        return driver.findElement(actualCompleteText).getText();
    }





}
