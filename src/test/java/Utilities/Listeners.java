package Utilities;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import TestBase.BaseClass;

public class Listeners extends BaseClass implements ITestListener {

    ExtentTest test;
    ExtentReports extent = ExtentReportTestNG.getReportObject();

    // Using ThreadLocal to manage test instances in parallel execution
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
        extentTest.get().log(Status.INFO, "Test started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        extentTest.get().fail(result.getThrowable());

        if (driver != null) {
            try {
                String screenshotPath = BaseClass.getScreenshotAs(result.getMethod().getMethodName(), driver);
                extentTest.get().addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
            } catch (IOException e) {
                extentTest.get().warning("Screenshot capture failed: " + e.getMessage());
            }
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
