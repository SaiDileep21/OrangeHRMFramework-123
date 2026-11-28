package practiceTestNg;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class HardAssertionTest {
	@Test
	public void hardAssertion() {
		Reporter.log("step1",true);
		Reporter.log("step2",true);
		Assert.assertEquals("hello","hello");
		Reporter.log("step3",true);
		Reporter.log("step4",true);
	}
	

}
