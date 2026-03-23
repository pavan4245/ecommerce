package practice.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import practice.AbstractComponents.AbstractComponents;

public class HomePage extends AbstractComponents{
WebDriver driver;
public HomePage(WebDriver driver) {
	super(driver);
	this .driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(css=".mb-3")
List<WebElement> products;
By cartbtn =By.cssSelector(".card-body button:last-of-type");
By prods =By.cssSelector(".mb-3");
By toastmsg=By.cssSelector("#toast-container");
By spinner=By.cssSelector(".ng-animating");

public List<WebElement> productlist() {
	waitforelementstoappear(prods);
	return products;
}
public void addtocart(String productname) throws InterruptedException {
	WebElement prod = products.stream().filter(product->product.findElement(By.cssSelector("b")).getText()
			.equalsIgnoreCase(productname)).findFirst().orElse(null);
	prod.findElement(cartbtn).click();
	waitforelementstoappear(toastmsg);
	Thread.sleep(1000);
	//waitforelementtobeinvisible(spinner);
//	gotomycartpage();
	//return new CartPage(driver);

}

}
