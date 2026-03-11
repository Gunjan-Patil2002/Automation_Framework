package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * SearchPage - Page Object Model for Search Results Page
 * Handles search result page elements and actions
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class SearchPage extends BasePage {

	/**
	 * Constructor - Initializes page elements
	 * @param driver - WebDriver instance
	 */
    public SearchPage(WebDriver driver) {
        super(driver);
    }

    // ================= Web Elements =================

    @FindBy(xpath = "//div[@class='caption']/h4/a")
    private WebElement firstProduct;

    @FindBy(xpath = "//p[contains(text(),'no product')]")
    private WebElement noResultMessage;

    // ================= Action Methods =================

    /**
     * Checks if product is displayed in search results
     * @return true if product is displayed, false otherwise
     */
    public boolean isProductDisplayed() {
        try {
            return firstProduct.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the name of first product in search results
     * @return Product name as String
     */
    public String getFirstProductName() {
        return firstProduct.getText();
    }

    /**
     * Gets no result message when search returns no products
     * @return No result message text or null if not displayed
     */
    public String getNoResultMessage() {
        try {
            return noResultMessage.getText();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Clicks on first product in search results
     */
    public void clickFirstProduct() {
        firstProduct.click();
    }
}
