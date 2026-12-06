
package stepdefinitions;

import hooks.Hook;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.CartPage;

public class CartSteps {
    CartPage cartPage;
    String inventoryPrice;

    // Hook opens the browser before each scenario, so we create CartPage when we first need it
    private CartPage getCartPage() {
        if (cartPage == null) {
            cartPage = new CartPage(Hook.getDriver());
        }
        return cartPage;
    }

    @When("User adds Sauce Labs Backpack to the cart")
    public void userAddsBackpackToCart() {
        inventoryPrice = getCartPage().getBackpackPriceFromInventory();
        getCartPage().addBackpackToCart();
    }

    @When("User opens the cart page")
    public void userOpensCartPage() {
        getCartPage().openCart();
        Assert.assertTrue(getCartPage().isCartPageDisplayed());
    }

    @When("User removes the item from the cart")
    public void userRemovesItemFromCart() {
        Assert.assertEquals(getCartPage().getCartItemsCount(), 1);
        getCartPage().removeItem();
    }

    @Then("Cart item name should be {string}")
    public void cartItemNameShouldBe(String expectedName) {
        Assert.assertEquals(getCartPage().getCartItemName(), expectedName);
    }

    @Then("Cart item price should be {string}")
    public void cartItemPriceShouldBe(String expectedPrice) {
        Assert.assertEquals(getCartPage().getCartItemPrice(), expectedPrice);
    }

    @Then("Cart item price should match the inventory price")
    public void cartItemPriceShouldMatchInventoryPrice() {
        Assert.assertEquals(getCartPage().getCartItemPrice(), inventoryPrice);
    }

    @Then("Cart should be empty")
    public void cartShouldBeEmpty() {
        Assert.assertEquals(getCartPage().getCartItemsCount(), 0);
    }

    @Then("Cart badge should not be displayed")
    public void cartBadgeShouldNotBeDisplayed() {
        Assert.assertFalse(getCartPage().isBadgeDisplayed());
    }
}