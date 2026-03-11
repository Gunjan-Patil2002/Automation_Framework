package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.SearchPage;
import PageObjects.ProductPage;
import PageObjects.CartPage;
import TestBase.BaseClass;

public class TC06_EndToEndCheckoutTest extends BaseClass {

	@Test(groups = {"Master", "E2E"})
	public void verifyEndToEndCheckout() {

		logger.info("===== Starting E2E Checkout Test =====");

		try {
			// Login
			HomePage homePage = new HomePage(driver);
			homePage.clickMyAccount();
			homePage.clickLogin();

			LoginPage loginPage = new LoginPage(driver);
			loginPage.enterEmail(UserEmail);
			loginPage.enterPassword(password);
			loginPage.clickLogin();
			logger.info("User logged in successfully");

			// Search Product
			homePage.enterSearchKeyword("iPhone");
			homePage.clickSearchButton();

			SearchPage searchPage = new SearchPage(driver);
			Assert.assertTrue(searchPage.isProductDisplayed(), "Product not found");
			searchPage.clickFirstProduct();

			// Add to Cart
			ProductPage productPage = new ProductPage(driver);
			String productName = productPage.getProductName();
			logger.info("Adding product: " + productName);
			productPage.clickAddToCart();

			Assert.assertTrue(productPage.isSuccessMessageDisplayed(), 
					"Product not added to cart");

			// View Cart
			productPage.clickCartButton();
			productPage.clickViewCart();

			CartPage cartPage = new CartPage(driver);
			Assert.assertTrue(cartPage.isProductInCart(productName), 
					"Product not in cart");
			logger.info("E2E Checkout flow validated successfully");

		} catch (Exception e) {
			logger.error("E2E Checkout test failed: " + e.getMessage());
			Assert.fail("Test failed");
		}

		logger.info("===== E2E Checkout Test Completed =====");
	}
}
