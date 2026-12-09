package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.math.BigDecimal;

public class CheckoutOverviewPage {
    private WebDriver driver;

    // Title of the page
    By actualTitleofPage = By.cssSelector(".title");
    String expectedTitle = "Checkout: Overview";

    // Prices
    By itemPrice = By.cssSelector(".summary_subtotal_label");
    By taxPrice = By.cssSelector(".summary_tax_label");
    By totalPrice = By.cssSelector(".summary_total_label");

    //  Finish button
    By finishButton = By.id("finish");

    // Extract Prices
    private BigDecimal extractPrice(String priceText) {
        String number = priceText.replaceAll("[^0-9.]", "");
        return new BigDecimal(number);
    }

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    // Methods to get actual and expected values
    public String getActualTitleofPage() {
        return driver.findElement(actualTitleofPage).getText();
    }

    public String getExpectedTitleofPage() {
        return expectedTitle;
    }

    public BigDecimal getActualItemPrice() {
        String text = driver.findElement(itemPrice).getText();
        return extractPrice(text);
    }

    public BigDecimal getActualTax() {
        String text = driver.findElement(taxPrice).getText();
        return extractPrice(text);
    }

    public BigDecimal getActualTotal() {
        String text = driver.findElement(totalPrice).getText();
        return extractPrice(text);
    }

    public BigDecimal getExpectedTotal() {
        return getActualItemPrice().add(getActualTax());
    }

    public CheckoutCompletePage clickFinishButton() {
        driver.findElement(finishButton).click();
        return new CheckoutCompletePage(driver);
    }

    public boolean isCheckoutOverviewDisplayed() {
        return driver.getCurrentUrl().contains("/checkout-step-two.html")
                && driver.findElement(actualTitleofPage).getText().equals(expectedTitle);
    }


}
