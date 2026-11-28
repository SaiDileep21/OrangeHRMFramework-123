package practiceTestNg;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ConfigurationAnnoatation {
	@BeforeSuite
	public void configBS() {
		Reporter.log("Execute BeforeSuite",true);
	}
	@BeforeMethod
	public void configBM() {
		Reporter.log("execute BeforeMethod",true);
	}
	@BeforeClass
	public void configBC() {
		Reporter.log("execute BeforeClass",true);
	}
	@Test
	public void createContact() {
		Reporter.log("contact is created",true);
	}
	@Test
	public void createContactWithNumber() {
		Reporter.log("contact is created with number",true);
	}
	@AfterMethod
	public void configAM() {
		Reporter.log("execute after method",true);
	}
	@AfterClass
	public void configAC() {
		Reporter.log("execute AfterClass",true);
	}
	@AfterSuite
	public void configAS() {
		Reporter.log("execute AfterSuite",true);
	}

}
