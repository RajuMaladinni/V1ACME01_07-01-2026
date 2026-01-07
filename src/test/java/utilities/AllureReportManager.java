package utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import io.qameta.allure.Attachment;
import testBase.BaseClass;

public class AllureReportManager implements ITestListener{
	

	//===============================
    // 🔹 Attach Screenshot to Allure
    //===============================
    @Attachment(value = "Screenshot - {0}", type = "image/png")
    public byte[] captureScreenshot(String name, WebDriver driver) {
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            return new byte[0];
        }
    }

    //===============================
    // 🔹 Attach Log Message to Allure
    //===============================
    @Attachment(value = "{0}", type = "text/plain")
    public String saveLog(String message) {
        return message;
    }

    //=========================================
    // 🔹 Helper: Get WebDriver from Test Class
    //=========================================
    private WebDriver getDriver(ITestResult result) {
        try {
            Object testObj = result.getInstance();
            if (testObj instanceof BaseClass) {
                return ((BaseClass) testObj).getDriver();
            }
        } catch (Exception e) {
            System.out.println("⚠ Unable to retrieve WebDriver: " + e.getMessage());
        }
        return null;
    }

    //===============================
    // 🔹 TestNG Listener Overrides
    //===============================
    @Override
    public void onStart(ITestContext context) {
        System.out.println("=== 🎯 Allure Report Manager Started ===");
        cleanOldAllureResults();
        saveLog("🎯 TEST SUITE STARTED: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("=== 🏁 Allure Report Manager Finished ===");
        saveLog("🏁 TEST SUITE COMPLETED: " + context.getName());
        System.out.println("📊 Allure results saved under: target/allure-results");
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        saveLog("🚀 TEST STARTED: " + testName);
        System.out.println("🚀 Starting test: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        WebDriver driver = getDriver(result);

        saveLog("✅ TEST PASSED: " + testName);

        if (driver != null) {
            captureScreenshot("PASSED - " + testName, driver);
        }

        System.out.println("✅ Test passed: " + testName);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        WebDriver driver = getDriver(result);

        saveLog("❌ TEST FAILED: " + testName);
        saveLog("Error: " + result.getThrowable().getMessage());

        if (driver != null) {
            captureScreenshot("FAILED - " + testName, driver);
        }

        System.out.println("❌ Test failed: " + testName);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        saveLog("⚠ TEST SKIPPED: " + testName);
        System.out.println("⚠ Test skipped: " + testName);
    }

    //===================================
    // 🔹 Clean Old Allure Results Folder
    //===================================
    private void cleanOldAllureResults() {
        try {
            java.io.File allureDir = new java.io.File("target/allure-results");

            if (allureDir.exists()) {
                deleteDirectory(allureDir);
                System.out.println("🧹 Cleaned previous Allure results");
            }

            allureDir.mkdirs();

        } catch (Exception e) {
            System.out.println("⚠ Failed to clean Allure results: " + e.getMessage());
        }
    }

    private void deleteDirectory(java.io.File dir) {
        if (dir.exists()) {
            java.io.File[] files = dir.listFiles();

            if (files != null) {
                for (java.io.File file : files) {
                    if (file.isDirectory()) {
                        deleteDirectory(file);
                    } else {
                        file.delete();
                    }
                }
            }

            dir.delete();
        }
    }


}
