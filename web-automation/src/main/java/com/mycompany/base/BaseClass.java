package com.mycompany.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {

	//private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	protected String baseUrl = "https://www.linkedin.com";
	
	public WebDriver driver;
	
	/*public WebDriver getDriver() {
		return driver.get();
		
	}*/
	
	
	@Parameters("browsers")
	@BeforeMethod
	public void setUp(@Optional("firefox")String browsers) {
		//baseUrl = System.setProperty(baseUrl, "https://www.linkedin.com");
		System.out.println(" URL is set" + baseUrl);
		switch(browsers) {
			case "chrome" : 
				driver = new ChromeDriver();
				break;
			case "firefox":
				driver = new FirefoxDriver();
				break;
			default:
				throw new IllegalArgumentException(" Browser " + browsers + " not supported");
					
		}
		
		driver.manage().window().maximize();
		driver.get(baseUrl);
		WebDriverWait wait  = new WebDriverWait(driver, Duration.ofSeconds(10));		
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver!= null) {
			driver.quit();
			//driver.remove(); // Cleanup threadlocal variable
		}
	}
	
	
}
