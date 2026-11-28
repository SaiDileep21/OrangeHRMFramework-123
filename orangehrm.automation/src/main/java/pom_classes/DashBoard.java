package pom_classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoard {
	public DashBoard(WebDriver driver) {
		PageFactory.initElements(driver, this );
	}
	@FindBy(linkText="PIM")
	private WebElement pim;
	
	public WebElement getPim() {
		return pim;
	}

}
