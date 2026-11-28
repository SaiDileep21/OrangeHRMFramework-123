package pom_classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPage {
	public PimPage(WebDriver driver) {
		PageFactory.initElements(driver,this );
	}
	@FindBy(xpath="//button[contains(.,' Add ')]")
	private WebElement add;

	public WebElement getAdd() {
		return add;
	}
	
	
	

}
