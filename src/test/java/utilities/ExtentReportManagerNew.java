package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.*;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;



public class ExtentReportManagerNew implements ITestListener {
	
	 private static ExtentReports extent;
	    private static ThreadLocal<ExtentTest> childTest = new ThreadLocal<>();
	    private static Map<String, ExtentTest> classLevelTests = new HashMap<>();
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
	        extent.setSystemInfo("Environment", "QA");
	        extent.setSystemInfo("User Name", System.getProperty("user.name"));

	        String os = testContext.getCurrentXmlTest().getParameter("os");
	        extent.setSystemInfo("Operating System", os);

	        String browser = testContext.getCurrentXmlTest().getParameter("browser");
	        extent.setSystemInfo("Browser", browser);
	    }

	    @Override
	    public void onTestStart(ITestResult result) {
	        String className = result.getTestClass().getName();
	        String methodName = result.getMethod().getMethodName();

	        ExtentTest parent = classLevelTests.get(className);
	        if (parent == null) {
	            parent = extent.createTest(className);
	            classLevelTests.put(className, parent);
	        }

	        ExtentTest child = parent.createNode(methodName);
	        child.assignCategory(result.getMethod().getGroups());
	        childTest.set(child);
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        childTest.get().log(Status.PASS, "PASS: " + result.getMethod().getMethodName());
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        childTest.get().log(Status.FAIL, "FAIL: " + result.getMethod().getMethodName());
	        childTest.get().log(Status.INFO, result.getThrowable().getMessage());

	        try {
	            BaseClass base = (BaseClass) result.getInstance();
	            String path = base.captureScreen(result.getMethod().getMethodName());
	            childTest.get().addScreenCaptureFromPath(path);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        childTest.get().log(Status.SKIP, "SKIPPED: " + result.getMethod().getMethodName());
	    }

	    @Override
	    public void onFinish(ITestContext testContext) {
	        extent.flush();

	        String pathOfExtentReport = System.getProperty("user.dir") + "\\reports\\" + repName;

	        try {
	            Desktop.getDesktop().browse(new File(pathOfExtentReport).toURI());
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        
	        
	  	   //email report 
	        try {
	  	   
	        	URL url =new URL("file://"+System.getProperty("user.dir")+ "\\reports\\" + repName);
	  	   
	        	ImageHtmlEmail email =new ImageHtmlEmail();
	        	email.setDataSourceResolver(new DataSourceUrlResolver(url));
	        	email.setHostName("stmp.googleemail.com");
	        	email.setSmtpPort(465);
	        	email.setAuthenticator(new DefaultAuthenticator("rajumaladinni@gmail.com", "password"));
	        	email.setSSLOnConnect(true);
	  	   
	        	email.setFrom("mraju@trellissoft.ai", "Automation QA");
	        	email.setSubject("Automation Test Execution result");
	        	email.setMsg("Hello Please find attached the latest automation test execution report....");
	        	email.addTo("mraju@trellissoft.ai");
	        	email.attach(url, "extent report", "please check report");
	         	email.send();
	  	   
	        }catch(Exception e) {
	        	e.printStackTrace();
	        }
	     
	    }
	    
	



}
