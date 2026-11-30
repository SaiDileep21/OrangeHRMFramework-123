package pom_classes;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class ContactPage {
	@FindBy(name="contact")
	private WebElement contact;

	public WebElement getContact() {
		return contact;
	}

}
