package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.CartPage;
import PageObjects.HomePage;
import PageObjects.ProductPage;
import TestBase.BaseClass;

/*
 * TC07_AddToCartTest
 * Validates Add To Cart functionality
 */

public class TC07_AddToCartTest extends BaseClass {

    @Test
    public void verifyAddToCart() {

        logger.info("Starting Add To Cart Test");

        HomePage homePage = new HomePage(driver);
        homePage.searchProduct("iPhone");

        ProductPage productPage = new ProductPage(driver);
        productPage.clickAddToCart();

        CartPage cartPage = new CartPage(driver);

        String cartText = cartPage.getCartSummaryText();

        Assert.assertTrue(
                cartText.contains("iPhone"),
                "Product not found in cart"
        );

        logger.info("Add To Cart Test Completed Successfully");
    }
}
