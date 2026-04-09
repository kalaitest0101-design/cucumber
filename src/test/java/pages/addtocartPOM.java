package pages;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Base.DriverManager;
import utils.WaitUtils;

public class addtocartPOM {
	private WebDriver driver;
    private WaitUtils wait;
    //this is constructor method name class name same
    public addtocartPOM() {
    	this.driver = DriverManager.getDriver();
        this.wait = new WaitUtils(driver);
    }
 // ===== LOCATORS =====
    private By loginButton = By.xpath("//a[@class='ico-login']");
    private By emailField = By.xpath("//input[@class='email']");
    private By passwordField = By.xpath("//input[@class='password']");
    private By signInButton = By.xpath("(//input[@type='submit'])[2]");
    //add to cart page locatores
    private By homepagecomputer = By.xpath("(//div[@class='header-menu']//ul//li//a)[2]");
    private By homepagedesktop = By.xpath("(//h2[@class='title'])[1]");
    private By desktoptopaddtocartbutton = By.xpath("(//input[@type='button'])[3]");
    private By pdppageaddtocartpagebutton = By.xpath("//input[@class='button-1 add-to-cart-button']");
    private By addtocartsuccessmessage = By.xpath("//p[@class='content']");
   
    
    // ===== ACTIONS =====
    public void openLoginPage(String url) {
        driver.get(url);
    }

    public void clickLogin() {

        wait.waitForClickable(loginButton).click();
    }

    public void enterEmail(String email) {
        WebElement e = wait.waitForVisibility(emailField);
        e.clear();
        e.sendKeys(email);
    }

    public void enterPassword(String pass) {
        WebElement p = wait.waitForVisibility(passwordField);
        p.clear();
        p.sendKeys(pass);
    }

    public void clickSignIn() {
        wait.waitForClickable(signInButton).click();
    }

    public void login(String email, String pass) {
        clickLogin();
        enterEmail(email);
        enterPassword(pass);
        clickSignIn();
    }
    
    //===add to cart actions
    
    public void clickcomputer() {
    	wait.waitForClickable(homepagecomputer).click();
    }
    public void  clickdesktop() {
    	wait.waitForClickable(homepagedesktop).click();
    }
    public void clickdesktopaddtocartbutton() {
    	wait.waitForClickable(desktoptopaddtocartbutton).click();
    	
    }
    public void clickpdppageaddtocartbutton() {
    	wait.waitForClickable(pdppageaddtocartpagebutton).click();
    	
    }
    public void togetsuccessfulmessage(String Expectedtext) {
    	String ActualText = wait.waitForVisibility(addtocartsuccessmessage).getText();
    	assertEquals(ActualText, Expectedtext);
    }
    

}
