package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * LoginPage - Page Object Model for Login Page
 * Handles all login page elements and actions
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class LoginPage extends BasePage {

	/**
	 * Constructor - Initializes page elements using PageFactory
	 * @param driver - WebDriver instance
	 */
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ========== Web Elements ==========
    
    @FindBy(id = "input-email")
    WebElement txtEmail;

    @FindBy(id = "input-password")
    WebElement txtPassword;

    @FindBy(css = "input[value='Login']")
    WebElement btnLogin;

    @FindBy(xpath = "//div[contains(@class,'alert-danger')]")
    private WebElement loginWarningMessage;

    // ========== Action Methods ==========

    /**
     * Gets login warning/error message text
     * @return Warning message text or null if not displayed
     */
    public String getLoginWarningMessage() {
        try {
            return loginWarningMessage.getText();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Enters email address in email field
     * @param email - Email address to enter
     */
    public void enterEmail(String email) {
        try {
            Thread.sleep(1000); // Wait to avoid stale element
            txtEmail.clear();
            txtEmail.sendKeys(email);
        } catch (Exception e) {
            txtEmail.sendKeys(email);
        }
    }

    /**
     * Enters password in password field
     * @param password - Password to enter
     */
    public void enterPassword(String password) {
        try {
            Thread.sleep(500); // Wait to avoid stale element
            txtPassword.clear();
            txtPassword.sendKeys(password);
        } catch (Exception e) {
            txtPassword.sendKeys(password);
        }
    }

    /**
     * Clicks on Login button
     */
    public void clickLogin() {
        btnLogin.click();
    }

    /**
     * Checks if error message is displayed
     * @return true if error message is visible, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return loginWarningMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
