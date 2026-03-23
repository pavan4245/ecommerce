package practice.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import practice.pageobjects.CartPage;
import practice.pageobjects.OrderPage;

public class AbstractComponents {
	
	WebDriver driver;
public AbstractComponents(WebDriver driver) {
this.driver=driver;
PageFactory.initElements(driver, this);
}
@FindBy(css="[routerlink*='cart']")
WebElement homebtn;
@FindBy(css="[routerlink*='myorders']")
WebElement orderbtn;
@FindBy(css=".fa-shopping-cart")
WebElement cartbtn;
@FindBy(css=".fa-sign-out")
WebElement signoutbtn;
public void sleep() {
	try {
		Thread.sleep(15);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
public void waitforelementstoappear(By findby) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
}
public void waitforwebelementstoappear(WebElement wele) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	wait.until(ExpectedConditions.visibilityOf(wele));
}
public void waitforelementstoclickable(By findby) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	wait.until(ExpectedConditions.elementToBeClickable(findby));
}
public void waitforelementtobeinvisible(By findby) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.invisibilityOfElementLocated(findby));
}

public void gotohomepage() {
	homebtn.click();
}
public OrderPage gotoorderPage() {
	
	orderbtn.click();
	OrderPage op = new OrderPage(driver);
	return op;
}
public CartPage gotomycartpage() {
	cartbtn.click();
	CartPage cp = new CartPage(driver);
	return cp;
	
}
public void signout() {
	signoutbtn.click();
}
}
