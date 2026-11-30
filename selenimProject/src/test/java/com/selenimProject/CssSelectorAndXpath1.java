package com.selenimProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorAndXpath1 {
	public static void main(String[] args) {
		//launch the browser
		ChromeDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicitly  wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//navigate to the application
		driver.get("https://student.pentagonspace.in/login");
		
		//locate email textfield with the cssSelector
//		driver.findElement(By.cssSelector("input[placeholder='Enter your email or mobile number']")).sendKeys("saidileep@gmail.com");
//		
//		//locate password Textfield 
//		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("saidileep@123");
		
		//emailtextfield with css selector
		driver.findElement(By.cssSelector("input[type=\"text\"]")).sendKeys("saidileep@gmail.com");
		
		//locate password textfield
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("saidileep@123");
		
		//xpath by contains
		driver.findElement(By.xpath("//button[contains(text(),' Forgot ')]")).click();
		
//		//lovcate the login button
//		driver.findElement(By.xpath("//button[text()=' Sign In']")).click();
		
	}

}
