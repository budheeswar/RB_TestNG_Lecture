package com.rb.listeners;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.rb.util.CommonUtils;
import com.rbextentreporgen.ExtentManager;

public class MyListener implements ITestListener{
	
	/*
	 * TestNGListeners --> Apart from executing the test cases if we want extra features like logging,
	 * screenshots, creating reports then we can make use of TestNG Listeners
	 * 
	 * two components 1.ITestListener 2.ITestResult
	 * 
	 */
	ExtentReports extent = ExtentManager.getInstance();
	ExtentTest test;
	
	@Override
	public void onTestStart(ITestResult result) {
//		System.out.println("On Test Start");
//		System.out.println("NAme "+result.getName());
		test = extent.createTest(result.getName());
		
	}
	@Override
	public void onTestSuccess(ITestResult result) {
//		System.out.println("On Test Success");
		System.out.println("TestName "+result.getTestName());
		test.pass("Test Passed");
		test.info("Exectuing test case");
	}
	@Override
	public void onTestFailure(ITestResult result) {
		test.fail("Test Fail");
		System.out.println("On Test Failure");
		System.out.println("Failed due to "+result.getThrowable().getLocalizedMessage());
		String screenshotpath = System.getProperty("user.dir")+"/target/screenshots/"+result.getName()+".png";
		try {
			CommonUtils.takePicture(screenshotpath);
			System.out.println("Error Screenshot taken successfully");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("On Test Skipped");
	}
	
	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
	

}
