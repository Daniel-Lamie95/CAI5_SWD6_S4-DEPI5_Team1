package stepdefinitions;

import hooks.Hook;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.CatalogPage;

public class CatalogStepDef {
    private CatalogPage catalogPage;

    private CatalogPage getCatalogPage() {
        if (catalogPage == null) {
            catalogPage = new CatalogPage(Hook.getDriver());
        }
        return catalogPage;
    }

    @Then("Catalog page should display title {string} with {int} products")
    public void catalogPageShouldDisplayTitleWithProducts(String expectedTitle, int expectedCount) {
        Assert.assertTrue(getCatalogPage().isCatalogPageDisplayed());
        Assert.assertEquals(getCatalogPage().getCatalogTitle(), expectedTitle);
        Assert.assertEquals(getCatalogPage().getProductsCount(), expectedCount);
    }

    @When("User adds product {string} from catalog to the cart")
    public void userAddsProductFromCatalogToCart(String productName) {
        getCatalogPage().addProductToCartByName(productName);
    }

    @Then("Catalog cart badge should show {string}")
    public void catalogCartBadgeShouldShow(String expectedBadge) {
        Assert.assertEquals(getCatalogPage().getCartBadgeText(), expectedBadge);
    }

    @And("Product {string} button text should be {string}")
    public void productButtonTextShouldBe(String productName, String expectedText) {
        Assert.assertEquals(getCatalogPage().getProductButtonText(productName), expectedText);
    }

    @When("User removes product {string} from catalog")
    public void userRemovesProductFromCatalog(String productName) {
        getCatalogPage().removeProductFromCartByName(productName);
    }

    @Then("Catalog cart badge should not be displayed")
    public void catalogCartBadgeShouldNotBeDisplayed() {
        Assert.assertFalse(getCatalogPage().isCartBadgeDisplayed());
    }

    @When("User sorts catalog products by {string}")
    public void userSortsCatalogProductsBy(String sortOption) {
        getCatalogPage().selectSortOption(sortOption);
    }

    @Then("Catalog product prices should be sorted low to high")
    public void catalogProductPricesShouldBeSortedLowToHigh() {
        Assert.assertTrue(getCatalogPage().isPricesSortedLowToHigh());
    }

    @Then("Catalog product prices should be sorted high to low")
    public void catalogProductPricesShouldBeSortedHighToLow() {
        Assert.assertTrue(getCatalogPage().isPricesSortedHighToLow());
    }

    @Then("Catalog product names should be sorted A to Z")
    public void catalogProductNamesShouldBeSortedAtoZ() {
        Assert.assertTrue(getCatalogPage().isNamesSortedAtoZ());
    }

    @Then("Catalog product names should be sorted Z to A")
    public void catalogProductNamesShouldBeSortedZtoA() {
        Assert.assertTrue(getCatalogPage().isNamesSortedZtoA());
    }

    @When("User opens product details for {string}")
    public void userOpensProductDetailsFor(String productName) {
        getCatalogPage().openProductDetails(productName);
    }

    @Then("Product details page should show name {string} and price {string}")
    public void productDetailsPageShouldShowNameAndPrice(String expectedName, String expectedPrice) {
        Assert.assertTrue(getCatalogPage().isProductDetailsPageDisplayed());
        Assert.assertEquals(getCatalogPage().getProductDetailsName(), expectedName);
        Assert.assertEquals(getCatalogPage().getProductDetailsPrice(), expectedPrice);
        Assert.assertTrue(getCatalogPage().isProductDetailsDescriptionDisplayed());
    }

    @When("User clicks back to products")
    public void userClicksBackToProducts() {
        getCatalogPage().clickBackToProducts();
    }

    @Then("User should be returned to the catalog page")
    public void userShouldBeReturnedToTheCatalogPage() {
        Assert.assertTrue(getCatalogPage().isCatalogPageDisplayed());
    }
}
