package TestCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import GenricUtilities.Genericutils;

import org.testng.Assert;

import PageObjects.AccountRegistrationPage;
import PageObjects.HomePage;
import TestBase.BaseClass;

/**
 * TC01_AccountRegistrationTest - User Registration Test
 * 
 * Test Objective: Validate new user account registration with random data
 * 
 * Test Steps:
 * 1. Navigate to Registration page
 * 2. Fill registration form with random data
 * 3. Submit registration
 * 4. Verify success message
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class TC01_AccountRegistrationTest extends BaseClass {

	// Generic utilities for random data generation
    Genericutils utils = new Genericutils();

    /**
     * Test Method: Verify Account Registration
     * Creates new user account with randomly generated data
     * 
     * Expected Result: Account should be created successfully
     */
    @Test
    public void verifyAccountRegistration() {

        logger.info("===== Starting Test: Account Registration =====");

        try {
            // Step 1: Navigate to Registration Page
            HomePage homePage = new HomePage(driver);
            logger.info("Clicking on My Account");
            homePage.clickMyAccount();
            logger.info("Clicking on Register");
            homePage.clickRegister();

            // Step 2: Generate random test data
            AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
            String firstName = utils.randomString().toLowerCase();
            String lastName = utils.randomString().toUpperCase();
            String email = utils.randomAplaNumeric() + "@gmail.com";
            String phone = utils.randomNumber();
            String password = utils.randomAplaNumeric();

            // Step 3: Fill Registration Form
            logger.info("Entering Registration Details");
            regPage.setFirstName(firstName);
            regPage.setLastName(lastName);
            regPage.setEmail(email);
            regPage.setTelephone(phone);
            regPage.setPassword(password);
            regPage.setConfirmPassword(password);
            regPage.clickPrivacyPolicy();
            regPage.clickContinue();

            // Step 4: Validate Success Message
            String actualMessage = regPage.getConfirmationMessage();
            logger.info("Confirmation Message: " + actualMessage);

            Assert.assertEquals(
                    actualMessage,
                    "Your Account Has Been Created!"
            );

            logger.info("Account Registration Successful");

        } catch (Exception e) {
            logger.error("Exception occurred: " + e.getMessage());
            Assert.fail("Test Failed Due To Exception");
        }

        logger.info("===== Finished Test: Account Registration =====");
    }
}
