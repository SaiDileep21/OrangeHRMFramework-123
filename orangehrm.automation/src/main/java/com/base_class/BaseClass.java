package com.base_class;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import orangehrm.automation.ExcelFileUtility;
import orangehrm.automation.PropertyFileUtility;
import orangehrm.automation.WebdriverUtility;
import pom_classes.LoginPage;

public class BaseClass {
	public WebDriver driver =null;
	public static WebDriver sdriver;
	
	public PropertyFileUtility pf=new PropertyFileUtility();
	public ExcelFileUtility excel=new ExcelFileUtility();
	public WebdriverUtility web=new WebdriverUtility();
	@BeforeSuite
	public void configBS() {
		Reporter.log("database Connectivity",true);
	}
	@BeforeMethod
	public void configBM() throws IOException {
		String URL = pf.getPropertyFile("url");
	    String USERNAME = pf.getPropertyFile("username");
	    String PASSWORD = pf.getPropertyFile("password");

	    // First open the application
	    driver.get(URL);
		//maximize the window
		web.maximize(driver);
		
		//implicitly wait
		web.implicitlyWait(driver);

	    // Then initialize LoginPage
	    LoginPage lp = new LoginPage(driver);

	    // Enter username
	    lp.getUsername().sendKeys(USERNAME);

	    // Enter password
	    lp.getPassword().sendKeys(PASSWORD);

	    // Click login
	    lp.getLogin().click();
	}
	@Parameters("BROWSER")
	@BeforeClass
	public void configBC(String browser) throws IOException {
		String BROWSER=browser;
				//pf.getPropertyFile("browser");
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();	
		}
		if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		sdriver=driver;
	}
	@AfterMethod
	public void configAM() {
		Reporter.log("logout",true);
	}
	@AfterClass
	public void configAC() {
		driver.quit();
		
	}
	@AfterSuite
	public void configAS() {
		Reporter.log("closing the database connectivity",true);
	}

}
