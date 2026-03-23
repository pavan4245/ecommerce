package practice.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import practice.AbstractComponents.AbstractComponents;

public class checkoutPage extends AbstractComponents{
	
	WebDriver driver;
	public checkoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement country;
	@FindBy(xpath="//button[contains(@class,'ta-item')][2]")
	WebElement selcoun;
	By selcountry =By.xpath("//button[contains(@class,'ta-item')][2]");
	By coptions =By.cssSelector(".ta-results");
	@FindBy(css=".action__submit")
	WebElement submitbtn;
	By subbtn =By.cssSelector(".action__submit");
	public confirmationPage details(String cname) {
		country.sendKeys(cname);
		waitforelementstoappear(coptions);
		waitforelementstoclickable(selcountry);
		selcoun.click();
		waitforelementstoappear(subbtn);
		submitbtn.click();
		return new confirmationPage(driver);
	}
	
}
