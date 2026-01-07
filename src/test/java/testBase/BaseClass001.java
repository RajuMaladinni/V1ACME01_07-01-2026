package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;	
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class BaseClass001 {

    protected static WebDriver driver;          // Suite-level WebDriver
    protected static WebDriverWait wait;
    public static Properties prop;
    public static Logger logger = LogManager.getLogger(BaseClass.class);

    //===========================
    // SUITE SETUP (Browser opens ONCE)
    //===========================
    @BeforeSuite(alwaysRun = true)
    @Parameters({"os", "browser"})
    public void beforeSuite(String os, String browser) throws Exception {

        System.out.println("=== 🧩 Test Suite Started ===");

        // Load config only once
        if (prop == null) {
            prop = new Properties();
            FileReader reader = new FileReader("./src/test/resources/config.properties");
            prop.load(reader);
            System.out.println("✅ Properties loaded");
        }

        initializeDriver(browser);  // Browser initializes only ONCE
    }

    //===========================
    // BEFORE EACH CLASS (No driver initialization)
    //===========================
    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        System.out.println("♻ Reusing existing WebDriver for class: " + this.getClass().getSimpleName());
    }

    //===========================
    // BEFORE EACH TEST METHOD
    //===========================
    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        System.out.println("--- ▶ Starting test: " + this.getClass().getSimpleName() + " ---");
        driver.manage().window().maximize();
    }

    //===========================
    // WebDriver Initialization (Called Only Once)
    //===========================
    private void initializeDriver(String browser) {

        System.out.println("🔧 Initializing WebDriver for: " + browser);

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
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        String appUrl = prop.getProperty("appURL");
        System.out.println("🌍 Navigating to: " + appUrl);
        driver.get(appUrl);

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        System.out.println("✅ Browser initialized successfully");
    }

    //===========================
    // AFTER EACH METHOD
    //===========================
    @AfterMethod(alwaysRun = true)
    public void afterMethod(ITestResult result) {

        String name = result.getMethod().getMethodName();

        if (result.getStatus() == ITestResult.FAILURE) {
            System.out.println("❌ FAILED: " + name);
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            System.out.println("✅ PASSED: " + name);
        } else if (result.getStatus() == ITestResult.SKIP) {
            System.out.println("⚠ SKIPPED: " + name);
        }
    }

    //===========================
    // AFTER EACH CLASS
    //===========================
    @AfterClass(alwaysRun = true)
    public void afterClass() {
        System.out.println("=== Completed Class: " + this.getClass().getSimpleName() + " ===");
    }

    //===========================
    // SUITE TEARDOWN (Browser closes ONCE)
    //===========================
    @AfterSuite(alwaysRun = true)
    public void afterSuite() {

        System.out.println("=== 🏁 Test Suite Finished ===");

        try {
            if (driver != null) {
                driver.quit();      // Close browser ONCE
                driver = null;
                System.out.println("🧹 Browser closed successfully");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("📊 Allure results saved under: target/allure-results");
    }

    //===========================
    // Screenshot Utility (Instance based)
    //===========================
    public String captureScreen(String testName) throws IOException {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String path = System.getProperty("user.dir") +
                "\\screenshots\\" + testName + "_" + timestamp + ".png";

        File target = new File(path);
        target.getParentFile().mkdirs();
        Files.copy(src.toPath(), target.toPath());

        return path;
    }

    public WebDriver getDriver() {
        return driver;
    }
}
