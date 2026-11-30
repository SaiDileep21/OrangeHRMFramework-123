package com.selenimProject;

import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationMethods {
	public static void main(String[] args) throws InterruptedException {
		//launching the browser
		ChromeDriver driver=new ChromeDriver();
		
		Thread.sleep(2000);
		//maximise the window
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		//navigate to the application
		driver.navigate().to("http://myntra.com");
		
		Thread.sleep(2000);
		
		//navigate to the backward
		driver.navigate().back();
		
		Thread.sleep(2000);
		
		//navigate forword within the webapplication
		driver.navigate().forward();
		
		//refresing the window
		driver.navigate().refresh();
	}

}
