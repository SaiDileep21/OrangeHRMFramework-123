package practiceTestNg;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.base_class.BaseClass;


@Listeners(com.listner.ListnerImplmentation.class)
public class EmployeeTest extends BaseClass{
	@Test
	public void addEmployeeTest() {
		System.out.println("hello");
		String title=driver.getTitle();
		Assert.assertEquals(title, "login");
	}

}
