package TestCases;

import org.testng.annotations.Test;

import PageObjects.HomePage;
import TestBase.BaseClass;
import Utilities.ActionUtilities;

/*
 * TC06_HoverTest
 * Validates hover and submenu click
 */

public class TC06_HoverTest extends BaseClass {

    @Test
    public void verifyHoverAndClick() {

        logger.info("Starting Hover Test");

        HomePage homePage = new HomePage(driver);
        ActionUtilities actions = new ActionUtilities(driver);

        actions.hoverOverElement(homePage.getDesktopsMenu());
        actions.hoverOverElement(homePage.getShowAllDesktopsSubmenu());
        homePage.getShowAllDesktopsSubmenu().click();

        logger.info("Hover Test Completed");
    }
}
