
package testCases;

import java.awt.AWTException;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.DashboardPage;
import testBase.BaseClass;
import utilities.LoginUtility;

public class TC002_DashboardPageTest extends BaseClass {
	DashboardPage dash;
    LoginUtility loginUtil;

    @BeforeClass
	public void setupPageObjects() throws AWTException {
	        dash = new DashboardPage(driver);
	        loginUtil = new LoginUtility(driver);
	    }
			
    
    @Test(priority = 1)
    public void loginIfNeeded() {
    	try {
    		loginUtil.performLogin();
		} catch (Exception e) {
			Assert.fail("LoginPage Test failed: " + e.getMessage());
		}
        
    }
    
    
    @Test(priority = 2)
	public void verify_DashboardKPIs() {
		logger.info("********* Staring TC002_DashboardTest **********");
		
		try {
			
			Assert.assertTrue(dash.validateCompanyLogoInSidebar(), "❌ Company Logo is NOT visible in the sidebar!");
			logger.info("✅ Company Logo is visible in the sidebar.");
			
			Assert.assertTrue(dash.isdashbodardPageDispalyed(), "Dashboard page is not displayed..");
			logger.info("Dashboard page exists");

			Assert.assertTrue(dash.isLogoutButtonDisplayed(), "LogOut button is not displyaed");
			logger.info(" SideBarButton shown ");

			Assert.assertTrue(dash.isSideBarColapseButtonDisplayed(), "Sidebar button visible");
			logger.info(" SideCollapse button shown ");

			// collapse
			dash.clickOnSideBarButton();
			logger.info(" Clicked on SideBar button to Collapse");
			dash.waitForCollapsed();
			Assert.assertTrue(dash.isSidebarCollapsed(), "Sidebar should be collapsed!");
			logger.info(" Clicked on SideBar button and Collapsed ");

			// Expand
			dash.clickOnSideBarButton();
			dash.waitForExpanded();
			Assert.assertFalse(dash.isSidebarCollapsed());
			logger.info(" Clicked on SideBar button and its again expanded");
			
			// Verify count
			Assert.assertEquals(dash.getSidebarTabCount(), 11, "Tab count mismatch!");
			logger.info(" Verified Tab count in side bar ");
		
			dash.clickAndValidateAllSideBarTabs();
			logger.info(" Clicked and validated all side bar tabs");

			// Click by name
			dash.clickTabByName("Dashboard");
			logger.info(" Clicked on DashboardTab");
			
    		dash.waitUntilFullyLoaded();
    		logger.info(" Dashboard page is fully loaded ");
    		Thread.sleep(5000);

			// Click on date container cross icon
			Assert.assertTrue(dash.isdashbodardPageDispalyed(), "Dashboard page is not displayed..");
			logger.info("Clicked using text -> Dashboard page exists");

			// Click on cross icon of date container
			dash.clickOnDateContainerCrossIcon();
			logger.info(" Clicked on cross icon of date container");

			Assert.assertTrue(dash.isdashbodardPageDispalyed(), "Dashboard page is not displayed..");
			logger.info("Clicked using text -> Dashboard page exists");
			
			//Verification of all KPI cards
			
			Assert.assertTrue(dash.isTotalInvoiceKPIDisplayed(), "TotalInvoiceKPID is not displayed..");
			Assert.assertTrue(dash.isTotalIssuedInvoiceKPIDisplayed(), "TotalIssuedInvoiceKPID is not displayed..");
			Assert.assertTrue(dash.isTotalPendingInvoiceKPIDisplayed(), "TotalPendingInvoiceKPID is not displayed..");
			Assert.assertTrue(dash.isprimaryApprovalPendingKPIDisplayed(), "primaryApprovalPendingKPID is not displayed..");
			Assert.assertTrue(dash.issecondaryApprovalPendingKPIDisplayed(), "secondaryApprovalPendingKPID is not displayed..");
			
			//Printing all KPI Information
			logger.info(" Successfully prints all KPI cards");
			dash.printKpiCards();
			logger.info(" Successfully prints all KPI cards ");
			
			
		} catch (Exception e) {
			Assert.fail("Dashboard test failed: " + e.getMessage());
		}

		logger.info("**** End of TC002_DashboardTest ****");
		
	}
    
    
    @Test(priority = 3)
    public void verifyApexCharts() {
    	logger.info("********* Starting TC002_Apex Charts Test **********");
    	try {
    		
    		dash.getChartHeaderText();
            logger.info("✅ Verified that at least 5 Apex charts are present on the Dashboard.");
            
            Assert.assertEquals(dash.getCompanyNamePurchaseOrderPreview(), "AC01", "AC01 company name mismatch!");
            logger.info(" By default Purchase Order Preview company name:"+ dash.getCompanyNamePurchaseOrderPreview());
            
            dash.getInvoiceAmountInPurchaseOrderPreview();
			logger.info("By default " + dash.getCompanyNamePurchaseOrderPreview()+" in Purchase Order Preview and Invoice Total Amount: "+ dash.getInvoiceAmountInPurchaseOrderPreview());
            
    		dash.clickOnCompanyDropdown();
			logger.info(" Clicked on company dropdown");
			
			dash.selectComapnyName("AC04");
			logger.info("Selected company name AC04 from dropdown");
			Thread.sleep(8000);
			
			dash.getInvoiceAmountInPurchaseOrderPreview();
			logger.info(" Fetched Invoice Amount for "+ dash.getCompanyNamePurchaseOrderPreview() +" in Purchase Order Preview Invoice Amount: "+ dash.getInvoiceAmountInPurchaseOrderPreview());
			
			
			dash.validateChartCustomerPerformance(" Customer Performance");
			logger.info("✅ 'Customer Performance' Apex chart is validated successfully after changing company.");
			
			Thread.sleep(5000);
			
			dash.validateChartTopLocationsByInvoiceValue("Top Locations by Invoice Value");
			logger.info("✅ 'Top Locations by Invoice Value' Apex chart is validated successfully after changing company.");
			
		} catch (Exception e) {
			Assert.fail("Apex chart Test failed: " + e.getMessage());
    	}
    	logger.info("**** End of TC002_Apex Charts Test ****");
    } 
    
    
    
 
     
	
					

}
