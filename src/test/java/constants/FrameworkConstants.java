package constants;

public final class FrameworkConstants {

    // Prevent instantiation
    private FrameworkConstants() {}

    /* =======================
       PROJECT INFORMATION
       ======================= */
    public static final String PROJECT_NAME = "E com";

    /* =======================
       APPLICATION DETAILS
       ======================= */
    public static final String BASE_URL =
            "https://testautomationpractice.blogspot.com/";

    /* =======================
       TIMEOUT CONFIGURATION (Seconds)
       ======================= */
    public static final int IMPLICIT_WAIT = 0;          // Best practice = 0
    public static final int EXPLICIT_WAIT = 20;
    public static final int PAGE_LOAD_TIMEOUT = 30;

    /* =======================
       FILE PATHS
       ======================= */
    public static final String PROJECT_PATH =
            System.getProperty("user.dir");

    public static final String CONFIG_FILE_PATH =
            PROJECT_PATH + "/src/test/resources/config/config.properties";

    public static final String SCREENSHOT_PATH =
            PROJECT_PATH + "/target/screenshots/";

    public static final String EXTENT_REPORT_PATH =
            PROJECT_PATH + "/test-output/SparkReport/";

    public static final String PDF_REPORT_PATH =
            PROJECT_PATH + "/test-output/PdfReport/";

    public static final String FAILED_TESTS_FILE =
            PROJECT_PATH + "/target/failed.txt";

    /* =======================
       RETRY CONFIGURATION
       ======================= */
    public static final int RETRY_COUNT = 1;

    /* =======================
       BROWSER NAMES
       ======================= */
    public static final String CHROME = "chrome";
    public static final String FIREFOX = "firefox";
    public static final String EDGE = "edge";
}
