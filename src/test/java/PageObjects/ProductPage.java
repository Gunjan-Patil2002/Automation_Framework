package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * ProductPage - Page Object Model for Product Detail Page
 * Handles product page elements and cart operations
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class ProductPage extends BasePage {

	/**
	 * Constructor - Initializes page elements
	 * @param driver - WebDriver instance
	 */
    public ProductPage(WebDriver driver) {
        super(driver);
    }

    // ================= Web Elements =================

    @FindBy(xpath = "//button[contains(text(),'Add to Cart')]")
    WebElement btnAddToCart;

    @FindBy(css = "div.alert.alert-success")
    WebElement successMessage;

    @FindBy(xpath = "//h1")
    WebElement productTitle;

    @FindBy(id = "button-cart")
    WebElement btnCart;

    @FindBy(xpath = "//a[contains(text(),'View Cart')]")
    WebElement linkViewCart;

    // ================= Action Methods =================

    /**
     * Clicks on Add to Cart button
     */
    public void clickAddToCart() {
        btnAddToCart.click();
    }

    /**
     * Gets success message text after adding product to cart
     * @return Success message text
     */
    public String getSuccessMessage() {
        return successMessage.getText();
    }

    /**
     * Gets product name from product detail page
     * @return Product name
     */
    public String getProductName() {
        return productTitle.getText();
    }

    /**
     * Checks if success message is displayed
     * @return true if success message is visible, false otherwise
     */
    public boolean isSuccessMessageDisplayed() {
        try {
            return successMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Clicks on cart button in header
     */
    public void clickCartButton() {
        btnCart.click();
    }

    /**
     * Clicks on View Cart link from cart dropdown
     */
    public void clickViewCart() {
        linkViewCart.click();
    }
}
