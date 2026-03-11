package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import PageObjects.HomePage;
import PageObjects.LoginPage;
import TestBase.BaseClass;

/**
 * TC07_NegativeLoginTest - Negative Login Scenarios Test
 * 
 * Test Objective: Validate login error handling with invalid credentials
 * Test Type: Negative Testing
 * 
 * Test Scenarios:
 * 1. Login with invalid email
 * 2. Login with invalid password
 * 3. Login with empty credentials
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class TC07_NegativeLoginTest extends BaseClass {

	/**
	 * Test Method: Verify Login with Invalid Email
	 * Priority: 1
	 * Group: Regression
	 * 
	 * Expected Result: Error message should be displayed
	 */
	@Test(groups = {"Regression"}, priority = 1)
	public void verifyLoginWithInvalidEmail() {

		logger.info("===== Starting Test: Invalid Email Login =====");

		// Navigate to login page
		HomePage homePage = new HomePage(driver);
		homePage.clickMyAccount();
		homePage.clickLogin();

		// Attempt login with invalid email
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterEmail("invalid@test.com");
		loginPage.enterPassword(password);
		loginPage.clickLogin();

		// Verify error message is displayed
		Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
				"Error message not displayed for invalid email");
		logger.info("Invalid email login test passed");
	}

	/**
	 * Test Method: Verify Login with Invalid Password
	 * Priority: 2
	 * Group: Regression
	 * 
	 * Expected Result: Error message should be displayed
	 */
	@Test(groups = {"Regression"}, priority = 2)
	public void verifyLoginWithInvalidPassword() {

		logger.info("===== Starting Test: Invalid Password Login =====");

		// Navigate to login page
		HomePage homePage = new HomePage(driver);
		homePage.clickMyAccount();
		homePage.clickLogin();

		// Attempt login with invalid password
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterEmail(UserEmail);
		loginPage.enterPassword("WrongPassword123");
		loginPage.clickLogin();

		// Verify error message is displayed
		Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
				"Error message not displayed for invalid password");
		logger.info("Invalid password login test passed");
	}

	/**
	 * Test Method: Verify Login with Empty Credentials
	 * Priority: 3
	 * Group: Regression
	 * 
	 * Expected Result: Error message should be displayed
	 */
	@Test(groups = {"Regression"}, priority = 3)
	public void verifyLoginWithEmptyCredentials() {

		logger.info("===== Starting Test: Empty Credentials Login =====");

		// Navigate to login page
		HomePage homePage = new HomePage(driver);
		homePage.clickMyAccount();
		homePage.clickLogin();

		// Attempt login without entering credentials
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickLogin();

		// Verify error message is displayed
		Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
				"Error message not displayed for empty credentials");
		logger.info("Empty credentials login test passed");
	}
}
