package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import TestBase.BaseClass;

/**
 * TC02_LoginTest - Login Functionality Test
 * 
 * Test Objective: Validate user login with valid credentials
 * 
 * Test Steps:
 * 1. Navigate to Login page
 * 2. Enter valid email and password
 * 3. Click Login button
 * 4. Verify My Account page is displayed
 * 5. Logout from application
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class TC02_LoginTest extends BaseClass {

	/**
	 * Test Method: Verify Login Functionality
	 * Groups: Regression, Master
	 * 
	 * Expected Result: User should login successfully and My Account page should be displayed
	 */
    @Test(groups = {"Regression", "Master"})
    public void verifyLogin() {

        logger.info("===== Starting Test: Login Test =====");

        try {
            // Step 1: Navigate to Login Page
            HomePage homePage = new HomePage(driver);
            homePage.clickMyAccount();
            homePage.clickLogin();

            // Step 2: Perform Login with valid credentials
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterEmail(UserEmail);
            loginPage.enterPassword(password);
            loginPage.clickLogin();

            // Step 3: Validate Login Success
            MyAccountPage myAccountPage = new MyAccountPage(driver);
            Assert.assertTrue(
                    myAccountPage.isMyAccountPageDisplayed(),
                    "Login Failed - My Account Page not displayed"
            );

            logger.info("Login successful, logging out");
            
            // Step 4: Logout
            myAccountPage.clickLogout();

        } catch (Exception e) {
            logger.error("Login Test Failed: " + e.getMessage());
            Assert.fail("Exception occurred during login test");
        }

        logger.info("===== Test Completed: Login Test =====");
    }
}
