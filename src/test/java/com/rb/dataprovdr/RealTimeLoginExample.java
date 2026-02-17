package com.rb.dataprovdr;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RealTimeLoginExample {
  @Test(dataProvider ="LoginData", dataProviderClass = DataProviderForLogin.class)
  public void login(String Username, String Password) throws InterruptedException {
	  
	  WebDriverManager.chromedriver().setup();
	  WebDriver driver = new ChromeDriver();
	  
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  
	  driver.get("https://practicetestautomation.com/practice-test-login/");
	  
	  driver.findElement(By.name("username")).sendKeys(Username);
	  driver.findElement(By.name("password")).sendKeys(Password);
	  
	  Thread.sleep(2000);
	  driver.findElement(By.id("submit")).click();
	  Thread.sleep(2000);
	  
	  // Checkign Error messgae displayed or not
	  String SuccessURL ="https://practicetestautomation.com/logged-in-successfully/";
	  String currentURL = driver.getCurrentUrl();
	  SoftAssert soft = new SoftAssert();
	  soft.assertEquals(currentURL, SuccessURL,"User Creditinals are INVALID");
	  driver.quit();
	  
	  soft.assertAll();
	  
  }
//  @DataProvider(name="LoginData")
//  public Object[][] dataProvider() {
//	  
//	  return new Object[][] {
//		  {"student","Password123"},
//		  {"Raj","Raj@123"},
//		  {"Deva","Deva@12345"}
//	  };
//	  
//  }
}
