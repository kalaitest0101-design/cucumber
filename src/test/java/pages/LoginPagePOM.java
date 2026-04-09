package pages;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;
import org.openqa.selenium.WebElement;

import Base.DriverManager;

public class LoginPagePOM {
	private WebDriver driver;
    private WaitUtils wait;

    public LoginPagePOM() {
        this.driver = DriverManager.getDriver();
        this.wait = new WaitUtils(driver);
    }

    // ===== LOCATORS =====
    private By loginButton = By.xpath("//a[@class='ico-login']");
    private By emailField = By.xpath("//input[@class='email']");
    private By passwordField = By.xpath("//input[@class='password']");
    private By signInButton = By.xpath("(//input[@type='submit'])[2]");
    public By Accountverification = By.xpath("//div[@class='header-links-wrapper']");
    private By forgotPwdLink = By.xpath("//a[normalize-space()='Forgot your password?']");
    private By forgotpasswordpagetext=By.xpath("//span[@class='ng-star-inserted']");
  private By logoutText = By.xpath("//a[@class='ico-logout']");
    private By createAccountLink = By.xpath("//a[normalize-space()='Create one here']");
    private By registrationpagetext = By.xpath("//h3[normalize-space()='Create an account']");
    private By invalidemailLocator = By.xpath("//div[@class='ng-star-inserted']");
    private By invalidpasswordLocator = By.xpath("//div[@aria-label='Error']");
    private By emailRequiredMsglocator = By.xpath("//div[contains(text(),'Email is required')]");
    private By passwordRequiredMsglocator = By.xpath("//div[contains(text(),'Password is required')]");
    private By emailFormatMsg = By.xpath("//div[@class='ng-star-inserted']");
public By emailerrormessage = By.xpath("//span[@for='Email']");
    // ===== ACTIONS =====
    public void openLoginPage(String url) {
        driver.get(url);
    }

    public void clickLogin() {

        wait.waitForClickable(loginButton).click();
    }
    public void clickUserAfterLogin() {

        wait.waitForClickable(Accountverification);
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

   
 

    public boolean isLogoutDisplayed() {
        return wait.waitForVisibility(logoutText).isDisplayed();
    }

    public String getLogoutText() {
        return wait.waitForVisibility(logoutText).getText();
    }

    public boolean isEmailErrorMessageDisplayed() {
        return wait.waitForVisibility(invalidemailLocator).isDisplayed();
    }
    public boolean isPasswordErrorMessageDisplayed() {
    	 return wait.waitForVisibility(invalidpasswordLocator).isDisplayed();
    }
    public boolean isEmailRequiredMessageDisplayed() {
        return wait.waitForVisibility(emailRequiredMsglocator).isDisplayed();
    }

    public boolean isPasswordRequiredMessageDisplayed() {
        return wait.waitForVisibility(passwordRequiredMsglocator).isDisplayed();
    }

    public boolean isValidationMessageDisplayed() {
        return isEmailRequiredMessageDisplayed() && isPasswordRequiredMessageDisplayed();
    }

 

    public boolean isEmailFormatErrorDisplayed() {
        return wait.waitForVisibility(emailFormatMsg).isDisplayed();
    }

    public void clickForgotPassword() {
        wait.waitForClickable(forgotPwdLink).click();
    }

    public String isForgotPasswordPopupText() {
        return wait.waitForVisibility(forgotpasswordpagetext).getText().trim();
    }

    public void clickCreateAccount() {
        wait.waitForClickable(createAccountLink).click();
    }

    public String isRegistrationPageDisplayed() {
        return wait.waitForVisibility(registrationpagetext).getText().trim();
    }

    public boolean isSignInButtonEnabled() {
        return wait.waitForVisibility(signInButton).isEnabled();
    }

    public void logout() {
        wait.waitForClickable(logoutText).click();
    }

    public void navigateBack() {
        driver.navigate().back();
    }

    public boolean isLoginPageDisplayed() {
        return driver.getCurrentUrl().contains("login");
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
