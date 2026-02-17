package com.rb.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.rb.util.Scroll;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {
	@Test(priority=0,groups="smoke")
	public void openFacebook() throws InterruptedException {

		// open cricbuzz
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		// scroll to Bottom
		Scroll.toBottom(driver);
		Thread.sleep(3000);
		driver.quit();

	}

	@Test(priority=10)
	public void loginTest() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		// Launch URL
		// 1. .get() used to open the URL
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(5);
		// .sendKeys method is used to type the input
		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys("student");

		Thread.sleep(3);
		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys("Password123");

		Thread.sleep(3);

		WebElement submitBtn = driver.findElement(By.className("btn"));
		submitBtn.click();
		Thread.sleep(3);
		driver.quit();
	}
}
