package practice.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import practice.AbstractComponents.AbstractComponents;

public class OrderPage extends AbstractComponents{
	WebDriver driver;
	public OrderPage(WebDriver driver) {
		super(driver);
this.driver=driver;
PageFactory.initElements(driver, this);
	
	}
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> orderprod; 
	
	public boolean verifyopprod(String productname) {
	boolean match =orderprod.stream().anyMatch(prod->prod.getText().equalsIgnoreCase(productname));
	return match;
	}
	
	
	
}
