package com.selenimProject;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {
	public static void main(String[] args) throws InterruptedException {
		// lauching the browser
		ChromeDriver driver=new ChromeDriver();
		
		Thread.sleep(2000);
		
		//maximise the window
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
//		//minimise the browser
//		driver.manage().window().minimize();
//		
//		Thread.sleep(2000);
//		
//		
//		//getting full screen
//		driver.manage().window().fullscreen();
		
		//fetching the size of the window
//		Dimension size=driver.manage().window().getSize();
//		System.out.println(size);
		
		//setting the size of the window  
//		driver.manage().window().setSize(new Dimension(400,700));
		
		//fetching the position of the window
//		Point position=driver.manage().window().getPosition();
//		System.out.println(position);
		
		//setting the position of the window
		driver.manage().window().setPosition(new Point(5,8));
		
//		Thread.sleep(2000);
//		
//		//navigate to the flipkart application
//		driver.get("https://www.flipkart.com");	
		
		//fetch the title of the filpkart application
//		String title=driver.getTitle();
//		System.out.println(title);
		
		//fetching the url of the flipkart application
//		String url=driver.getCurrentUrl();
//		System.out.println(url);
		
		//fetching the sourcecode of the appln
//		String sourcecode=driver.getPageSource();
//		System.out.println(sourcecode);
//		
//		Thread.sleep(2000);
//		//close the window
////		driver.close();
//		driver.quit();
		
		
	}

}
