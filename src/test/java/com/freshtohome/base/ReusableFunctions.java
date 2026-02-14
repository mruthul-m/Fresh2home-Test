package com.freshtohome.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;

import com.freshtohome.utils.PropertyHandler;

public class ReusableFunctions {
	
	WebDriver webDriver;
	Actions actions;
	
	final static Properties props = PropertyHandler.getTestProps();
	
	public WebDriver getDriver() {
		String browser = (String) props.get("browser");
		switch (browser){
		case "chrome": {
			return getChromeDriver();
		}
		case "edge" : {
			return getEdgeDriver();
		}
		default:
			return getChromeDriver();
			
		}
	}
	
	private ChromeDriver getChromeDriver() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments( "--start-maximized", "--guest");
		this.webDriver = new ChromeDriver(options);
		return (ChromeDriver) webDriver;
	}
	
	private EdgeDriver getEdgeDriver() {
		EdgeOptions options = new EdgeOptions();
		options.addArguments( "--start-maximized", "--guest");
		this.webDriver =  new EdgeDriver(options);
		return (EdgeDriver) webDriver;
	}
	
	public String getUrl() {
		return (String) props.getProperty("URL");
	}
	

}
