package orangehrm.automation;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EmployeeLogin {
	public static void main(String[] args) throws IOException, ParseException {
		//create java represeination object of physical file 
		FileReader fis=new FileReader("src/test/resources/commanData.json");
		//pass this physical file into the java object wit the help of JSONParser class 
		JSONParser parser=new JSONParser();
		Object javaobj=parser.parse(fis);
		//convert this java object into json object
		JSONObject obj=(JSONObject)javaobj;
		//read the data 
		String BROWSER=obj.get("browser").toString();
		String URL=obj.get("url").toString();
		String USERNAME=obj.get("username").toString();
		String PASSWORD=obj.get("password").toString();
		
		// launch the browser 
		WebDriver driver=null;
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}
		if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		//maximize the window 
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get(URL);
		//locate the username and enter the data 
		driver.findElement(By.name("username")).sendKeys(USERNAME);
		//locate the password and enter the data 
		driver.findElement(By.name("password")).sendKeys(PASSWORD);
		//click on login button
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		
	}

}
