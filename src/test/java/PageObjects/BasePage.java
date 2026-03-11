package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/*
 * BasePage class
 * This class is parent for all page classes.
 * It initializes PageFactory elements.
 */

public class BasePage {

    protected WebDriver driver;  // protected so child classes can access

    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);  // Initialize @FindBy elements
    }
}
