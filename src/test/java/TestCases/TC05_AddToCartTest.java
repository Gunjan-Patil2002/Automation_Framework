package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import PageObjects.HomePage;
import PageObjects.SearchPage;
import PageObjects.ProductPage;
import PageObjects.CartPage;
import TestBase.BaseClass;

/**
 * TC05_AddToCartTest - Add Product to Cart Test
 * 
 * Test Objective: Validate add to cart functionality
 * 
 * Test Steps:
 * 1. Search for a product
 * 2. Click on product from search results
 * 3. Add product to cart
 * 4. Verify product is added successfully
 * 5. Navigate to cart and verify product
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class TC05_AddToCartTest extends BaseClass {

	/**
	 * Test Method: Verify Add To Cart Functionality
	 * Groups: Regression, Master
	 * 
	 * Expected Result: Product should be added to cart successfully
	 */
	@Test(groups = {"Regression", "Master"})
	public void verifyAddToCart() {

		logger.info("===== Starting Test: Add To Cart =====");

		try {
			// Step 1: Search for product
			HomePage homePage = new HomePage(driver);
			homePage.enterSearchKeyword("MacBook");
			homePage.clickSearchButton();

			// Step 2: Verify product is displayed
			SearchPage searchPage = new SearchPage(driver);
			Assert.assertTrue(searchPage.isProductDisplayed(), "Product not found");
			logger.info("Product found: " + searchPage.getFirstProductName());

			// Step 3: Click on product
			searchPage.clickFirstProduct();

			// Step 4: Add product to cart
			ProductPage productPage = new ProductPage(driver);
			String productName = productPage.getProductName();
			logger.info("Adding product to cart: " + productName);
			productPage.clickAddToCart();

			// Step 5: Verify success message
			Assert.assertTrue(productPage.isSuccessMessageDisplayed(), 
					"Success message not displayed");
			logger.info("Product added to cart successfully");

			// Step 6: Navigate to cart
			productPage.clickCartButton();
			productPage.clickViewCart();

			// Step 7: Verify product in cart
			CartPage cartPage = new CartPage(driver);
			Assert.assertTrue(cartPage.isProductInCart(productName), 
					"Product not found in cart");
			logger.info("Product verified in cart");

		} catch (Exception e) {
			logger.error("Add to cart test failed: " + e.getMessage());
			Assert.fail("Test failed due to exception");
		}

		logger.info("===== Test Completed: Add To Cart =====");
	}
}
