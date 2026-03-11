package TestBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import ReadConfiguration.Readconfiguration;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * BaseClass - Parent class for all test classes
 * Contains common setup, teardown, and utility methods
 * Handles browser initialization, configuration loading, and screenshot capture
 * 
 * @author Ranjeet Kendre
 * @version 1.0
 */
public class BaseClass {

	// Logger instance for logging test execution details
	public static Logger logger;
	
	// WebDriver instance - shared across all tests
	public static WebDriver driver;
	
	// Properties objects for configuration management
	Properties prop;
	Properties pro;

	// Configuration reader instance
	Readconfiguration readconfig = new Readconfiguration();

	// Application configuration variables
	public String BaseURL = readconfig.getApllicationURL();
	public String UserEmail = readconfig.userEmail();
	public String password = readconfig.Password();

	/**
	 * Setup method - Executes before each test class
	 * Initializes browser, logger, and navigates to application URL
	 * 
	 * @param br - Browser name (chrome/firefox/edge) from testng.xml
	 */
	@BeforeClass(groups = { "Sanity", "Regression", "Master" })
	@Parameters({ "browser" })
	public void setup(String br) {
		// Initialize Log4j2 logger
		logger = LogManager.getLogger(this.getClass());
		logger.info("Setting up browser: {}", br);
		
		// Browser selection using WebDriverManager (auto driver management)
		switch (br.toLowerCase()) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			break;
		case "edge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;
		default:
			logger.error("Invalid browser: {}", br);
			throw new IllegalArgumentException("Invalid browser: " + br);
		}

		// Browser configuration
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// Navigate to application URL
		driver.get(BaseURL);
		logger.info("Application launched: {}", BaseURL);
	}

	/**
	 * Teardown method - Executes after each test class
	 * Closes browser and releases resources
	 */
	@AfterClass(groups = { "Sanity", "Regression", "Master" })
	public void teardown() {
		if (driver != null) {
			driver.quit();
			logger.info("Browser closed");
		}
	}
	
	
	/**
	 * screenshot method - For backward compatibility
	 * @param TestCasename - Test case name
	 * @param driver - WebDriver instance
	 * @return Screenshot file path
	 * @throws IOException
	 */
	public static String getScreenshotAs(String TestCasename, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		String Timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		String Name = TestCasename + "-" + Timestamp;
		String Destination = System.getProperty("user.dir") + "/screenshots/" + Name + ".png";
		FileUtils.copyFile(source, new File(Destination));
		return Destination;
	}

}