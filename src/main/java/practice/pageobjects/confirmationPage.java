package practice.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import practice.AbstractComponents.AbstractComponents;

public class confirmationPage extends AbstractComponents{
		
		
		WebDriver driver;
		public confirmationPage(WebDriver driver) {
			super(driver);
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		@FindBy(xpath="//h1[@class='hero-primary']")
		WebElement confirmmsg;
		By cmsg =By.xpath("//h1[@class='hero-primary']");
		public String getmsg() {
			waitforelementstoappear(cmsg);
			return confirmmsg.getText();
			}

}
