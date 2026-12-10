package tests;

import basetest.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CatalogPage;

public class CatalogSmokeTest extends BaseTest {

    private CatalogPage catalogPage;

    @BeforeMethod
    public void prepare() {
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear();");
        loginPage.loginByStandardUser();
        catalogPage = new CatalogPage(driver);
    }

    @Test(priority = 0)
    public void verifyCatalogPageDisplaysAllProducts() {
        Assert.assertTrue(catalogPage.isCatalogPageDisplayed(), "Catalog page URL should be displayed");
        Assert.assertEquals(catalogPage.getCatalogTitle(), "Products");
        Assert.assertEquals(catalogPage.getProductsCount(), 6, "Catalog should display 6 products");
    }

    @Test(priority = 1)
    public void verifyAddFirstProductToCart() {
        catalogPage.addFirstProductToCart();
        Assert.assertEquals(catalogPage.getCartBadgeText(), "1");
        Assert.assertTrue(catalogPage.isRemoveBackpackButtonDisplayed(),
                "Button should change to Remove after adding product");
    }

    @Test(priority = 2)
    public void verifyRemoveProductFromCatalog() {
        catalogPage.addFirstProductToCart();
        Assert.assertEquals(catalogPage.getCartBadgeText(), "1");

        catalogPage.removeFirstProductFromCart();
        Assert.assertFalse(catalogPage.isCartBadgeDisplayed(),
                "Cart badge should disappear after removing item from catalog");
        Assert.assertTrue(catalogPage.isAddBackpackButtonDisplayed(),
                "Add to cart button should reappear after removing item");
    }

    @Test(priority = 3)
    public void verifySortPriceLowToHigh() {
        catalogPage.selectSortOption("lohi");
        Assert.assertTrue(catalogPage.getFirstProductPrice() < catalogPage.getLastProductPrice());
        Assert.assertTrue(catalogPage.isPricesSortedLowToHigh(),
                "All products should be sorted by price from low to high");
    }

    @Test(priority = 4)
    public void verifySortPriceHighToLow() {
        catalogPage.selectSortOption("hilo");
        Assert.assertTrue(catalogPage.getFirstProductPrice() > catalogPage.getLastProductPrice());
        Assert.assertTrue(catalogPage.isPricesSortedHighToLow(),
                "All products should be sorted by price from high to low");
    }

    @Test(priority = 5)
    public void verifySortNameAtoZ() {
        catalogPage.selectSortOption("az");
        Assert.assertTrue(catalogPage.isNamesSortedAtoZ(),
                "All products should be sorted alphabetically from A to Z");
    }

    @Test(priority = 6)
    public void verifySortNameZtoA() {
        catalogPage.selectSortOption("za");
        Assert.assertTrue(catalogPage.isNamesSortedZtoA(),
                "All products should be sorted alphabetically from Z to A");
    }

    @Test(priority = 7)
    public void verifyOpenProductDetailsAndReturn() {
        String targetProduct = "Sauce Labs Backpack";
        String expectedPrice = catalogPage.getProductPriceByName(targetProduct);

        catalogPage.openProductDetails(targetProduct);
        Assert.assertTrue(catalogPage.isProductDetailsPageDisplayed(),
                "Product details page should open");
        Assert.assertEquals(catalogPage.getProductDetailsName(), targetProduct);
        Assert.assertEquals(catalogPage.getProductDetailsPrice(), expectedPrice);
        Assert.assertTrue(catalogPage.isProductDetailsDescriptionDisplayed(),
                "Product description should be visible on details page");

        catalogPage.clickBackToProducts();
        Assert.assertTrue(catalogPage.isCatalogPageDisplayed(),
                "Back to products should return to the catalog page");
    }
}
