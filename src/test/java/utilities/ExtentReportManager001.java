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

public class ExtentReportManager001 implements ITestListener {

	  private static ExtentReports extent;
	    private static ExtentTest test;
	    private static String repName;

	    @Override
	    public void onStart(ITestContext testContext) {
	        String testStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	        repName = "Test-Report-" + testStamp + ".html";

	        ExtentSparkReporter sparkreporter = new ExtentSparkReporter(".\\reports\\" + repName);
	        sparkreporter.config().setDocumentTitle("ACME Automation Report");
	        sparkreporter.config().setReportName("ACME Functional Testing");
	        sparkreporter.config().setTheme(Theme.DARK);

	        extent = new ExtentReports();
	        extent.attachReporter(sparkreporter);

	        extent.setSystemInfo("Application", "ACME");
	        extent.setSystemInfo("Module", "Admin");
	        extent.setSystemInfo("Sub-Module", "Dashboard");
	        extent.setSystemInfo("User Name", System.getProperty("user.name"));
	        extent.setSystemInfo("Environment", "QA");

	        String os = testContext.getCurrentXmlTest().getParameter("os");
	        extent.setSystemInfo("Operating System", os);

	        String browser = testContext.getCurrentXmlTest().getParameter("browser");
	        extent.setSystemInfo("Browser", browser);

	        List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
	        if (!includedGroups.isEmpty()) {
	            extent.setSystemInfo("Groups", includedGroups.toString());
	        }
	    }

	    @Override
	    public void onTestStart(ITestResult result) {
	        test = extent.createTest(result.getMethod().getMethodName());
	        test.assignCategory(result.getMethod().getGroups());
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        test.log(Status.PASS, result.getMethod().getMethodName() + " executed successfully");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        test.log(Status.FAIL, result.getMethod().getMethodName() + " failed");
	        test.log(Status.INFO, result.getThrowable().getMessage());

	        try {
	            // Get the driver from the test instance
	            BaseClass base = (BaseClass) result.getInstance();
	            String path = base.captureScreen(result.getMethod().getMethodName());

	            test.addScreenCaptureFromPath(path);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        test.log(Status.SKIP, result.getMethod().getMethodName() + " skipped");
	        if (result.getThrowable() != null) {
	            test.log(Status.INFO, result.getThrowable().getMessage());
	        }
	    }

	    @Override
	    public void onFinish(ITestContext testContext) {
	        extent.flush();

	        String pathOfExtentReport = System.getProperty("user.dir") + "\\reports\\" + repName;
	        File extentReport = new File(pathOfExtentReport);

	        try {
	            Desktop.getDesktop().browse(extentReport.toURI());
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
}
