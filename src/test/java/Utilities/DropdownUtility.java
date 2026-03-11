package Utilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import java.util.List;
import java.util.stream.Collectors;

public class DropdownUtility {

	public void selectByVisibleText(WebElement element, String text) {
		Select select = new Select(element);
		select.selectByVisibleText(text);
	}

	public void selectByValue(WebElement element, String value) {
		Select select = new Select(element);
		select.selectByValue(value);
	}

	public void selectByIndex(WebElement element, int index) {
		Select select = new Select(element);
		select.selectByIndex(index);
	}

	public String getSelectedOption(WebElement element) {
		Select select = new Select(element);
		return select.getFirstSelectedOption().getText();
	}

	/*
	 * 
	 * 
	 */
	public List<String> getAllOptions(WebElement element) {
		Select select = new Select(element);
		return select.getOptions().stream()
				.map(WebElement::getText)
				.collect(Collectors.toList());
	}

	public boolean isMultiSelect(WebElement element) {
		Select select = new Select(element);
		return select.isMultiple();
	}
}
