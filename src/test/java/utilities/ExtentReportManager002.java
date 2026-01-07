package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

/**
 * Extent Report Manager - Fully Optimized Version
 * -----------------------------------------------
 * ✔ Safe for Parallel Runs
 * ✔ Adds Screenshots on Fail
 * ✔ Auto-opens Report (Cross-safe)
 * ✔ Prevents null test object issues
 * ✔ Cleaner logging
 */

public class ExtentReportManager002 implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static String reportName;

    @Override
    public void onStart(ITestContext context) {

        String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        reportName = "ACME-Report-" + timestamp + ".html";

        ExtentSparkReporter spark = new ExtentSparkReporter("./reports/" + reportName);
        spark.config().setDocumentTitle("ACME Automation Report");
        spark.config().setReportName("ACME Functional Regression");
        spark.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(spark);

        // SYSTEM INFORMATION
        extent.setSystemInfo("Application", "ACME");
        extent.setSystemInfo("Module", "Admin");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("OS User", System.getProperty("user.name"));

        String os = context.getCurrentXmlTest().getParameter("os");
        extent.setSystemInfo("Operating System", os);

        String browser = context.getCurrentXmlTest().getParameter("browser");
        extent.setSystemInfo("Browser", browser);

        List<String> groups = context.getCurrentXmlTest().getIncludedGroups();
        if (!groups.isEmpty()) {
            extent.setSystemInfo("Included Groups", groups.toString());
        }
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);

        // Assign Groups as Categories
        for (String group : result.getMethod().getGroups()) {
            extentTest.assignCategory(group);
        }

        // Assign Class Name as Author
        extentTest.assignAuthor(result.getInstance().getClass().getSimpleName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "✔ Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.get().log(Status.FAIL, "❌ Test Failed: " + result.getMethod().getMethodName());
        test.get().log(Status.INFO, result.getThrowable());

        try {
            // Fetch BaseClass instance from the running test
            BaseClass base = (BaseClass) result.getInstance();

            String screenshotPath = base.captureScreen(result.getMethod().getMethodName());

            test.get().addScreenCaptureFromPath(screenshotPath);

        } catch (Exception e) {
            test.get().log(Status.WARNING, "⚠ Unable to attach screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "⚠ Test Skipped: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            test.get().log(Status.INFO, result.getThrowable().getMessage());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();

        // Auto-open Report if supported
        try {
            File reportFile = new File("./reports/" + reportName);

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(reportFile.toURI());
            }

        } catch (IOException e) {
            System.out.println("⚠ Unable to open Extent Report automatically.");
        }
    }
}
