package practiceTestNg;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ContactTest {
	@Test(priority=1)
	public void createContact() {
		Reporter.log("contact is created ",true);
	}
	@Test(priority=2)
	public void useContact() {
		Reporter.log("contact is in use ",true);
	}
	@Test(priority=3)
	public void deleteContact() {
		Reporter.log("contact is deleted ",true);
	}

}
