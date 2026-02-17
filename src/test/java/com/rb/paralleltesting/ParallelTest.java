package com.rb.paralleltesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParallelTest {
	@Test
	public void launchEdgeDriver() throws InterruptedException {

		WebDriverManager.edgedriver().setup();
		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://practicetestautomation.com/practice-test-login/");

		driver.findElement(By.name("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password123");

		Thread.sleep(2000);
		driver.findElement(By.id("submit")).click();
		Thread.sleep(2000);

		// Checkign Error messgae displayed or not
		String SuccessURL = "https://practicetestautomation.com/logged-in-successfully/";
		String currentURL = driver.getCurrentUrl();
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(currentURL, SuccessURL, "User Creditinals are INVALID");
		driver.quit();

		soft.assertAll();
	}
}
