package TestCases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.SearchPage;
import TestBase.BaseClass;

/**
 * TC03_SearchProductTest - Product Search Functionality Test
 * 
 * Test Objective: Validate product search with valid and invalid keywords
 * Test Type: Data-Driven Test
 * 
 * Test Steps:
 * 1. Enter search keyword in search box
 * 2. Click search button
 * 3. Verify search results based on expected outcome
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class TC03_SearchProductTest extends BaseClass{

	/**
	 * Test Method: Search Product Functionality
	 * Uses DataProvider for multiple test data
	 * 
	 * @param keyword - Product name to search
	 * @param expectedResult - true if product should be found, false otherwise
	 */
	@Test(dataProvider = "searchData")
	public void testSearchFunctionality(String keyword, boolean expectedResult) {
		
		logger.info("==== Starting search test for "+keyword+" =====");
		
		// Step 1: Enter search keyword
		HomePage homepage = new HomePage(driver);
		homepage.enterSearchKeyword(keyword);
		homepage.clickSearchButton();
	
		// Step 2: Validate search results
		SearchPage searchpage = new SearchPage(driver);
		
		// Positive scenario - Product should be found
		if(expectedResult) {
			logger.info("Validating product is displayed");
			Assert.assertTrue(searchpage.isProductDisplayed(),
					"Expected product not found in search result");
			logger.info("Product found: "+searchpage.getFirstProductName());
		}
		// Negative scenario - Product should not be found
		else {
			logger.info("Validating no product is displayed");
			Assert.assertFalse(searchpage.isProductDisplayed(),
					"Unexpected product found in search results");
			logger.info("No product found as expected");
		}
		
		logger.info("==== Search Test completed for "+keyword+" =====");
	}
	
	/**
	 * DataProvider: Provides test data for search functionality
	 * 
	 * @return Object[][] - Array containing search keyword and expected result
	 * Format: {"keyword", expectedResult}
	 */
	@DataProvider(name = "searchData")
	public Object[][] getSearchData() {
		return new Object[][] {
			{"Samsung", true},      // Valid product
			{"iphone", true},       // Valid product
			{"Macbook", true},      // Valid product
			{"SamsungInvalid", false}, // Invalid product
		};
	}
}
