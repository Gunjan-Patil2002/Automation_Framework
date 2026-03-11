package Utilities;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * WaitUtility - Explicit Wait Utility Class
 * Provides reusable explicit wait methods for element interactions
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class WaitUtility {

	private WebDriver driver;
	private WebDriverWait wait;

	/**
	 * Constructor - Initializes WebDriverWait with 30 seconds timeout
	 * @param driver - WebDriver instance
	 */
	public WaitUtility(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}

	/**
	 * Waits until element is visible on page
	 * @param element - WebElement to wait for
	 */
	public void waitForElementVisible(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	/**
	 * Waits until element is clickable
	 * @param element - WebElement to wait for
	 */
	public void waitForElementClickable(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	/**
	 * Waits until element becomes invisible
	 * @param element - WebElement to wait for
	 */
	public void waitForElementInvisible(WebElement element) {
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

	/**
	 * Waits until URL contains specified text
	 * @param urlFragment - Text to check in URL
	 */
	public void waitForUrlContains(String urlFragment) {
		wait.until(ExpectedConditions.urlContains(urlFragment));
	}

	/**
	 * Waits until page title contains specified text
	 * @param title - Text to check in title
	 */
	public void waitForTitleContains(String title) {
		wait.until(ExpectedConditions.titleContains(title));
	}
}
