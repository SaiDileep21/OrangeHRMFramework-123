package com.selenimProject;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class XpathBySurroundings {
	public static void main(String[] args) {
		//launching the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to the appliaction
		driver.get("https://demoapps.qspiders.com/ui/ecommerce?sublist=0&scenario=1");
	}

}
