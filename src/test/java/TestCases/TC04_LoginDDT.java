package TestCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import TestBase.BaseClass;
import Utilities.ExcelUtility;

public class TC04_LoginDDT extends BaseClass{

	
	//Data valid - login success - test pass - logout
	//data valid  - lognfailed - testfail
	
	//data invalid - login success - test fail - logout
	//data invalid - login failed - test pass
	 
	
	@Test(dataProvider = "LoginData")
	public void verifyingLoginDDT(String email, String pwd, String expected) {
		
		logger.info("=== Starting Login test for :"+ email +" ======");
		
		try {
			
			HomePage homepage = new HomePage(driver);
			homepage.clickMyAccount();
			homepage.clickLogin();
			
			LoginPage loginpage = new LoginPage(driver);
			loginpage.enterEmail(email);
			loginpage.enterPassword(pwd);
			loginpage.clickLogin();
			
			MyAccountPage accountpage = new MyAccountPage(driver);
			
			boolean loginstatus = accountpage.isMyAccountPageDisplayed();
			
			if(expected.equalsIgnoreCase("valid")) {
				Assert.assertTrue(loginstatus, "Login successful");
				logger.info("Login passed valid (data)");
				accountpage.clickLogout();
			}
			
			else if (expected.equalsIgnoreCase("Invalid")) {
				Assert.assertFalse(loginstatus,"Login should fail");
				
				String warningmsg =loginpage.getLoginWarningMessage();
				Assert.assertTrue(warningmsg.contains("No match"), "Warning message not displayed for inavlid login");
				
				logger.info("Login failed as exepcted (Invaliddata)");
			}
		}
		catch (Exception e) {
			
			logger.error("Exception occured:" + e.getMessage());
			Assert.fail("Test failed due to exception");
		}
		logger.info("=== Test Completed for :"+ email +" ======");

	}
	
	
	
	@DataProvider(name = "LoginData")
	public Object[][] getData() throws IOException {
		
		String path = System.getProperty("user.dir")+"/testData/TestData.xlsx";
		
		ExcelUtility excel = new ExcelUtility(path);
		
		int rows = excel.getRowCount("Sheet1");
		int cols = excel.getCellCount("Sheet1",1);
		
		Object[][] data = new Object[rows][cols];
		
		for(int i=1 ;i<= rows ;i++) {
			
			for(int j=0 ;j< cols ;j++) {
				
				data [i-1][j] = excel.getCellData("Sheet1", i, j);
			}
		}
		return data;
		
	}
}
