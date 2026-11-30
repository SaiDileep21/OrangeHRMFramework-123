package com.selenimProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorAndXpath {
	public static void main(String[] args) {
		//launching the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//navigate to the appln
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//locate username by using cssSelector
//		driver.findElement(By.cssSelector("input[placeholder=\"Username\"]")).sendKeys("Admin");
		//xpath by contains
//		driver.findElement(By.xpath("//input[contains(@name,'user')]")).sendKeys("Admin");
//		
//		//xpath by attribute
//		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
//		
//		//xpath by text();
//		driver.findElement(By.xpath("//p[text()='Forgot your password? ']")).click();
		
		//xpath By contains
//		driver.findElement(By.xpath(""))
		//xpath by multiple Attributes
		driver.findElement(By.xpath("//input[@class=\"oxd-input oxd-input--active\"  and @name=\"username\"]")).sendKeys("Admin");
		
		//xpath By starts with
//		driver.findElement(By.xpath(""))
		
	}

}
