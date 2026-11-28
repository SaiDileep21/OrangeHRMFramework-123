package pom_classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddEmployeePage {
	public AddEmployeePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="firstName")
	private WebElement firstname;
	@FindBy(name="middleName")
	private WebElement middlename;
	@FindBy(name="lastName")
	private WebElement lastname;
	@FindBy(xpath="//div[.='Employee Id']//input")
	private WebElement empid;
	@FindBy(xpath="//button[@type='submit']")
	private WebElement save;
	public WebElement getFirstname() {
		return firstname;
	}
	public WebElement getMiddlename() {
		return middlename;
	}
	public WebElement getLastname() {
		return lastname;
	}
	public WebElement getEmpid() {
		return empid;
	}
	public WebElement getSave() {
		return save;
	}
	
	
	

}
