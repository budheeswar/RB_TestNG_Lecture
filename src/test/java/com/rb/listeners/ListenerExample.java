package com.rb.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.rb.util.DriverUtil;

@Listeners(MyListener.class)
public class ListenerExample {
  @Test
  public void launchDriver() {
	  
	  WebDriver driver = DriverUtil.getDriver();
	  driver.get("https://practicetestautomation.com/practice-test-login/");
	  Assert.assertTrue(true);
	  
	  DriverUtil.quitDriver();
	  
	  
  }
}
