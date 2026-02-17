package com.rb.assertions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.rb.util.DriverUtil;
import com.rb.util.PropertyLoader;
import com.rb.util.Scroll;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AssertionsTest {
	/*
	 * Assertions two types
	 * 1. Hard assertion - Validation that immediately stops test execution if it fails
	 * 2. Soft Assertion - Validation that does NOT stop execution on failure and 
	 * collects all failures and report them at the end
	 */
	
	@Test(priority = 0)
	public void openCricbuzzTest() throws InterruptedException {

		// open cricbuzz
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.cricbuzz.com/");
		
		Thread.sleep(3000);
		// scroll to Bottom
		Scroll.toBottom(driver);
		Thread.sleep(3000);
		Scroll.toTop(driver);
		
		String title = driver.getTitle();
		// Hard Assertion
		//Assert.assertTrue(title.contains("Cricbuzz.com"),"Title mismatch");
		//Assert.assertEquals(true, title.contains("Cricbuzz.com"));
		SoftAssert soft= new SoftAssert();
		soft.assertTrue(title.contains("Cricbuzz.commmmm"),"title mismatch");
		soft.assertEquals(true, title.contains("Cricbuzz.commmm"),"second assertion error");
		System.out.println(title);
		Thread.sleep(2000);
		driver.quit();
		soft.assertAll();

	}

	@Test(priority = 10)
	public void loginTest() throws InterruptedException {
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver();
        WebDriver driver = DriverUtil.getDriver();
		// Launch URL
		// 1. .get() used to open the URL
		driver.get("https://practicetestautomation.com/practice-test-login/");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(5);
		// .sendKeys method is used to type the input
		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys(PropertyLoader.getPropertyByName("username"));
		
		Thread.sleep(4000);
		System.out.println(driver.getTitle());

		Thread.sleep(3000);
		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys(PropertyLoader.getPropertyByName("password"));

		Thread.sleep(3);

		WebElement submitBtn = driver.findElement(By.className("btn"));
		submitBtn.click();
		Thread.sleep(3000);
		driver.quit();
	}
}
