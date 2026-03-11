package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/*
 * MyAccountPage
 * Handles user account page validations
 */

public class MyAccountPage extends BasePage {

    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//h2[contains(text(),'My Account')]")
    WebElement headingMyAccount;

    @FindBy(linkText = "Logout")
    WebElement linkLogout;

    /*
     * Verifies user is on My Account page
     */
    public boolean isMyAccountPageDisplayed() {
        try {
            return headingMyAccount.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLogout() {
        linkLogout.click();
    }
}
