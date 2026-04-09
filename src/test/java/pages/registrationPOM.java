package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Base.DriverManager;
import utils.WaitUtils;

public class registrationPOM {
	private WebDriver driver;
    private WaitUtils wait;
public registrationPOM() {
	this.driver = DriverManager.getDriver();
    this.wait = new WaitUtils(driver);
}
    //LOCATORS
 


private By registerbutton = By.xpath("//a[@class='ico']");
private By male = By.xpath("//input[@id='gender-male']");
private By firstname = By.xpath("//input[@id='FirstName']");
private By lastname = By.xpath("//input[@id='LastName']");
private By email = By.xpath("//input[@id='Email']");
private By password = By.xpath("//input[@id='Password']");
private By confirmpassword = By.xpath("//input[@id='ConfirmPassword']");
private By registrationbutton = By.xpath("//input[@id='register-button']");
public By successfulmsg = By.xpath("//div[@class='result']");



public void openLoginPage(String url) {
    driver.get(url);
}
public void clickregisterbutton() {
	wait.waitForClickable(registerbutton).click();
}
public void clickmale() {
	wait.waitForClickable(male).click();
}

public void enterfirstname(String writefirstname) {
	wait.waitForVisibility(firstname).sendKeys(writefirstname);
}
public void enterlastname(String writelastname) {
	wait.waitForVisibility(lastname).sendKeys(writelastname);
}
public void enteremail(String writeemail) {
	
	wait.waitForVisibility(email).sendKeys(writeemail);
}
public void enterpassword(String writepwd) {
	wait.waitForVisibility(password).sendKeys(writepwd);
}
public void enterconfirmpassword(String writecnfrmpwd) {
	wait.waitForVisibility(confirmpassword).sendKeys(writecnfrmpwd);
}

public void clickregistrationbutton() {
	wait.waitForClickable(registrationbutton).click();
}
public void assertTextPresent(By locator, String expectedText) {
    try {
        // Wait for element to be visible
        WebElement element = wait.waitForVisibility(locator);

        // Get actual text from element
        String actualText = element.getText().trim();

        // Compare expected vs actual
        if (actualText.equals(expectedText)) {
            System.out.println("PASS: Text matched -> " + actualText);
        } else {
            throw new AssertionError("FAIL: Text mismatch. Expected: " 
                    + expectedText + " but found: " + actualText);
        }

    } catch (Exception e) {
        throw new AssertionError("FAIL: Element not found or not visible -> " + locator);
    }
} 
}
