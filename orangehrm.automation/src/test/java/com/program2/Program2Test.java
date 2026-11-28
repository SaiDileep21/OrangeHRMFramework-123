package com.program2;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Program2Test {
	@Test(groups="smoke")
	public void demo4Test() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.ajio.com/");
		Reporter.log("successfully logged in ajio",true);
	}
	@Test(groups="regression")
	public void demo5Test() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.myntra.com/");
		Reporter.log("successfully logged in myntra",true);
	}
	@Test(groups="regression")
	public void demo6Test() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://preprod.topbrains.com/");
		Reporter.log("successfully logged in preprod",true);
	}

}
