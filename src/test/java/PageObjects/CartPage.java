package PageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/*
 * CartPage
 * Handles cart dropdown operations
 */

public class CartPage extends BasePage {

    // Constructor
    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Cart button (top right)
    @FindBy(id = "cart-total")
    WebElement cartButton;

    // Cart item list
    @FindBy(css = "ul.dropdown-menu li")
    List<WebElement> cartItems;

    @FindBy(xpath = "//div[@id='content']//td[@class='text-left']/a")
    List<WebElement> cartProductNames;

    @FindBy(xpath = "//a[contains(text(),'Checkout')]")
    WebElement btnCheckout;

    /*
     * Opens cart dropdown and returns all item names
     */
    public List<WebElement> getCartItems() {
        cartButton.click();
        return cartItems;
    }

    /*
     * Get total item count text
     */
    public String getCartSummaryText() {
        return cartButton.getText();
    }

    public boolean isProductInCart(String productName) {
        for (WebElement product : cartProductNames) {
            if (product.getText().contains(productName)) {
                return true;
            }
        }
        return false;
    }

    public void clickCheckout() {
        btnCheckout.click();
    }
}
