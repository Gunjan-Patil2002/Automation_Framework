package Utilities;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * AlertUtility - JavaScript Alert Handling Utility
 * Provides methods to handle JavaScript alerts, confirms, and prompts
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class AlertUtility {

	private WebDriver driver;
	private WebDriverWait wait;

	/**
	 * Constructor - Initializes WebDriverWait with 10 seconds timeout
	 * @param driver - WebDriver instance
	 */
	public AlertUtility(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	/**
	 * Accepts JavaScript alert
	 * Waits for alert to be present and clicks OK
	 */
	public void acceptAlert() {
		wait.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().accept();
	}

	/**
	 * Dismisses JavaScript alert
	 * Waits for alert to be present and clicks Cancel
	 */
	public void dismissAlert() {
		wait.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().dismiss();
	}

	/**
	 * Gets text from JavaScript alert
	 * @return Alert text message
	 */
	public String getAlertText() {
		wait.until(ExpectedConditions.alertIsPresent());
		return driver.switchTo().alert().getText();
	}

	/**
	 * Sends text to JavaScript prompt and accepts it
	 * @param text - Text to enter in prompt
	 */
	public void sendTextToAlert(String text) {
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(text);
		alert.accept();
	}
}
