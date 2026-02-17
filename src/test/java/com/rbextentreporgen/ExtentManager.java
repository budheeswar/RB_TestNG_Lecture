package com.rbextentreporgen;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	/*
	 * It is a third part tool used to generate HTML reports for tests
	 * Instead of Normal TstNG report we can use Extent report to give extra features like Test Status, Good UI,
	 * Logs, Screenshots
	 * 
	 * two components 1. ExtentReport 2. ExtentTest
	 * 
	 * 
	 */
	public static ExtentReports extent;
	public static ExtentReports getInstance() {
		if(extent ==null) {
			ExtentSparkReporter reporter = new ExtentSparkReporter("target/extentReports/ExtentReport.html");
			reporter.config().setReportName("Deva Automation Report");
			reporter.config().setDocumentTitle("Test Automation Practice Document");
			
			extent = new ExtentReports();
			extent.attachReporter(reporter);
			
			extent.setSystemInfo("Tester", "Deva");
			extent.setSystemInfo("Environment", "QA");
			
		}
		return extent;
	}

}
