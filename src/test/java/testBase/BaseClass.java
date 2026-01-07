package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager; //Log4j
import org.apache.logging.log4j.Logger;	 //Log4j
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import utilities.DatePickerUtility;

public class BaseClass {
	
	public static WebDriver driver;
    protected static WebDriverWait wait;
    public static Properties prop;
    private static boolean isDriverInitialized = false;
    protected DatePickerUtility datePicker;
    
    
    // Instance logger - each test class will have its own when they extend BaseClass
    public static Logger logger = LogManager.getLogger(BaseClass.class);

    @BeforeSuite(alwaysRun = true)
    public void suiteSetup() throws IOException {
        if (prop == null) {
            prop = new Properties();
            try (FileReader reader = new FileReader("./src/test/resources/config.properties")) {
                prop.load(reader);
                System.out.println("✅ Properties loaded successfully");
            }
        }

        System.out.println("=== 🧩 Test Suite Started ===");
    }

    @Parameters({"os", "browser"})
    @BeforeClass(alwaysRun = true)
    public void classSetup(String os, String browser) {
        System.out.println("=== Setting up for class: " + this.getClass().getSimpleName() + " ===");

        if (!isDriverInitialized) {
            initializeDriver(browser);
            isDriverInitialized = true;
            System.out.println("🌐 WebDriver initialized for the suite");
        } else {
            System.out.println("♻️ Reusing existing WebDriver for class: " + this.getClass().getSimpleName());
        }
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        System.out.println("--- ▶ Starting test method in: " + this.getClass().getSimpleName() + " ---");
        if (driver != null) {
            driver.manage().window().maximize();
        }
    }

    private void initializeDriver(String browser) {
        System.out.println("🔧 Initializing WebDriver for browser: " + browser);

        try {
            switch (browser.toLowerCase()) {
                case "edge":
                    driver = new EdgeDriver();
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                case "chrome":
                default:
                    driver = new ChromeDriver();
                    break;
            }

            driver.manage().deleteAllCookies();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
            driver.manage().window().maximize();

            String appUrl = prop.getProperty("appURL");
            System.out.println("🌍 Navigating to: " + appUrl);
            driver.get(appUrl);

            wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            System.out.println("✅ Browser ready: " + browser);

        } catch (Exception e) {
            System.out.println("❌ Error initializing driver: " + e.getMessage());
            throw new RuntimeException("Failed to initialize WebDriver", e);
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        String status = "";

        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                status = "❌ FAILED";
                // Screenshot will be handled by AllureListener
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                status = "✅ PASSED";
                // Screenshot will be handled by AllureListener
            } else if (result.getStatus() == ITestResult.SKIP) {
                status = "⚠️ SKIPPED";
            }

            System.out.println("--- " + status + " test method: " + methodName + " ---");
        } catch (Exception e) {
            System.out.println("⚠️ Error during afterMethod: " + e.getMessage());
        }
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        System.out.println("=== ✅ Completed class: " + this.getClass().getSimpleName() + " ===");
    }

    @AfterSuite(alwaysRun = true)
    public void suiteTearDown() {
        System.out.println("=== 🏁 Test Suite Completed ===");
        try {
            if (driver != null) {
                driver.quit();
                driver = null;
                isDriverInitialized = false;
                System.out.println("🧹 Browser closed successfully");
            }
        } catch (Exception e) {
            System.out.println("⚠️ Error closing browser: " + e.getMessage());
        }

        System.out.println("📊 Allure Results Directory: target/allure-results");
        System.out.println("✅ To generate report, run:");
        System.out.println("   allure generate target/allure-results --clean -o target/allure-report");
        System.out.println("   allure open target/allure-report");
    }

    // Keep this method for manual screenshot needs in test classes
    public static String captureScreen(String testName) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + testName + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);
        
        // Create screenshots directory if it doesn't exist
        targetFile.getParentFile().mkdirs();
        
        Files.copy(sourceFile.toPath(), targetFile.toPath());
        System.out.println("📸 Screenshot saved to: " + targetFilePath);
        return targetFilePath;
    }
}
