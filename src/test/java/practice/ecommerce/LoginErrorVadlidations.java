package practice.ecommerce;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import practice.TestComponents.BaseTest;
import practice.pageobjects.CartPage;
import practice.pageobjects.HomePage;

public class LoginErrorVadlidations extends BaseTest {
	@Test(groups={"loginpageerror"})
	public  void wrongpword() throws IOException {
		
		HomePage hp =lp.Logindetails("pavan4245@gmail.com", "Pavan@1234");
		
			Assert.assertEquals(lp.toastermsg(),"Incorrect email  password.");
		
		
}
	@Test
	public void productvalidation() throws InterruptedException {
		String productname="ZARA COAT 3";
	
		HomePage hp =lp.Logindetails("pavan4245@gmail.com", "Pavan@123");
		hp.productlist();
		hp.addtocart(productname);
		CartPage cp=hp.gotomycartpage();
		boolean match =cp.verifycartprods("ZARA COAT 3");
		Assert.assertTrue(match);
	}
	
}