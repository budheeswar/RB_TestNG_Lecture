package com.rb.driverutil;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.rb.util.DriverUtil;

public class DriverUtilExample {
  @Test
  public void getDriverExample() {
	  
	  WebDriver driver = DriverUtil.getDriver();
	  
	  driver.get("https://practicetestautomation.com/practice/");
	  
	  DriverUtil.quitDriver();
  }
}
