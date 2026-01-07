package testBase;

import java.io.File;
import java.io.FileReader;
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

public class BaseClass002 {

    protected static WebDriver driver;
    public static Properties prop;
    public static Logger logger = LogManager.getLogger(BaseClass.class);

    @BeforeSuite(alwaysRun = true)
    @Parameters({"browser"})
    public void setupSuite(String browser) throws Exception {

        logger.info("=== Test Suite Started ===");

        prop = new Properties();
        prop.load(new FileReader("./src/test/resources/config.properties"));

        switch (browser.toLowerCase()) {
            case "edge": driver = new EdgeDriver(); break;
            case "firefox": driver = new FirefoxDriver(); break;
            default: driver = new ChromeDriver(); break;
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));

        driver.get(prop.getProperty("appURL"));

        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(web -> ((String)((org.openqa.selenium.JavascriptExecutor)web)
                .executeScript("return document.readyState")).equals("complete"));

        logger.info("Application loaded successfully.");
    }

    @BeforeClass(alwaysRun = true)
    public void classStart() {
        logger.info("▶ Starting TestClass: " + this.getClass().getSimpleName());
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod(ITestResult result) {
        String method = result.getMethod().getMethodName();
        switch (result.getStatus()) {
            case ITestResult.SUCCESS: logger.info("✔ PASSED: " + method); break;
            case ITestResult.FAILURE: logger.error("❌ FAILED: " + method); break;
            case ITestResult.SKIP: logger.warn("⚠ SKIPPED: " + method); break;
        }
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownSuite() {
        if (driver != null) {
            driver.quit();
            logger.info("Browser closed. Test suite completed.");
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }
    
    public String captureScreen(String testName) {

        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String path = System.getProperty("user.dir") + "/screenshots/" + testName + "_" + timestamp + ".png";

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        try {
            File dest = new File(path);
            dest.getParentFile().mkdirs();
            Files.copy(src.toPath(), dest.toPath());
        } catch (Exception e) {
            e.printStackTrace();
        }

        return path;
    }

}
