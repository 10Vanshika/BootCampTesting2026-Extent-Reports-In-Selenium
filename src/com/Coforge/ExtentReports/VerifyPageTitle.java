package com.Coforge.ExtentReports;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.Assert;

import library.Reusability;

public class VerifyPageTitle {
	WebDriver driver;
	ExtentReports report;
	ExtentTest logger;

	@Test
	public void VerifyTitle() {
		report = new ExtentReports("C:/Testing_complete_material/Selenium/extent reports.html");
		logger = report.startTest("Verify Page Title Using Assert");
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();

		logger.log(LogStatus.INFO, "Browser Launch Successfully.");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		logger.log(LogStatus.INFO, "Enter User in Edit box.");

		driver.findElement(By.id("password")).sendKeys("secret_sauce2");
		logger.log(LogStatus.INFO, "Enter Password in Edit box.");

		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		logger.log(LogStatus.INFO, "Click on Sign in Button.");

		Assert.assertTrue(driver.getTitle().contains("Swag Labs"),
				"User not able to login successfully - Invalid Credentials");
		System.out.print("User able to login successfully - Valid Credentials");
		logger.log(LogStatus.PASS, "User Successfully Login Application.");
	}

	@AfterMethod
	public void tearDownMethod(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			String screenShotPath = Reusability.getCurrentDateTime();
			logger.log(LogStatus.FAIL, screenShotPath);
		}
		report.endTest(logger);
		report.flush();
		driver.get("C:/Testing_complete_material/Selenium/extent reports.html");

	}
}
