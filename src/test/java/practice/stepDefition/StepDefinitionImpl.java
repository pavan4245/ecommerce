package practice.stepDefition;
import java.io.IOException;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import practice.TestComponents.BaseTest;
import practice.pageobjects.CartPage;
import practice.pageobjects.HomePage;
import practice.pageobjects.LoginPage;
import practice.pageobjects.checkoutPage;
import practice.pageobjects.confirmationPage;
public class StepDefinitionImpl extends BaseTest {
	public LoginPage lp;
	public HomePage hp;
	public CartPage cp;
	public checkoutPage co;
	public confirmationPage cfp;
@Given("i landed on login page")
	public void i_landed_on_login_page() throws IOException {
	lp=launchApplication();
}
@Given("^logged in using (.+) and (.+)$")
public void logged_in_using_uname_and_pword(String uname,String pword) {
	 hp =lp.Logindetails(uname, pword);

}
@When("^select (.+) and click add to cart$")
public void select_pname_and_click_add_to_cart(String pname) throws InterruptedException {
	hp.productlist();
	hp.addtocart(pname);
	 cp=hp.gotomycartpage();
	boolean match =cp.verifycartprods(pname);
	Assert.assertTrue(match);
}
@And("^checkout (.+) from cartpage$")
public void checkout_pname_from_cartpage(String pname){
	 co=cp.checkout();

}
@And("selecting the submit order")
public void selecting_the_submit_order() {
	 cfp=co.details("india");
}
@Then ("{string} message is displayed on confirmationPage")
public void message_is_displayed_on_confirmationPage(String conmsg) {
	String confmsg =cfp.getmsg();
	Assert.assertTrue(confmsg.equalsIgnoreCase(conmsg));
}

@Then ("{string} msg to be displayed")
public void msg_to_be_displayed(String emsg) {
	Assert.assertEquals(lp.toastermsg(),emsg);
}















}
