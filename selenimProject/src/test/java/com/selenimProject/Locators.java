package com.selenimProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
	public static void main(String[] args) throws InterruptedException {
		//launching the browser
		ChromeDriver driver=new ChromeDriver();
		
	    // maximize the window
		driver.manage().window().maximize();
		
		//implicity wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigating to the application
		driver.get("https://www.shoppersstack.com/");
		
		//locate the login button
//		WebElement login = driver.findElement(By.id("loginBtn"));
//		login.click();
//		
		//locate the login  button with name attribute
//		WebElement login = driver.findElement(By.name("loginBtn"));
//		login.click();
		
		//locate login button
		driver.findElement(By.tagName("button")).click();
		
		//locate forget Password link and click on link
//		WebElement link = driver.findElement(By.linkText("Forgot Password?"));
//		link.click();
		
		//locate the forgot password link with partial link text
//		driver.findElement(By.partialLinkText("Forgot")).click();
		
		//locate forgot password link with tagname
//		driver.findElement(By.tagName("a")).click();
		
//		driver.findElement(By.tagName("button")).click();
		
		
	}

}
