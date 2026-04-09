package stepdefinitions;

import Base.CommonLogin;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.addtocartPOM;
import utils.configReader;

public class SC_002_addtocart {
	//we are going to create a object as we are declering commenly the pom
	private addtocartPOM addtocartpage;
	@Given("user login the webpage successfully")
	public void user_login_the_webpage_successfully() {
	  //here we are creating object 
		addtocartpage = new addtocartPOM();
		//addtocartpage.openLoginPage(configReader.get("APP_URL"));
		//addtocartpage.login("kalaipriya71@gmail.com", "Testing@123");
		CommonLogin.loginIfRequired();
	}

	@When("user moves to the product page")
	public void user_moves_to_the_product_page() throws InterruptedException {
		
	   addtocartpage.clickcomputer();
	   addtocartpage.clickdesktop();
	   addtocartpage.clickdesktopaddtocartbutton();
	}

	@Then("user clicks add to cart button")
	public void user_clicks_add_to_cart_button() {
	    addtocartpage.clickpdppageaddtocartbutton();
	}

	@Then("user should add that product to cart successfully")
	public void user_should_add_that_product_to_cart_successfully() {
	   addtocartpage.togetsuccessfulmessage("The product has been added to your shopping cart");
	}

}
