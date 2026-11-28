package practiceTestNg;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class dependsOnMethodTest {
	@Test
	public void createOrder() {
		Reporter.log("order is created ",true);
	}
	@Test(dependsOnMethods="createOrder")
	public void BillingOrder() {
		Reporter.log("paid the bill",true);
		
	}
	

}
