package practice.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import practice.AbstractComponents.AbstractComponents;

public class LoginPage extends AbstractComponents{
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="userEmail")
	WebElement userid;
	@FindBy(id="userPassword")
	WebElement password;
	@FindBy(id="login")
	WebElement submitbtn;
	@FindBy(css="[class*='flyInOut']")
	WebElement toaster;
public void goTO() {
	driver.get("https://rahulshettyacademy.com/client/#/auth/login");
}
public HomePage Logindetails(String useremail,String pword) {
	userid.sendKeys(useremail);
	password.sendKeys(pword);
	submitbtn.click();
	return new HomePage(driver);
	
}
public String toastermsg() {
	waitforwebelementstoappear(toaster);
	return toaster.getText();
}
}
