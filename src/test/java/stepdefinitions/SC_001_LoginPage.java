package stepdefinitions;

import org.apache.commons.lang3.RandomStringUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPagePOM;
import utils.configReader;

public class SC_001_LoginPage {
	private LoginPagePOM loginpage;
	//TC_001
	@Given("Open login page")
	public void open_login_page() {
		loginpage = new LoginPagePOM();
		loginpage.openLoginPage(configReader.get("APP_URL"));
	    
	}
	@When("User enters login details")
	public void user_enters_login_details() {
	     loginpage.clickLogin();
	     String randomstring = RandomStringUtils.randomAlphabetic(5);
	     loginpage.enterEmail(randomstring + "@gmail.com");
	    
	     loginpage.enterPassword("Testing@123");
	}
	@When("Click Sign In")
	public void click_sign_in() {
		loginpage.clickSignIn();
	 
	}
	@Then("User should login successfully")
	public void user_should_login_successfully() {
	loginpage.assertTextPresent(loginpage.Accountverification, "kalaipriya71@gmail.com");
	}
	//TC00_2

	@When("User enters invalid {string} and invalid {string} details")
	public void user_enters_invalid_and_invalid_details(String string, String string2) {
		 loginpage.clickLogin();
		loginpage.enterEmail(string);
	    loginpage.enterPassword(string2);
	}
	@Then("User should get proper warning message")
	public void user_should_get_proper_warning_message() {
	    loginpage.assertTextPresent(loginpage.emailerrormessage, "Please enter a valid email address.");
	}
}
