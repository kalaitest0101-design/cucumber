package Base;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import utils.ScreenshotUtils;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
public class Hooks {

    /*@Before
    public void setUp() {
        WebDriver driver = BrowserFactory.createDriver();
        DriverManager.setDriver(driver);
        driver.manage().window().maximize();
    }

    @After
    public void tearDown(Scenario scenario) {

        WebDriver driver = DriverManager.getDriver();

      /*  if (scenario.isFailed() && driver != null) {
            scenario.attach(
                ScreenshotUtils.getScreenshotAsBytes(driver),
                "image/png",
                scenario.getName()
            );
        }

        if (driver != null) {
         // driver.quit();
        //  DriverManager.unload();
        }

    }*/
	 // 🔥 Extent objects
	 // Extent objects
	  @Before
	    public void setUp() {
	        WebDriver driver = BrowserFactory.createDriver();
	        DriverManager.setDriver(driver);
	        driver.manage().window().maximize();
	    }

	  @After
	    public void tearDown(Scenario scenario) {

	        WebDriver driver = DriverManager.getDriver();

	        if (scenario.isFailed() && driver != null) {
	            try {
	                // ✅ FINAL screenshot attach (works for HTML + PDF)
	                scenario.attach(
	                    ScreenshotUtils.captureScreenshot(driver),
	                    "image/png",
	                    "Screenshot"
	                );
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }

	        driver.quit();
	         DriverManager.unload();
	    }
    }
    
   

