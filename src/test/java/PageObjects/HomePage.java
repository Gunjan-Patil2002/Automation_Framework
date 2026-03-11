package PageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * HomePage - Page Object Model for Home Page
 * Contains all home page elements and actions
 * Handles navigation, search, and menu interactions
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class HomePage extends BasePage {

	/**
	 * Constructor - Initializes page elements
	 * @param driver - WebDriver instance
	 */
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // ========== Web Elements ==========

    @FindBy(xpath = "//span[text()='My Account']")
    WebElement linkMyAccount;

    @FindBy(linkText = "Register")
    WebElement linkRegister;

    @FindBy(linkText = "Login")
    WebElement linkLogin;

    @FindBy(tagName = "a")
    List<WebElement> allLinks;

    @FindBy(tagName = "img")
    List<WebElement> allImages;

    @FindBy(name = "search")
    WebElement searchBox;

    @FindBy(css = "button.btn.btn-default.btn-lg")
    WebElement searchButton;

    @FindBy(linkText = "Desktops")
    private WebElement desktopsMenu;

    @FindBy(linkText = "Show All Desktops")
    private WebElement showAllDesktopsSubmenu;
    
    // ========== Action Methods ==========

    /**
     * Clicks on 'My Account' dropdown
     */
    public void clickMyAccount() {
        linkMyAccount.click();
    }

    /**
     * Clicks on 'Register' link from My Account dropdown
     */
    public void clickRegister() {
        linkRegister.click();
    }

    /**
     * Clicks on 'Login' link from My Account dropdown
     */
    public void clickLogin() {
        linkLogin.click();
    }
    
    /**
     * Returns Desktops menu element for hover actions
     * @return WebElement - Desktops menu
     */
    public WebElement getDesktopsMenu() {
        return desktopsMenu;
    }

    /**
     * Returns Show All Desktops submenu element
     * @return WebElement - Show All Desktops submenu
     */
    public WebElement getShowAllDesktopsSubmenu() {
        return showAllDesktopsSubmenu;
    }

    /**
     * Gets all links and images from the page
     * @return List of WebElements containing all links and images
     */
    public List<WebElement> getAllLinksAndImages() {
        List<WebElement> elements = new ArrayList<>();
        elements.addAll(allLinks);
        elements.addAll(allImages);
        return elements;
    }

    /**
     * Filters and returns only active links (excludes javascript and null hrefs)
     * @param elements - List of WebElements to filter
     * @return List of active WebElements
     */
    public List<WebElement> getActiveLinks(List<WebElement> elements) {
        List<WebElement> activeLinks = new ArrayList<>();
        for (WebElement element : elements) {
            String href = element.getAttribute("href");
            if (href != null && !href.contains("javascript")) {
                activeLinks.add(element);
            }
        }
        return activeLinks;
    }

    /**
     * Searches for a product using search box
     * @param productName - Product name to search
     */
    public void searchProduct(String productName) {
        searchBox.clear();
        searchBox.sendKeys(productName);
        searchButton.click();
    }
    
    /**
     * Enters search keyword in search box
     * @param keyword - Keyword to search
     */
    public void enterSearchKeyword(String keyword) {
        try {
            Thread.sleep(500); // Wait to avoid stale element
            searchBox.clear();
            searchBox.sendKeys(keyword);
        } catch (Exception e) {
            searchBox.sendKeys(keyword);
        }
    }

    /**
     * Clicks on search button
     */
    public void clickSearchButton() {
        searchButton.click();
    }
}
