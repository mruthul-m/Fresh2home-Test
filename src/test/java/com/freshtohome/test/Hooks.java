package com.freshtohome.test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.freshtohome.base.ReusableFunctions;

public class Hooks {
	
	final ReusableFunctions reusableFunctions = new ReusableFunctions();
	WebDriver driver;
	
	@BeforeClass
	public void beforeClass() {
		driver = reusableFunctions.getDriver();
		driver.navigate().to((reusableFunctions.getUrl()));
	}
	
	@AfterClass
	public void quitDriver() {
		this.driver.quit();
	}

	
}
