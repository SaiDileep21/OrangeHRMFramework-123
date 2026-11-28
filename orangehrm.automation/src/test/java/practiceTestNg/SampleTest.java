package practiceTestNg;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {
	@Test
	public void createProfile() {
		Reporter.log("profile is created",true);
	}
	@Test
	public void editProfile() {
		Reporter.log("profile is edited",true);
	}
	@Test
	public void deleteProfile() {
		Reporter.log("profile is deleted ",true);
	}
	

}
