package stepdefinitions;

import java.rmi.registry.Registry;

import org.apache.commons.lang3.RandomStringUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.registrationPOM;
import utils.configReader;

public class SC_002_RegisterPage {
	private registrationPOM registerpage;
	@Given("user opens the URL")
	public void user_opens_the_url() {
		registerpage = new registrationPOM();
		registerpage.openLoginPage(configReader.get("APP_URL"));
		registerpage.clickregisterbutton();
	    
	}
	@When("user enter valid details")
	public void user_enter_valid_details() {
		registerpage.clickmale();
		registerpage.enterfirstname("kalai");
		registerpage.enterlastname("priya");
	
		String randomAlphabetic = RandomStringUtils.randomAlphabetic(6);
		registerpage.enteremail(randomAlphabetic+"@gmail.com");
		registerpage.enterpassword("Kalai@123");
		registerpage.enterconfirmpassword("Kalai@123");
	    
	}
	@When("user clicks the register button")
	public void user_clicks_the_register_button() {
	    registerpage.clickregistrationbutton();
	}
	@Then("user registered successfully")
	public void user_registered_successfully() {
	   registerpage.assertTextPresent(registerpage.successfulmsg, 
	            "Your registration completed"
	            );
	}
}
