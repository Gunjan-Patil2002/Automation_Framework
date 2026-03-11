package Utilities;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class ExtentReportTestNG {

    public ExtentSparkReporter sparkReporter;

	static ExtentReports extent;
	
	public static ExtentReports getReportObject() {
		
	    String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	    String name = "ExtentReport--" + timestamp;
	    String reportPath = System.getProperty("user.dir") + "/reports/" + name + ".html";

	    ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
	    
	    sparkReporter.config().setReportName("27 Sep Framework - Regression/Smoke Suite");
	    sparkReporter.config().setDocumentTitle("27 Sep Framework Execution Results");
	    sparkReporter.config().setTheme(Theme.DARK);

	    extent = new ExtentReports();
	    extent.attachReporter(sparkReporter);

	    extent.setSystemInfo("Name", "Ranjeet Kendre");
	    extent.setSystemInfo("Suite Name", "Regression");
	    extent.setSystemInfo("OS", System.getProperty("os.name"));
	    extent.setSystemInfo("OS Version", System.getProperty("os.version"));
	    extent.setSystemInfo("Java Version", System.getProperty("java.version"));
	    extent.setSystemInfo("User Timezone", System.getProperty("user.timezone"));
	    extent.setSystemInfo("Machine Name", System.getenv("COMPUTERNAME"));
	    extent.setSystemInfo("Environment", "QA");
	    extent.setSystemInfo("Browser", "Chrome 112");
	    extent.setSystemInfo("Build Version", "v1.2.3");
	    extent.setSystemInfo("Branch Name", "feature/login-tests");

	    
	    return extent;
	}
}