package orangehrm.automation;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import com.base_class.BaseClass;

import pom_classes.AddEmployeePage;
import pom_classes.DashBoard;
import pom_classes.LoginPage;
import pom_classes.PimPage;

public class AddEmployee extends BaseClass{
	@Test
	public void employeeTest() throws EncryptedDocumentException, IOException {
		//DDT with excel file 
		String FIRSTNAME=excel.getExcelFileData("sheet1", 1, 1);
		String MIDDLENAME=excel.getExcelFileData("sheet1", 1, 2);
		String LASTNAME=excel.getExcelFileData("sheet1", 1, 3); 
		

		//locate the PIM link and click
		DashBoard dash=new DashBoard(driver);
	    dash.getPim().click();
		//locate the add buttton and click
	    PimPage page=new PimPage(driver);
		page.getAdd().click();
		//locate the firstname textfield and enter the first name
		AddEmployeePage add=new AddEmployeePage(driver);
		add.getFirstname().sendKeys(FIRSTNAME);
		//loacte the middleName textfiled and enter the text
		add.getMiddlename().sendKeys(MIDDLENAME);
		//locate the last name and enter the data in the lastname textfield
		add.getLastname().sendKeys(LASTNAME);
		// Wait until loader disappears
		web.waitForLoaderToDisappear(driver);

		// Wait until Save button is clickable
		web.explicitlyWait(driver, add.getSave());
		//click on save button0
		add.getSave().click();
		
	}
}
	


