package com.rb.annotations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.rb.util.Scroll;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Websites {

	WebDriver driver = null;

	@Test(priority=1)
	public void launchWebsite() throws InterruptedException {

		// Launch URL
		// 1. .get() used to open the URL
//		driver.get("https://practicetestautomation.com/practice-test-login/");
//		Thread.sleep(5);
		// .sendKeys method is used to type the input
//		WebElement username = driver.findElement(By.id("username"));
//		username.sendKeys("student");
//
//		Thread.sleep(3);
//		WebElement password = driver.findElement(By.name("password"));
//		password.sendKeys("Password123");
//
//		Thread.sleep(3);
//
//		WebElement submitBtn = driver.findElement(By.className("btn"));
//		submitBtn.click();
//		Thread.sleep(3);
		System.out.println("LAUNCH WEBSITE");

	}

	@Test(priority = 2)
	public void launchCricbuzz() throws InterruptedException {
		

//		driver.get("https://www.cricbuzz.com/");
//		Thread.sleep(3000);
		// scroll to Bottom
//		Scroll.toBottom(driver);
//		Thread.sleep(3000);
		// Scroll.toTop(driver);
		// Thread.sleep(2000);
		System.out.println("CRICBUZZ");
	}
	@Test
	public void test1() {
		System.out.println("TEST1");
	}
	@Test
	public void test2() {
		System.out.println("TEST2");
	}
	@Test
	public void test3() {
		System.out.println("TEST3");
	}
	@Test
	public void test4() {
		System.out.println("TEST4");
	}

	@BeforeMethod
	public void beforeTest() {
//		WebDriverManager.chromedriver().setup();
//		driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@AfterMethod
	public void afterTest() {
//		driver.quit();
	}

}
