package practiceTestNg;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class InvocationCountTest {
	@Test(invocationCount=10)
	public void addProduct() {
		Reporter.log("product is added-->1123",true);
	}

}
