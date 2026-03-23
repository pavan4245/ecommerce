package practice.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import practice.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents{
	WebDriver driver;
		public CartPage(WebDriver driver) {
			super(driver);
			this .driver=driver;
			PageFactory.initElements(driver, this);
		}
		@FindBy(css=".totalRow button")
		WebElement checkoutbtn;
		
		@FindBy(css=".cartSection h3")
		List<WebElement> cartproducts;
		By products =By.cssSelector(".cartSection h3");
		By checkbtn=By.cssSelector(".cartSection h3");
		
		public List<WebElement> cartlist() {
			waitforelementstoappear(products);
			return cartproducts;
		}
		public Boolean verifycartprods(String productname) {
			waitforelementstoappear(products);
		Boolean match =cartproducts.stream().anyMatch(product->product.getText()
				.equalsIgnoreCase(productname));
			return match;
		}
		public checkoutPage checkout() {
			waitforelementstoclickable(checkbtn);
			checkoutbtn.click();
			return new checkoutPage(driver);
		}
}
