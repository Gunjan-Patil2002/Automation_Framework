package GenricUtilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import org.apache.commons.lang3.RandomStringUtils;
import java.time.Duration;
import java.util.Date;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import TestBase.BaseClass;

public class Genericutils extends BaseClass {

	public static WebElement WaitforElement(WebDriver driver, WebElement Locator, int timeout) {
		WebDriverWait Mywait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		Mywait.until(ExpectedConditions.presenceOfElementLocated((By) Locator));
		return driver.findElement((By) Locator);
	}

	public void waitForVisibility(WebElement element, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void waitForClickability(WebElement element, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public String randomString() {
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		logger.info("Generated random string: " + generatedString);
		return generatedString;
	}

	public String randomNumber() {
		String generatedNumber = RandomStringUtils.randomNumeric(10);
		logger.info("Generated random number: " + generatedNumber);
		return generatedNumber;
	}

	public String randomAplaNumeric() {
		String generatedString = RandomStringUtils.randomAlphabetic(4);
		String generatedNumber = RandomStringUtils.randomNumeric(3);
		String result = generatedString + generatedNumber;
		logger.info("Generated random alphanumeric string: " + result);
		return result;
	}

	public String generateRandomEmail() {
		return "test" + randomAplaNumeric() + "@automation.com";
	}

	public void scrollToElement(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public void clickUsingJS(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}

	public String getPageTitle() {
		return driver.getTitle();
	}

	public void refreshPage() {
		driver.navigate().refresh();
	}

	public void navigateBack() {
		driver.navigate().back();
	}

	public void navigateForward() {
		driver.navigate().forward();
	}
}
