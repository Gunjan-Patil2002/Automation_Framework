package Utilities;

import java.util.Set;
import org.openqa.selenium.WebDriver;

public class WindowUtility {

	private WebDriver driver;

	public WindowUtility(WebDriver driver) {
		this.driver = driver;
	}

	public void switchToWindow(String windowHandle) {
		driver.switchTo().window(windowHandle);
	}

	public void switchToNewWindow() {
		String currentWindow = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();
		for (String window : windows) {
			if (!window.equals(currentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}
	}

	public void closeCurrentWindow() {
		driver.close();
	}

	public void switchToParentWindow() {
		String parentWindow = driver.getWindowHandles().iterator().next();
		driver.switchTo().window(parentWindow);
	}

	public int getWindowCount() {
		return driver.getWindowHandles().size();
	}
}
