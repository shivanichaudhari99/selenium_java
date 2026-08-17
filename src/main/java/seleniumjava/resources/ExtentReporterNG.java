package seleniumjava.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
	public void getReportObject () {
		
		
		//metadata we are creating by using ExtentSparkReporter
		String path = System.getProperty("user.dir") + "//reports//index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("UI Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		
		ExtentReports extentreport = new ExtentReports();
		extentreport.attachReporter(reporter);
		extentreport.setSystemInfo("Tester", "Shivani");
		
		//by using object of extent report - we are going to create entries for each and every test in the report 
		extentreport.createTest(path);
		
		
		
		
	}

}
