package Base;

import pages.LoginPagePOM;
import utils.configReader;

public class CommonLogin {
	private static boolean loggedIn = false;

    private CommonLogin() {}

    public static void loginIfRequired() {

        if (loggedIn) return;

        LoginPagePOM loginPage = new LoginPagePOM();

        loginPage.openLoginPage(configReader.get("APP_URL"));
        loginPage.clickLogin();
        loginPage.enterEmail(configReader.get("USERNAME"));
        loginPage.enterPassword(configReader.get("PASSWORD"));
        loginPage.clickSignIn();

     //   loginPage.clickUserAfterLogin();
        if (!loginPage.isLogoutDisplayed()) {
            throw new RuntimeException("Login failed");
        }

        loggedIn = true;
    }

    
    public static void reset() {
        loggedIn = false;
    }
}
