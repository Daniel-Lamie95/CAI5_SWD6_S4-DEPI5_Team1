package tests;

import basetest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CatalogPage;

public class CatalogSmokeTest extends BaseTest {

    private CatalogPage catalogPage;

    @BeforeMethod
    public void prepare() {
        loginPage.loginByStandardUser();
        catalogPage = new CatalogPage(driver);
    }

    @Test
    public void verifyAddFirstProductToCart() {
        catalogPage.addFirstProductToCart();
        Assert.assertEquals(catalogPage.getCartBadgeText(), "1");
    }

    @Test
    public void verifySortPriceLowToHigh() {
        catalogPage.selectSortOption("lohi");
        Assert.assertTrue(
                catalogPage.getFirstProductPrice() < catalogPage.getLastProductPrice()
        );
    }
}
