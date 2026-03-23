package practice.ecommerce;


import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import practice.TestComponents.BaseTest;
import practice.TestComponents.Retry;
import practice.pageobjects.CartPage;
import practice.pageobjects.HomePage;
import practice.pageobjects.LoginPage;
import practice.pageobjects.OrderPage;
import practice.pageobjects.checkoutPage;
import practice.pageobjects.confirmationPage;

public class submitorderTest extends BaseTest{
	static String productname="ZARA COAT 3";
	@Test(dataProvider="getdata",groups="purchase")
public  void submitorder(HashMap<String,String> input) throws IOException, InterruptedException {
	//public  void submitorder(String email,String pw,String pro)-multi dimensional array
	HomePage hp =lp.Logindetails(input.get("email"), input.get("pword"));
	hp.productlist();
	hp.addtocart(input.get("product"));
	CartPage cp=hp.gotomycartpage();
	boolean match =cp.verifycartprods(input.get("product"));
	Assert.assertTrue(match);
	checkoutPage co=cp.checkout();
	confirmationPage cfp=co.details("india");
	String confmsg =cfp.getmsg();
	Assert.assertTrue(confmsg.equalsIgnoreCase("Thankyou for the order."));
}
	@Test(dependsOnMethods= {"submitorder"},retryAnalyzer=Retry.class)
	public void verifyorderpage() {
		HomePage hp =lp.Logindetails("pavan4245@gmail.com", "Pavan@123");
		OrderPage op=hp.gotoorderPage();
		Assert.assertTrue(op.verifyopprod(productname));
	}
	@DataProvider  
	public Object[][] getdata() throws IOException {
		//return new Object [][] {{"a","b","c"},{"a","b","c"}}; using multi dimensional array;
/* passing through hashmap;
		HashMap<String,String > hm = new HashMap<String,String>();
		hm.put("email", "pavan9642@gmail.com");
		hm.put("pword", "Pavan@123");
		hm.put("product", "ZARA COAT 3");
	
		HashMap<String,String > hm1 = new HashMap<String,String>();
		hm1.put("email", "pavan4245@gmail.com");
		hm1.put("pword", "Pavan@123");
		hm1.put("product", "ADIDAS ORIGINAL");
		return new Object [][] {{hm},{hm1}};*/
		//json reader
		List<HashMap<String,String>> data=jsontomap(System.getProperty("user.dir")+"\\src\\test\\java\\practice\\datareader\\data.json");
		return new Object [][] {{data.get(0)},{data.get(1)}};
	
	
	
	}
}
