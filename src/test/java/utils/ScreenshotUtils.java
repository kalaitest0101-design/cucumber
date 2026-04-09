package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;

public class ScreenshotUtils {
    public static byte[] captureScreenshot(WebDriver driver) throws Exception {

        // Take screenshot as FILE (important)
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Convert file → bytes
        return Files.readAllBytes(src.toPath());
    }
}
