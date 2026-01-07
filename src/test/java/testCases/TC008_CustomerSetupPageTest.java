package testCases;

import java.awt.AWTException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.CustomerSetupPage;
import pageObjects.InvoiceInquiryPage;
import testBase.BaseClass;
import utilities.AdanceFiltersAndGlobalFiltersUtility;
import utilities.ConfirmationPopUpUtility;
import utilities.DatePickerUtil;
import utilities.LoginUtility;
import utilities.TableValidationAndPaginationValidation;

public class TC008_CustomerSetupPageTest extends BaseClass {
		CustomerSetupPage customerSetup;
	    InvoiceInquiryPage invoiceInquiry;
	    LoginUtility loginUtil;
	    AdanceFiltersAndGlobalFiltersUtility advanceFilterUtil;
	    TableValidationAndPaginationValidation tableUtil;
	    DatePickerUtil datePickerUtil;
	    ConfirmationPopUpUtility confirmPopUtil;
	    
	    List<String> expectedHeaders;
	    List<String> actualHeaders;
	    
	    Map<String, String> updateCategoryfieldValues;
	    String searchedDescription;
	    String description;
	    Map<String, String> currentValues;
	    boolean isConfigPresent;
	    
	    
	    String expectedUser = "admin@trellisoft.ai";
	    String todayDate = LocalDate.now().toString();
	    
	    List<String> firstRow;
	    int rowCount;

	
	
	 @BeforeClass
	    public void setupPageObjects() throws AWTException {
	    	
	    	 customerSetup = new CustomerSetupPage(driver);
	         invoiceInquiry = new InvoiceInquiryPage(driver);
	         loginUtil = new LoginUtility(driver);
	         advanceFilterUtil = new AdanceFiltersAndGlobalFiltersUtility(driver);
	         tableUtil = new TableValidationAndPaginationValidation(driver);
	         confirmPopUtil = new ConfirmationPopUpUtility(driver);
	         datePickerUtil = new DatePickerUtil(driver);
	         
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
	    public void verifyCustomerSetupTab() {
	        logger.info("******* Starting TC008_verifyCustomerSetupTab ***********");
	        try {
	        	
	        	Thread.sleep(2000);
	        	customerSetup.clickOnCustomerSetupTab();
	        	logger.info("Clicked on Customer Setup Tab");
	        	
	            Assert.assertEquals(customerSetup.getCustomerSetupHeaderText(), "Customer Setup List", "Customer Setup List header text not diplayed");
	            Assert.assertEquals(customerSetup.getOverviewOfWebElementText(), "Overview of Customer Setup", "Overview of Customer Setup card title no displayed");
	            logger.info("Verified Customer Setup Header and Overview text");
	            
	            logger.info("******* Ending verifyCustomerSetupTab ***********");
	        } catch (Exception e) {
	            Assert.fail("Customer Setup tab test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomerSetupTab ***********");
	    }
	 
    
	    @Test(priority = 3)
	    public void verifyCustomerSetupTabCollapseSectionToShowOrHideAdvanceFilters() {
	        logger.info("******* Starting TC008_verifyCustomerSetupTabTabCollapseSectionToShowOrHideAdvanceFilters ***********");
	        try {
	        	//by default collapse section shown
	        	logger.info("By default Collapse section in expanded state");
	        	
	        	advanceFilterUtil.expandCollapseSection();
	        	logger.info("Clicked on Collapse section to show all Advance filters");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateLocationFilterEnabled(),  "Location Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerFilterEnabled(),  "Customer Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateStautsFilterEnabled(),  "Status Advance Filter should be enabled");
	        	logger.info("By default Collapse section expanded and shows the Advance filters");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
	        	Assert.assertTrue(advanceFilterUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
	        	logger.info("Apply and Clear buttons are Disabled");
	        	
	        	//Click on collapse button to hide and validate all advance filters hidden
	        	advanceFilterUtil.hideCollapseSection();
	        	logger.info("Clicked on Collapse section to hide all Advance filters");
	        	Thread.sleep(3000);
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateLocationFilterHidden(),  "Location Advance Filter should be Hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerFilterHidden(),  "Customer Advance Filter should be Hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateStautsFilterHidden(),  "Status Advance Filter should be Hidden");
	        	logger.info("Advance filters are Hidden");
	        	
	        	//Again Click on collapse button to Show and validate all advance filters shown.
	        	advanceFilterUtil.expandCollapseSection();
	        	logger.info("Clicked on Collapse section to show all Advance filters");
	        	Thread.sleep(3000);
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateLocationFilterEnabled(),  "Location Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerFilterEnabled(),  "Customer Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateStautsFilterEnabled(),  "Status Advance Filter should be enabled");
	        	logger.info("Advance filters are Shown");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
	        	Assert.assertTrue(advanceFilterUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
	        	logger.info("Apply and Clear buttons are Disabled");
	        	
	            logger.info("Customer SetupTab tabs advance filters fields verified successfully");
	        } catch (Exception e) {
	            Assert.fail("Customer SetupTab tab advance filters fields test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomerSetupTabTabCollapseSectionToShowOrHideAdvanceFilters ***********");
	    }
	 

	 
	    @Test(priority = 4)
	    public void verifyCustomerSetupGlobalSearchByDifferentFields() {
	        logger.info("******* Starting TC008_verifyCustomerFieldGlobalSearchByDifferentFields***********");
	        try {
	        	
	        	 logger.info("===== Starting Customer setup Global Search Validation Test =====");
	        	 
	        	 advanceFilterUtil.FillAdvanceFiltersInCustomerSetup("AC04", "NA32", "Active");
	        	 logger.info("Entered values in the Advance filters fields");
	        	 
	        	 advanceFilterUtil.clickOnApplyButton();
	             logger.info("Clicked on Apply button and values entered in the advance filters fields are applied Successfully");
	             
	             advanceFilterUtil.waitForRecordsToBeLoadInTable();
	             logger.info("Waited for the records to be loaded in the table");
	             
	             // Expected headers
	             expectedHeaders = Arrays.asList("Location", "Customer", "Status", "Action");

	             // Validate headers
	              actualHeaders = tableUtil.getTableHeaders();
	             
	             Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
	             System.out.println("✅ Headers verified: " + actualHeaders);
	             logger.info("Header fields verified successfully");
	             
	             logger.info("Expected Headers: " + expectedHeaders);
	             logger.info("Actual Headers: " + actualHeaders);

	             // Validate row data on first page
	             rowCount = tableUtil.getRowCount();
	             System.out.println("Rows on first page: " + rowCount);
	             Assert.assertTrue(rowCount > 0, "No rows found in table!");
	             logger.info("✅ Table rows verified successfully");
	             
	             // ✅ Validate first row data
	             firstRow = tableUtil.getTableRowData(0);
	             System.out.println("✅ First row data: " + firstRow);
	         	 Thread.sleep(3000);
	         	
	         	 // Global Search by Location and Customer
	             // 🔹 Capture Location name from customer Setup
	             String locationName = customerSetup.captureCustomerSetupLocationName();
	             logger.info("Captured Location name: " + locationName);

	             // Search by Location Name
	             customerSetup.searchByLacationName(locationName);
	             String searchedLcoationName = customerSetup.getGlobalSearchedAttributeValue();
	             logger.info("Searched Location Name: " + searchedLcoationName);

	             Assert.assertEquals(searchedLcoationName, locationName, "❌ Location Name search mismatch!");
	             logger.info("✅ Invoice Number search verified successfully");
	             
	             // Validate row data on first page
	             rowCount = tableUtil.getRowCount();
	             System.out.println("Rows on first page: " + rowCount);
	             Assert.assertTrue(rowCount > 0, "No rows found in table!");
	             logger.info("✅ Table rows verified successfully");
	             
	             // ✅ Validate first row data
	             firstRow = tableUtil.getTableRowData(0);
	             System.out.println("✅ First row data: " + firstRow);
	         	 Thread.sleep(3000);
	         	 
	         	 customerSetup.clearCustomerSetupGlobalSeacrhField();
	         	 logger.info("===== Customer Setup Global Search field cleared Successfully =====");

	             // 🔹 Capture Customer Name from Customer Setup
	             String customerName = customerSetup.captureCustomerSetupCustomerName();
	             logger.info("Captured Customer Name: " + customerName);

	             // Search by Customer name
	             customerSetup.searchByCustomerName(customerName);
	             String searchedCustomerName = customerSetup.getGlobalSearchedAttributeValue();
	             logger.info("Searched Invoice Type: " + searchedCustomerName);
	             
	             Assert.assertEquals(searchedCustomerName, customerName, "❌ Customer Name search mismatch!");
	             logger.info("✅ Invoice Type search verified successfully");
	             
	             // Validate row data on first page
	             rowCount = tableUtil.getRowCount();
	             System.out.println("Rows on first page: " + rowCount);
	             Assert.assertTrue(rowCount > 0, "No rows found in table!");
	             logger.info("✅ Table rows verified successfully");
	             
	             // ✅ Validate first row data
	             firstRow = tableUtil.getTableRowData(0);
	             System.out.println("✅ First row data: " + firstRow);
	         	 Thread.sleep(3000);
	             
	             customerSetup.clearCustomerSetupGlobalSeacrhField();
	             logger.info("===== Customer Setup Global Search field cleared Successfully =====");
	            
	             logger.info("===== Customer setup Global Search Test Completed by Location and Customer Successfully =====");
	             
	            Thread.sleep(2000);
		        customerSetup.clickOnCustomerSetupButton();
		        logger.info("Clicked on first Customer Setup button");
		        
		        customerSetup.clickOnCustomerSetupCrossButton();
		        logger.info("Closed Customer Setup details pop up");
	             
		        Thread.sleep(5000);
		        
		        // Validate row data on first page
	             rowCount = tableUtil.getRowCount();
	             System.out.println("Rows on first page: " + rowCount);
	             Assert.assertTrue(rowCount > 0, "No rows found in table!");
	             logger.info("✅ Table rows verified successfully");
	             
	             // ✅ Validate first row data
	             firstRow = tableUtil.getTableRowData(0);
	             System.out.println("✅ First row data: " + firstRow);
	         	 Thread.sleep(3000);
		        
		        customerSetup.clickOnCustomerSetupButton();
		        logger.info("Once again Clicked on first Customer Setup button");
		        
		    
		        	
	        } catch (Exception e) {
	            Assert.fail("Customer setup Global Search test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomerFieldGlobalSearchByDifferentFields ***********");
	    }
	    
/*	  

	    @Test(priority = 5)
	    public void verifyInboundListSetup() {
	        logger.info("******* Starting TC008_verifyInboundListSetup ***********");
	        try {
	        	
	        	System.out.println("Inbound header list : "+customerSetup.getInboundListHeaderText());
	        	
	            Assert.assertEquals(customerSetup.getInboundListHeaderText(), "Inbound", "Inbound header text not diplayed");
	            Assert.assertEquals(customerSetup.getInboundListCardTitleText(), "Inbound List", "Inbound List table is not displayed");
	            Assert.assertEquals(customerSetup.getOverviewOfWebElementText(), "Overview of Inbound List", "Overview of Inbound List card title no displayed");
	            Assert.assertEquals(customerSetup.getLocationNameOnEachTab(), "Location:AC04", "Location Name: AC04 field is not displayed on Customer Setup Setting tab");
	            Assert.assertEquals(customerSetup.getCustomerNameOnEachTab(), "Customer:NA32 (NATURAL SODA)", "Customer Name: NA32: field is not displayed on Customer Setup Setting tab");
	            
	            logger.info("Location Name : "+customerSetup.getLocationNameOnEachTab());
	            logger.info("Customer Name : "+customerSetup.getCustomerNameOnEachTab());
	            
	            logger.info("Verified Inbound List header, card and Overview text");
	            
	            logger.info("******* Ending verifyInboundListSetup ***********");
	        } catch (Exception e) {
	            Assert.fail("Customer Setup tab test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyInboundListSetup ***********");
	    }
	    
	    
	    @Test(priority = 6)
	    public void verifyCustomeSetupInboundListTabCollapseSectionToShowOrHideAdvanceFilters() {
	        logger.info("******* Starting TC008_verifyCustomeSetupInboundListTabCollapseSectionToShowOrHideAdvanceFilters ***********");
	        try {
	        	//by default collapse section shown
	        	logger.info("By default Collapse section in expanded state");
	        	
	        	advanceFilterUtil.expandCollapseSection();
	        	logger.info("Clicked on Collapse section to show all Advance filters");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterEnabled(),  "Description Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterEnabled(),  "Rate By Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterEnabled(),  "Charge Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterEnabled(),  "Change UOM Advance Filter should be enabled");
	        	logger.info("By default Collapse section expanded and shows the Advance filters");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
	        	Assert.assertTrue(advanceFilterUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
	        	logger.info("Apply and Clear buttons are Disabled");
	        	
	        	//Click on collapse button to hide and validate all advance filters hidden
	        	advanceFilterUtil.hideCollapseSection();
	        	logger.info("Clicked on Collapse section to hide all Advance filters");
	        	Thread.sleep(3000);
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterHidden(),  "Description Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterHidden(),  "Rate By Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterHidden(),  "Charge Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterHidden(),  "Change UOM Advance Filter should be hidden");
	        	logger.info("Advance filters are Hidden");
	        	
	        	//Again Click on collapse button to Show and validate all advance filters shown.
	        	advanceFilterUtil.expandCollapseSection();
	        	logger.info("Clicked on Collapse section to show all Advance filters");
	        	Thread.sleep(3000);
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterEnabled(),  "Description Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterEnabled(),  "Rate By Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterEnabled(),  "Charge Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterEnabled(),  "Change UOM Advance Filter should be enabled");
	        	logger.info("Advance filters are Shown");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
	        	Assert.assertTrue(advanceFilterUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
	        	logger.info("Apply and Clear buttons are Disabled");
	        	
	            logger.info("Custome Setup Inbound List tabs advance filters fields verified successfully");
	        } catch (Exception e) {
	            Assert.fail("Custome Setup Inbound List tab advance filters fields test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomeSetupInboundListTabCollapseSectionToShowOrHideAdvanceFilters ***********");
	    }
	    
	    
	    @Test(priority = 7)
	    public void verifyCustomeSetupInboundListGlobalSearchByDifferentFields() {
	        logger.info("******* Starting TC008_verifyCustomerFieldGlobalSearchByDifferentFields***********");
	        try {
	        	
	        	 logger.info("===== Starting Customer setup Global Search Validation Test =====");
	        	 
	        	 advanceFilterUtil.FillAdvanceFiltersInCustomerSetupList("Handling Pallet", "Pallet/Case/Each", "Acc.Pallet Charges", "Pair");
	        	 logger.info("Entered values in the Advance filters fields");
	        	 
	        	 advanceFilterUtil.clickOnApplyButton();
	             logger.info("Clicked on Apply button and values entered in the advance filters fields are applied Successfully");
	             
	             Thread.sleep(3000);
	             
	             advanceFilterUtil.waitForRecordsToBeLoadInTable();
	             logger.info("Waited for the records to be loaded in the table");
	             
	             // Expected headers
	             expectedHeaders = Arrays.asList("Description", "Rate By", "Min", "Max", "Group", "Charge Name", "Change UoM", "Rate", "Edit", "Delete");

	             // Validate headers
	             actualHeaders = tableUtil.getTableHeaders();
	             
	             Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
	             System.out.println("✅ Headers verified: " + actualHeaders);
	             logger.info("Header fields verified successfully");
	             
	             logger.info("Expected Headers: " + expectedHeaders);
	             logger.info("Actual Headers: " + actualHeaders);

	         	 // Global Search by Description
	             // Capture Description name from customer Setup
	             description = customerSetup.captureDescription();
	             logger.info("Captured Description name: " + description);

	             // Search by Description Name
	             customerSetup.searchByDescription(description);
	             searchedDescription = customerSetup.getGlobalSearchedCustomerSetupDesciptionAttributeValue();
	             logger.info("Searched by Description: " + searchedDescription);

	             Assert.assertEquals(searchedDescription, description, "❌ Description Name search mismatch!");
	             logger.info("✅ Description search verified successfully");
	             
	             // Validate row data on first page
	             rowCount = tableUtil.getRowCount();
	             System.out.println("Rows on first page: " + rowCount);
	             Assert.assertTrue(rowCount > 0, "No rows found in table!");
	             logger.info("✅ Table rows verified successfully");
	             
	             // ✅ Validate first row data
	             firstRow = tableUtil.getTableRowData(0);
	             System.out.println("✅ First row data: " + firstRow);
	         	 Thread.sleep(3000);
	         	 
	         	 customerSetup.clickOnAddGroupButton();
	         	 logger.info("Clicked on Add Group button");
	         	 
	         	 customerSetup.waitForAddGroupPopUpToBeVisible();
	         	 logger.info("Waited for the Add Group Pop up to be visible");
	         	 	
	         	 customerSetup.clickOnAddGroupCrossPopUpButton();
	         	 logger.info("Clicked on Cross button in the Add Group Pop up");
	         	 
	         	 customerSetup.clickOnAddGroupButton();
	         	 logger.info("Again Clicked on Add Group button");
	         	 
	         	 customerSetup.waitForAddGroupPopUpToBeVisible();
	         	 logger.info("Waited for the Add Group Pop up to be visible");
	         	 
	         	 Assert.assertEquals(customerSetup.verifyAddGroupPopUpTitle(), "Add Group", "Add Group Pop up title not displayed");
	         	 
	         	// Expected headers
	             expectedHeaders = Arrays.asList("Group Name", "Group Rate");

	             // Validate headers
	             actualHeaders = tableUtil.getTableHeadersPopup();
	             
	             Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
	             System.out.println("✅ Headers verified: " + actualHeaders);
	             logger.info("Header fields verified successfully");
	             
	             logger.info("Expected Headers: " + expectedHeaders);
	             logger.info("Actual Headers: " + actualHeaders);
	             
	            // customerSetup.enterGroupRate("-","10");
	             
	             //validating addgroup popup fields and rate field
	             logger.info("By default Save button should be Disabled");
	             String groupName = "-";
	             String rateValue = "15.5";

	             System.out.println("🚀 Starting Group Rate workflow test for group: " + groupName);

	             // Perform the core POM logic
	             String result = customerSetup.handleGroupRate(groupName, rateValue);

	             // Log result for reporting
	             System.out.println("🔍 GroupRate Action Result: " + result);

	             // Dynamic conditional logic
	             switch (result) {
	                 case "NO_RECORD_ADDED":
	                     System.out.println("✅ New Group Rate successfully added."); break;

	                 case "RECORD_REMOVED":
	                     System.out.println("✅ Existing record removed successfully."); break;

	                 case "RECORD_UPDATED":
	                     System.out.println("✅ Existing Group Rate updated successfully."); break;

	                 case "UNCHANGED":
	                     System.out.println("⚠️ No changes detected — skipping save."); break;

	                 case "SKIPPED":
	                     System.out.println("⚠️ No matching condition — nothing performed."); break;

	                 case "ERROR":
	                     Assert.fail("❌ Group Rate handling failed due to unexpected error.");break;

	                 default:
	                     System.out.println("⚠️ Unknown state returned: " + result);
	             }

	             // Proceed only if valid operation occurred
	             if (result.equals("NO_RECORD_ADDED") || result.equals("RECORD_UPDATED") || result.equals("RECORD_REMOVED")) {
	                 System.out.println("➡ Proceeding with dependent validation steps...");
	                 // add dependent validation or assertions here
	             }
	             
	             confirmPopUtil.waitForConfirmPopupToBeLoad();
	             logger.info("Waited for the Confirm popup to be load");
	             
	             confirmPopUtil.validateSaveConfirmPopupFields();
	             logger.info("Validated Confirm popup and its elements");
	             
	             confirmPopUtil.clickOnConfirmPopupSaveButton();
	             logger.info("Clicked on Confirm popup Save button");
	             
	             confirmPopUtil.validateConfirmPopupMessage("items Updated.");
	             logger.info("Validated Group rate items updated success popup message");
	             
	             customerSetup.clearCustomerSetupDescriptionGlobalSeacrhField();
	         	 logger.info("Cleared Description field in the Global search");
	         	 
	         	advanceFilterUtil.clickOnClearButton();
	         	logger.info("Clicked on Clear button to clear all the advance filters fields");
	             
	         	 customerSetup.openAuditLogPopup();
	             logger.info("Opened Audit log pop up to validate the changes done");
	             
	             Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "updated group item"), "Latest updated audit log not found!"); 
	         	
	         	customerSetup.clickOnAuditLogPopUpCrossButton();
	         	logger.info("Closed Audit log pop up");
	         	
	             logger.info("===== Customer Setup Global Search Test Completed by Location and Customer Successfully =====");
	             
	             
	        } catch (Exception e) {
	            Assert.fail("Customer setup Global Search test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomerFieldGlobalSearchByDifferentFields ***********");
	    }
	    
	
	    
	    @Test(priority = 9)
		public void vrifyInboundListGroupRateWorkflow() {
	    	logger.info("******* Starting TC008_vrifyInboundListGroupRateWorkflow ***********");
	    	try {
	            logger.info("🔍 Checking if Inbound Billing Rate Configuration exists...");

	            // Step 1️⃣: Apply filter and locate configuration
	            advanceFilterUtil.FillAdvanceFiltersInCustomerSetupListUsingDescription("OS&D");
	            logger.info("Entered values in the Advance filters fields");

	            advanceFilterUtil.clickOnApplyButton();
	            logger.info("Clicked on Apply button");

	            advanceFilterUtil.waitForRecordsToBeLoadInCustomerSetupTable();
	            logger.info("Waited for the records to be loaded in the table");

	            // Step 2️⃣: Capture description and search
	            description = customerSetup.captureDescription();
	            logger.info("Captured Description name: " + description);

	            customerSetup.searchByDescription(description);
	            searchedDescription = customerSetup.getGlobalSearchedCustomerSetupDesciptionAttributeValue();
	            Assert.assertEquals(searchedDescription, description, "❌ Description mismatch!");
	            logger.info("✅ Description search verified successfully");

	            // Step 3️⃣: Check if configuration exists
	            boolean isConfigPresent = customerSetup.isBillingRateConfigurationPresent();

	            // Step 4️⃣: If not present, create a new one (but continue further flow)
	            if (!isConfigPresent) {
	                logger.info("⚙️ No existing Billing Rate Configuration found → Creating new one.");

	                customerSetup.clickOnAddGroupEditButton();
	                customerSetup.waitForUpdateCateforyPopUpToBeVisible();

	                Assert.assertEquals(customerSetup.verifyUpdateCateforyPopUpTitle(),
	                        "Update Inbound Category", "❌ Update Inbound Category Popup not displayed");

	                customerSetup.updateValuesInUpdateCategoryFields("Item Status (Hold)", "Acc.OS&D Sort/Seg", "Inbound PO", "1.77", "47.5", "125.175");
	                logger.info("📝 Entered new Billing Rate Configuration values.");

	                customerSetup.clickOnAddGroupPopUpSaveButton();
	                confirmPopUtil.waitForConfirmPopupToBeLoad();
	                Thread.sleep(1500);
		            confirmPopUtil.validateSaveConfirmPopupFields();
		            logger.info("Validated Confirm popup and its elements.");
		            
		            confirmPopUtil.clickOnConfirmPopupSaveButton();
		            Thread.sleep(2000);
	                confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration created successfully.");
	                logger.info("✅ New Billing Rate Configuration added successfully.");
	                
	                customerSetup.openAuditLogPopup();
		            logger.info("Opened Audit log pop up to validate the changes done");
		             
		            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "created customer configuration"), "Latest Created audit log not found!");
	           
		            customerSetup.clickOnAuditLogPopUpCrossButton();
		            logger.info("Closed Audit log pop up");
		            
	            }
	            

	            // Step 5️⃣: Continue with edit, update, and delete flow regardless
	            logger.info("🔁 Proceeding with Edit → Update → Delete workflow...");

	            // ---- Edit existing config ----
	            customerSetup.clickOnAddGroupEditButton();
	            customerSetup.waitForUpdateCateforyPopUpToBeVisible();

	            Assert.assertEquals(customerSetup.verifyUpdateCateforyPopUpTitle(),
	                    "Update Inbound Category", "❌ Update Inbound Category Popup not displayed");

	            currentValues = customerSetup.getCategoryUpdateFieldValues();
	            logger.info("📋 Current Billing Rate Configuration values: " + currentValues);

	            confirmPopUtil.clickOnConfirmPopupCancelButton();
	            logger.info("❎ Clicked Cancel on popup.");

	            // ---- Update with new values ----
	            customerSetup.clickOnAddGroupEditButton();
	            customerSetup.waitForUpdateCateforyPopUpToBeVisible();
	            Thread.sleep(2000);

	            customerSetup.updateValuesInUpdateCategoryFields("General Invoice Only", "Acc.Supervisor Hours", "Hour", "0", "5", "25.55");
	            
	            currentValues = customerSetup.getCategoryUpdateFieldValues();
	            logger.info("📝 Updating Billing Rate Configuration values." +  currentValues);

	            customerSetup.clickOnAddGroupPopUpSaveButton();
	            confirmPopUtil.waitForConfirmPopupToBeLoad();
	            Thread.sleep(2000);
	            confirmPopUtil.validateSaveConfirmPopupFields();
	            logger.info("Validated Confirm popup and its elements.");
	            
	            confirmPopUtil.clickOnConfirmPopupSaveButton();
	            Thread.sleep(2000);
	            confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration updated successfully.");
	            logger.info("💾 Billing Rate Configuration updated successfully.");
	            
	            customerSetup.openAuditLogPopup();
	            logger.info("Opened Audit log pop up to validate the changes done");
	             
	            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "updated rate description"), "Latest Updated audit log not found!");
	            
	            customerSetup.clickOnAuditLogPopUpCrossButton();
	            logger.info("Closed Audit log pop up");

	            // ---- Delete configuration ----
	            customerSetup.clickOnAddGroupDeleteButton();
	            confirmPopUtil.waitForDeletePopupToBeLoad();
	            Thread.sleep(2000);
	            confirmPopUtil.validateDeleteConfirmPopupFields();
	            logger.info("🗑️ Confirm Delete popup validated.");

	            confirmPopUtil.clickOnConfirmPopupDeleteButton();
	            Thread.sleep(2000);
	            confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration deleted successfully.");
	            logger.info("🗑️ Billing Rate Configuration deleted successfully.");
	            
	            customerSetup.openAuditLogPopup();
	            logger.info("Opened Audit log pop up to validate the changes done");
	             
	            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "deleted"), "Latest Deleted audit log not found!");
           

	            // ---- Refresh and recheck ----
	            customerSetup.refreshCustomerSetupPage();
	            advanceFilterUtil.waitForRecordsToBeLoadInCustomerSetupTable();
	            logger.info("🔄 Page refreshed to reflect changes.");

	            logger.info("✅ Completed Create → Edit → Update → Delete workflow successfully.");

	        } catch (Exception e) {
	            logger.error("❌ Exception in verifyAccessorialListGroupRateWorkflow(): " + e.getMessage(), e);
	            Assert.fail("Test failed due to exception: " + e.getMessage());
	        }
	    	logger.info("******* Ending TC008_vrifyInboundListGroupRateWorkflow ***********");
		}
	    
	   
	    
	    @Test(priority = 10)
	    public void verifyOutboundListSetup() {
	        logger.info("******* Starting TC008_verifyOutboundListSetup ***********");
	        try {
	        	
	        	Thread.sleep(2000);
	        	customerSetup.clickOnOutboundListButton();
	        	logger.info("Clicked on first Outbound Setup button");
	        	
	        	System.out.println("Outbound header list : "+customerSetup.getInboundListHeaderText());
	        	
	        	
	            Assert.assertEquals(customerSetup.getOutboundListHeaderText(), "Outbound", "Inbound header text not diplayed");
	            Assert.assertEquals(customerSetup.getOutboundListCardTitleText(), "Outbound List", "Inbound List table is not displayed");
	            Assert.assertEquals(customerSetup.getOverviewOfWebElementText(), "Overview of Outbound List", "Overview of Outbound List card title no displayed");
	            Assert.assertEquals(customerSetup.getLocationNameOnEachTab(), "Location:AC04", "Location Name: AC04 field is not displayed on Customer Setup Setting tab");
	            Assert.assertEquals(customerSetup.getCustomerNameOnEachTab(), "Customer:NA32 (NATURAL SODA)", "Customer Name: NA32: field is not displayed on Customer Setup Setting tab");
	            
	            logger.info("Location Name : "+customerSetup.getLocationNameOnEachTab());
	            logger.info("Customer Name : "+customerSetup.getCustomerNameOnEachTab());
	            
	            logger.info("Verified Outbound List header, card and Overview text");
	            
	            logger.info("******* Ending verifyOutboundListSetup ***********");
	        } catch (Exception e) {
	            Assert.fail("Customer Setup tab test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyOutboundListSetup ***********");
	    }
	    
	    
	    @Test(priority = 11)
	    public void verifyCustomeSetupOutboundListTabCollapseSectionToShowOrHideAdvanceFilters() {
	        logger.info("******* Starting TC008_verifyCustomeSetupOutboundListTabCollapseSectionToShowOrHideAdvanceFilters ***********");
	        try {
	        	//by default collapse section shown
	        	logger.info("By default Collapse section in expanded state");
	        	
	        	advanceFilterUtil.expandCollapseSection();
	        	logger.info("Clicked on Collapse section to show all Advance filters");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterEnabled(),  "Description Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterEnabled(),  "Rate By Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterEnabled(),  "Charge Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterEnabled(),  "Change UOM Advance Filter should be enabled");
	        	logger.info("By default Collapse section expanded and shows the Advance filters");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
	        	Assert.assertTrue(advanceFilterUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
	        	logger.info("Apply and Clear buttons are Disabled");
	        	
	        	//Click on collapse button to hide and validate all advance filters hidden
	        	advanceFilterUtil.hideCollapseSection();
	        	logger.info("Clicked on Collapse section to hide all Advance filters");
	        	Thread.sleep(3000);
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterHidden(),  "Description Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterHidden(),  "Rate By Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterHidden(),  "Charge Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterHidden(),  "Change UOM Advance Filter should be hidden");
	        	logger.info("Advance filters are Hidden");
	        	
	        	//Again Click on collapse button to Show and validate all advance filters shown.
	        	advanceFilterUtil.expandCollapseSection();
	        	logger.info("Clicked on Collapse section to show all Advance filters");
	        	Thread.sleep(3000);
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterEnabled(),  "Description Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterEnabled(),  "Rate By Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterEnabled(),  "Charge Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterEnabled(),  "Change UOM Advance Filter should be enabled");
	        	logger.info("Advance filters are Shown");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
	        	Assert.assertTrue(advanceFilterUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
	        	logger.info("Apply and Clear buttons are Disabled");
	        	
	            logger.info("Custome Setup Outbound List tabs advance filters fields verified successfully");
	        } catch (Exception e) {
	            Assert.fail("Custome Setup Outbound List tab advance filters fields test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomeSetupOutboundListTabCollapseSectionToShowOrHideAdvanceFilters ***********");
	    }
	    
	    
	    @Test(priority = 12)
	    public void verifyCustomerSetupOutboundListGlobalSearchByDifferentFields() {
	        logger.info("******* Starting TC008_verifyCustomerSetupOutboundListFieldGlobalSearchByDifferentFields***********");
	        try {
	        	
	        	 logger.info("===== Starting Customer setup Global Search Validation Test =====");
	        	 
	        	 advanceFilterUtil.FillAdvanceFiltersInCustomerSetupList("Handling Case", "Requires Input", "Handling Case Pick", "Bag");
	        	 logger.info("Entered values in the Advance filters fields");
	        	 
	        	 advanceFilterUtil.clickOnApplyButton();
	             logger.info("Clicked on Apply button and values entered in the advance filters fields are applied Successfully");
	             
	             Thread.sleep(3000);
	             
	             advanceFilterUtil.waitForRecordsToBeLoadInTable();
	             logger.info("Waited for the records to be loaded in the table");
	             
	             // Expected headers
	             expectedHeaders = Arrays.asList("Description", "Rate By", "Min", "Max", "Group", "Charge Name", "Change UoM", "Rate", "Edit", "Delete");

	             // Validate headers
	             actualHeaders = tableUtil.getTableHeaders();
	             
	             Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
	             System.out.println("✅ Headers verified: " + actualHeaders);
	             logger.info("Header fields verified successfully");
	             
	             logger.info("Expected Headers: " + expectedHeaders);
	             logger.info("Actual Headers: " + actualHeaders);

	         	 // Global Search by Description
	             // Capture Description name from customer Setup
	             String description = customerSetup.captureDescription();
	             logger.info("Captured Description name: " + description);

	             // Search by Description Name
	             customerSetup.searchByDescription(description);
	             String searchedDescription = customerSetup.getGlobalSearchedCustomerSetupDesciptionAttributeValue();
	             logger.info("Searched by Description: " + searchedDescription);

	             Assert.assertEquals(searchedDescription, description, "❌ Description Name search mismatch!");
	             logger.info("✅ Description search verified successfully");
	             
	             // Validate row data on first page
	             rowCount = tableUtil.getRowCount();
	             System.out.println("Rows on first page: " + rowCount);
	             Assert.assertTrue(rowCount > 0, "No rows found in table!");
	             logger.info("✅ Table rows verified successfully");
	             
	             // ✅ Validate first row data
	             firstRow = tableUtil.getTableRowData(0);
	             System.out.println("✅ First row data: " + firstRow);
	         	 Thread.sleep(3000);
	         	 
	         	 customerSetup.clickOnAddGroupButton();
	         	 logger.info("Clicked on Add Group button");
	         	 
	         	 customerSetup.waitForAddGroupPopUpToBeVisible();
	         	 logger.info("Waited for the Add Group Pop up to be visible");
	         	 	
	         	 customerSetup.clickOnAddGroupCrossPopUpButton();
	         	 logger.info("Clicked on Cross button in the Add Group Pop up");
	         	 
	         	 customerSetup.clickOnAddGroupButton();
	         	 logger.info("Again Clicked on Add Group button");
	         	 
	         	 customerSetup.waitForAddGroupPopUpToBeVisible();
	         	 logger.info("Waited for the Add Group Pop up to be visible");
	         	 
	         	 Assert.assertEquals(customerSetup.verifyAddGroupPopUpTitle(), "Add Group", "Add Group Pop up title not displayed");
	         	 
	         	// Expected headers
	             expectedHeaders = Arrays.asList("Group Name", "Group Rate");

	             // Validate headers
	             actualHeaders = tableUtil.getTableHeadersPopup();
	             
	             Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
	             System.out.println("✅ Headers verified: " + actualHeaders);
	             logger.info("Header fields verified successfully");
	             
	             logger.info("Expected Headers: " + expectedHeaders);
	             logger.info("Actual Headers: " + actualHeaders);
	             
	            // customerSetup.enterGroupRate("-","10");
	             
	             //validating addgroup popup fields and rate field
	             logger.info("By default Save button should be Disabled");
	             String groupName = "-";
	             String rateValue = "15.5";

	             System.out.println("🚀 Starting Group Rate workflow test for group: " + groupName);

	             // Perform the core POM logic
	             String result = customerSetup.handleGroupRate(groupName, rateValue);

	             // Log result for reporting
	             System.out.println("🔍 GroupRate Action Result: " + result);

	             // Dynamic conditional logic
	             switch (result) {
	                 case "NO_RECORD_ADDED":
	                     System.out.println("✅ New Group Rate successfully added."); break;

	                 case "RECORD_REMOVED":
	                     System.out.println("✅ Existing record removed successfully."); break;

	                 case "RECORD_UPDATED":
	                     System.out.println("✅ Existing Group Rate updated successfully."); break;

	                 case "UNCHANGED":
	                     System.out.println("⚠️ No changes detected — skipping save."); break;

	                 case "SKIPPED":
	                     System.out.println("⚠️ No matching condition — nothing performed."); break;

	                 case "ERROR":
	                     Assert.fail("❌ Group Rate handling failed due to unexpected error.");break;

	                 default:
	                     System.out.println("⚠️ Unknown state returned: " + result);
	             }

	             // Proceed only if valid operation occurred
	             if (result.equals("NO_RECORD_ADDED") || result.equals("RECORD_UPDATED") || result.equals("RECORD_REMOVED")) {
	                 System.out.println("➡ Proceeding with dependent validation steps...");
	                 // add dependent validation or assertions here
	             }
	             
	             confirmPopUtil.waitForConfirmPopupToBeLoad();
	             logger.info("Waited for the Confirm popup to be load");
	             
	             confirmPopUtil.validateSaveConfirmPopupFields();
	             logger.info("Validated Confirm popup and its elements");
	             
	             confirmPopUtil.clickOnConfirmPopupSaveButton();
	             logger.info("Clicked on Confirm popup Save button");
	             
	             confirmPopUtil.validateConfirmPopupMessage("items Updated.");
	             logger.info("Validated Group rate items updated success popup message");
	             
	             customerSetup.clearCustomerSetupDescriptionGlobalSeacrhField();
	         	 logger.info("Cleared Description field in the Global search");
	         	 
	         	advanceFilterUtil.clickOnClearButton();
	         	logger.info("Clicked on Clear button to clear all the advance filters fields");	
	         	
	         	customerSetup.openAuditLogPopup();
	             logger.info("Opened Audit log pop up to validate the changes done");
	             Thread.sleep(2000);
	             
	             Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "updated group item"), "Latest updated audit log not found!"); 
	         	
	         	customerSetup.clickOnAuditLogPopUpCrossButton();
	         	logger.info("Closed Audit log pop up");
	             Thread.sleep(2000);
	             
	             logger.info("===== Customer Setup Global Search Test Completed by Location and Customer Successfully =====");
	             
	             
	        } catch (Exception e) {
	            Assert.fail("Customer setup Global Search test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomerSetupOutboundListFieldGlobalSearchByDifferentFields ***********");
	    }
	      
	
	    
	    @Test(priority = 13)
	  public void verifyOutboundListWorkflow() {
	    	logger.info("******* Starting TC008_verifyOutboundListWorkflow ***********");
		  try {
	            logger.info("🔍 Checking if Outbound Billing Rate Configuration exists...");

	            // Step 1️⃣: Apply filter and locate configuration
	            advanceFilterUtil.FillAdvanceFiltersInCustomerSetupListUsingDescription("Handling Pallet");
	            logger.info("Entered values in the Advance filters fields");

	            advanceFilterUtil.clickOnApplyButton();
	            logger.info("Clicked on Apply button");

	            advanceFilterUtil.waitForRecordsToBeLoadInCustomerSetupTable();
	            logger.info("Waited for the records to be loaded in the table");

	            // Step 2️⃣: Capture description and search
	            description = customerSetup.captureDescription();
	            logger.info("Captured Description name: " + description);

	            customerSetup.searchByDescription(description);
	            searchedDescription = customerSetup.getGlobalSearchedCustomerSetupDesciptionAttributeValue();
	            Assert.assertEquals(searchedDescription, description, "❌ Description mismatch!");
	            logger.info("✅ Description search verified successfully");

	            // Step 3️⃣: Check if configuration exists
	            isConfigPresent = customerSetup.isBillingRateConfigurationPresent();

	            // Step 4️⃣: If not present, create a new one (but continue further flow)
	            if (!isConfigPresent) {
	                logger.info("⚙️ No existing Billing Rate Configuration found → Creating new one.");

	                customerSetup.clickOnAddGroupEditButton();
	                customerSetup.waitForUpdateCateforyPopUpToBeVisible();

	                Assert.assertEquals(customerSetup.verifyUpdateCateforyPopUpTitle(),
	                        "Update Outbound Category", "❌ Update Outbound Category Popup not displayed");

	                customerSetup.updateValuesInUpdateCategoryFields("Unique Carton ID", "Handling Outbound", "Case", "2.5", "4.5", "10.54");
	                logger.info("📝 Entered new Billing Rate Configuration values.");

	                customerSetup.clickOnAddGroupPopUpSaveButton();
	                confirmPopUtil.waitForConfirmPopupToBeLoad();
	                Thread.sleep(1500);
		            confirmPopUtil.validateSaveConfirmPopupFields();
		            logger.info("Validated Confirm popup and its elements.");
		            
		            confirmPopUtil.clickOnConfirmPopupSaveButton();
		            Thread.sleep(2000);
	                confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration created successfully.");
	                logger.info("✅ New Billing Rate Configuration added successfully.");
	                
	                customerSetup.openAuditLogPopup();
		            logger.info("Opened Audit log pop up to validate the changes done");
		            Thread.sleep(2000);
		             
		            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "created customer configuration"), "Latest Created audit log not found!");
	           
		            customerSetup.clickOnAuditLogPopUpCrossButton();
		            logger.info("Closed Audit log pop up");
		            Thread.sleep(2000);
	                
	            }

	            // Step 5️⃣: Continue with edit, update, and delete flow regardless
	            logger.info("🔁 Proceeding with Edit → Update → Delete workflow...");

	            // ---- Edit existing config ----
	            customerSetup.clickOnAddGroupEditButton();
	            customerSetup.waitForUpdateCateforyPopUpToBeVisible();

	            Assert.assertEquals(customerSetup.verifyUpdateCateforyPopUpTitle(),
	                    "Update Outbound Category", "❌ Update Outbound Category Popup not displayed");

	            currentValues = customerSetup.getCategoryUpdateFieldValues();
	            logger.info("📋 Current Billing Rate Configuration values: " + currentValues);

	            confirmPopUtil.clickOnConfirmPopupCancelButton();
	            logger.info("❎ Clicked Cancel on popup.");

	            // ---- Update with new values ----
	            customerSetup.clickOnAddGroupEditButton();
	            customerSetup.waitForUpdateCateforyPopUpToBeVisible();
	            Thread.sleep(2000);

	            customerSetup.updateValuesInUpdateCategoryFields("General Invoice Only", "Acc.Supervisor Hours", "Hour", "0", "5", "25.55");
	            
	            currentValues = customerSetup.getCategoryUpdateFieldValues();
	            logger.info("📝 Updating Billing Rate Configuration values." +  currentValues);

	            customerSetup.clickOnAddGroupPopUpSaveButton();
	            confirmPopUtil.waitForConfirmPopupToBeLoad();
	            Thread.sleep(2000);
	            confirmPopUtil.validateSaveConfirmPopupFields();
	            logger.info("Validated Confirm popup and its elements.");
	            
	            confirmPopUtil.clickOnConfirmPopupSaveButton();
	            Thread.sleep(2000);
	            confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration updated successfully.");
	            logger.info("💾 Billing Rate Configuration updated successfully.");
	            
	            customerSetup.openAuditLogPopup();
	            logger.info("Opened Audit log pop up to validate the changes done");
	            Thread.sleep(2000);
	             
	            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "updated rate description"), "Latest Updated audit log not found!");
	            
	            customerSetup.clickOnAuditLogPopUpCrossButton();
	            logger.info("Closed Audit log pop up");
	            Thread.sleep(2000);

	            // ---- Delete configuration ----
	            customerSetup.clickOnAddGroupDeleteButton();
	            confirmPopUtil.waitForDeletePopupToBeLoad();
	            Thread.sleep(2000);
	            confirmPopUtil.validateDeleteConfirmPopupFields();
	            logger.info("🗑️ Confirm Delete popup validated.");

	            confirmPopUtil.clickOnConfirmPopupDeleteButton();
	            Thread.sleep(2000);
	            confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration deleted successfully.");
	            logger.info("🗑️ Billing Rate Configuration deleted successfully.");
	            
	            customerSetup.openAuditLogPopup();
	            logger.info("Opened Audit log pop up to validate the changes done");
	            Thread.sleep(2000);
	             
	            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "deleted"), "Latest Deleted audit log not found!");
	            
	            customerSetup.clickOnAuditLogPopUpCrossButton();
	            logger.info("Closed Audit log pop up");
	            Thread.sleep(2000);

	            // ---- Refresh and recheck ----
	            customerSetup.refreshCustomerSetupPage();
	            advanceFilterUtil.waitForRecordsToBeLoadInCustomerSetupTable();
	            logger.info("🔄 Page refreshed to reflect changes.");

	            logger.info("✅ Completed Create → Edit → Update → Delete workflow successfully.");

	        } catch (Exception e) {
	            logger.error("❌ Exception in verifyAccessorialListGroupRateWorkflow(): " + e.getMessage(), e);
	            Assert.fail("Test failed due to exception: " + e.getMessage());
	        }
		  logger.info("******* Ending TC008_verifyOutboundListWorkflow ***********");
	  }
	    
	    
	    @Test(priority = 14)
	    public void verifyStorageListSetup() {
	        logger.info("******* Starting TC008_verifyStorageListSetup ***********");
	        try {
	        	
	        	Thread.sleep(2000);
	        	customerSetup.clickOnStorageListButton();
	        	logger.info("Clicked on first Storage Setup button");
	        	
	        	System.out.println("Storage header list : "+customerSetup.getStorageListHeaderText());
	        	
	        	
	            Assert.assertEquals(customerSetup.getStorageListHeaderText(), "Storage", "Storage header text not diplayed");
	            Assert.assertEquals(customerSetup.getStorageListCardTitleText(), "Storage List", "Storage List table is not displayed");
	            Assert.assertEquals(customerSetup.getOverviewOfWebElementText(), "Overview of Storage List", "Overview of Storage List card title no displayed");
	            Assert.assertEquals(customerSetup.getLocationNameOnEachTab(), "Location:AC04", "Location Name: AC04 field is not displayed on Customer Setup Setting tab");
	            Assert.assertEquals(customerSetup.getCustomerNameOnEachTab(), "Customer:NA32 (NATURAL SODA)", "Customer Name: NA32: field is not displayed on Customer Setup Setting tab");
	            
	            logger.info("Location Name : "+customerSetup.getLocationNameOnEachTab());
	            logger.info("Customer Name : "+customerSetup.getCustomerNameOnEachTab());
	            
	            logger.info("Verified Storage List header, card and Overview text");
	            
	            
	        } catch (Exception e) {
	            Assert.fail("Customer Setup tab test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyStorageListSetup ***********");
	    }
	    
	    
	    @Test(priority = 15)
	    public void verifyCustomeSetupStorageListTabCollapseSectionToShowOrHideAdvanceFilters() {
	        logger.info("******* Starting TC008_verifyCustomeSetupOutboundListTabCollapseSectionToShowOrHideAdvanceFilters ***********");
	        try {
	        	//by default collapse section shown
	        	logger.info("By default Collapse section in expanded state");
	        	
	        	advanceFilterUtil.expandCollapseSection();
	        	logger.info("Clicked on Collapse section to show all Advance filters");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterEnabled(),  "Description Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterEnabled(),  "Rate By Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterEnabled(),  "Charge Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterEnabled(),  "Change UOM Advance Filter should be enabled");
	        	logger.info("By default Collapse section expanded and shows the Advance filters");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
	        	Assert.assertTrue(advanceFilterUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
	        	logger.info("Apply and Clear buttons are Disabled");
	        	
	        	//Click on collapse button to hide and validate all advance filters hidden
	        	advanceFilterUtil.hideCollapseSection();
	        	logger.info("Clicked on Collapse section to hide all Advance filters");
	        	Thread.sleep(3000);
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterHidden(),  "Description Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterHidden(),  "Rate By Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterHidden(),  "Charge Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterHidden(),  "Change UOM Advance Filter should be hidden");
	        	logger.info("Advance filters are Hidden");
	        	
	        	//Again Click on collapse button to Show and validate all advance filters shown.
	        	advanceFilterUtil.expandCollapseSection();
	        	logger.info("Clicked on Collapse section to show all Advance filters");
	        	Thread.sleep(3000);
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterEnabled(),  "Description Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterEnabled(),  "Rate By Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterEnabled(),  "Charge Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterEnabled(),  "Change UOM Advance Filter should be enabled");
	        	logger.info("Advance filters are Shown");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
	        	Assert.assertTrue(advanceFilterUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
	        	logger.info("Apply and Clear buttons are Disabled");
	        	
	            logger.info("Custome Setup Outbound List tabs advance filters fields verified successfully");
	        } catch (Exception e) {
	            Assert.fail("Custome Setup Outbound List tab advance filters fields test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomeSetupOutboundListTabCollapseSectionToShowOrHideAdvanceFilters ***********");
	    }
	    
	    
	    @Test(priority = 16)
	    public void verifyCustomeSetupStorageListGlobalSearchByDifferentFields() {
	        logger.info("******* Starting TC008_verifyCustomerSetupOutboundListFieldGlobalSearchByDifferentFields***********");
	        try {
	        	
	        	 logger.info("===== Starting Customer setup Global Search Validation Test =====");
	        	 
	        	 advanceFilterUtil.FillAdvanceFiltersInCustomerSetupList("Storage Pallet", "Unique Pallet ID", "Storage Recurring", "Pallet");
	        	 logger.info("Entered values in the Advance filters fields");
	        	 
	        	 advanceFilterUtil.clickOnApplyButton();
	             logger.info("Clicked on Apply button and values entered in the advance filters fields are applied Successfully");
	             
	             Thread.sleep(3000);
	             
	             advanceFilterUtil.waitForRecordsToBeLoadInTable();
	             logger.info("Waited for the records to be loaded in the table");
	             
	             // Expected headers
	             expectedHeaders = Arrays.asList("Description", "Rate By", "Min", "Max", "Group", "Charge Name", "Change UoM", "Rate", "Edit", "Delete");

	             // Validate headers
	             actualHeaders = tableUtil.getTableHeaders();
	             
	             Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
	             System.out.println("✅ Headers verified: " + actualHeaders);
	             logger.info("Header fields verified successfully");
	             
	             logger.info("Expected Headers: " + expectedHeaders);
	             logger.info("Actual Headers: " + actualHeaders);

	         	 // Global Search by Description
	             // Capture Description name from customer Setup
	             String description = customerSetup.captureDescription();
	             logger.info("Captured Description name: " + description);

	             // Search by Description Name
	             customerSetup.searchByDescription(description);
	             String searchedDescription = customerSetup.getGlobalSearchedCustomerSetupDesciptionAttributeValue();
	             logger.info("Searched by Description: " + searchedDescription);

	             Assert.assertEquals(searchedDescription, description, "❌ Description Name search mismatch!");
	             logger.info("✅ Description search verified successfully");
	             
	             // Validate row data on first page
	             rowCount = tableUtil.getRowCount();
	             System.out.println("Rows on first page: " + rowCount);
	             Assert.assertTrue(rowCount > 0, "No rows found in table!");
	             logger.info("✅ Table rows verified successfully");
	             
	             // ✅ Validate first row data
	             firstRow = tableUtil.getTableRowData(0);
	             System.out.println("✅ First row data: " + firstRow);
	         	 Thread.sleep(3000);
	         	 
	         	 customerSetup.clickOnAddGroupButton();
	         	 logger.info("Clicked on Add Group button");
	         	 
	         	 customerSetup.waitForAddGroupPopUpToBeVisible();
	         	 logger.info("Waited for the Add Group Pop up to be visible");
	         	 	
	         	 customerSetup.clickOnAddGroupCrossPopUpButton();
	         	 logger.info("Clicked on Cross button in the Add Group Pop up");
	         	 
	         	 customerSetup.clickOnAddGroupButton();
	         	 logger.info("Again Clicked on Add Group button");
	         	 
	         	 customerSetup.waitForAddGroupPopUpToBeVisible();
	         	 logger.info("Waited for the Add Group Pop up to be visible");
	         	 
	         	 Assert.assertEquals(customerSetup.verifyAddGroupPopUpTitle(), "Add Group", "Add Group Pop up title not displayed");
	         	 
	         	// Expected headers
	             expectedHeaders = Arrays.asList("Group Name", "Group Rate");

	             // Validate headers
	             actualHeaders = tableUtil.getTableHeadersPopup();
	             
	             Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
	             System.out.println("✅ Headers verified: " + actualHeaders);
	             logger.info("Header fields verified successfully");
	             
	             logger.info("Expected Headers: " + expectedHeaders);
	             logger.info("Actual Headers: " + actualHeaders);
	             
	            // customerSetup.enterGroupRate("-","10");
	             
	             //validating addgroup popup fields and rate field
	             logger.info("By default Save button should be Disabled");
	             String groupName = "-";
	             String rateValue = "15.5";

	             System.out.println("🚀 Starting Group Rate workflow test for group: " + groupName);

	             // Perform the core POM logic
	             String result = customerSetup.handleGroupRate(groupName, rateValue);

	             // Log result for reporting
	             System.out.println("🔍 GroupRate Action Result: " + result);

	             // Dynamic conditional logic
	             switch (result) {
	                 case "NO_RECORD_ADDED":
	                     System.out.println("✅ New Group Rate successfully added."); break;

	                 case "RECORD_REMOVED":
	                     System.out.println("✅ Existing record removed successfully."); break;

	                 case "RECORD_UPDATED":
	                     System.out.println("✅ Existing Group Rate updated successfully."); break;

	                 case "UNCHANGED":
	                     System.out.println("⚠️ No changes detected — skipping save."); break;

	                 case "SKIPPED":
	                     System.out.println("⚠️ No matching condition — nothing performed."); break;

	                 case "ERROR":
	                     Assert.fail("❌ Group Rate handling failed due to unexpected error.");break;

	                 default:
	                     System.out.println("⚠️ Unknown state returned: " + result);
	             }

	             // Proceed only if valid operation occurred
	             if (result.equals("NO_RECORD_ADDED") || result.equals("RECORD_UPDATED") || result.equals("RECORD_REMOVED")) {
	                 System.out.println("➡ Proceeding with dependent validation steps...");
	                 // add dependent validation or assertions here
	             }
	             
	             confirmPopUtil.waitForConfirmPopupToBeLoad();
	             logger.info("Waited for the Confirm popup to be load");
	             
	             confirmPopUtil.validateSaveConfirmPopupFields();
	             logger.info("Validated Confirm popup and its elements");
	             
	             confirmPopUtil.clickOnConfirmPopupSaveButton();
	             logger.info("Clicked on Confirm popup Save button");
	             
	             confirmPopUtil.validateConfirmPopupMessage("items Updated.");
	             logger.info("Validated Group rate items updated success popup message");
	             
	             
	             customerSetup.clearCustomerSetupDescriptionGlobalSeacrhField();
	         	 logger.info("Cleared Description field in the Global search");
	         	 
	         	advanceFilterUtil.clickOnClearButton();
	         	logger.info("Clicked on Clear button to clear all the advance filters fields");
	             
	         	
	         	customerSetup.openAuditLogPopup();
	             logger.info("Opened Audit log pop up to validate the changes done");
	             Thread.sleep(2000);
	             
	             Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "updated group item"), "Latest updated audit log not found!"); 
	         	
	         	customerSetup.clickOnAuditLogPopUpCrossButton();
	         	logger.info("Closed Audit log pop up");
	             Thread.sleep(2000);
	             
	             logger.info("===== Customer Setup Global Search Test Completed by Location and Customer Successfully =====");
	             
	             
	        } catch (Exception e) {
	            Assert.fail("Customer setup Global Search test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomerSetupOutboundListFieldGlobalSearchByDifferentFields ***********");
	    }
	    

	    
	    @Test(priority = 17)
		public void verifyStorageListGroupRateWorkflow() {
			logger.info("******* Starting TC008_verifyStorageListGroupRateWorkflow ***********");
		    try {
	            logger.info("🔍 Checking if Storage Billing Rate Configuration exists...");

	            // Step 1️⃣: Apply filter and locate configuration
	            advanceFilterUtil.FillAdvanceFiltersInCustomerSetupListUsingDescription("Surcharge");
	            logger.info("Entered values in the Advance filters fields");

	            advanceFilterUtil.clickOnApplyButton();
	            logger.info("Clicked on Apply button");

	            advanceFilterUtil.waitForRecordsToBeLoadInCustomerSetupTable();
	            logger.info("Waited for the records to be loaded in the table");

	            // Step 2️⃣: Capture description and search
	            description = customerSetup.captureDescription();
	            logger.info("Captured Description name: " + description);

	            customerSetup.searchByDescription(description);
	            searchedDescription = customerSetup.getGlobalSearchedCustomerSetupDesciptionAttributeValue();
	            Assert.assertEquals(searchedDescription, description, "❌ Description mismatch!");
	            logger.info("✅ Description search verified successfully");

	            // Step 3️⃣: Check if configuration exists
	            boolean isConfigPresent = customerSetup.isBillingRateConfigurationPresent();

	            // Step 4️⃣: If not present, create a new one (but continue further flow)
	            if (!isConfigPresent) {
	                logger.info("⚙️ No existing Billing Rate Configuration found → Creating new one.");

	                customerSetup.clickOnAddGroupEditButton();
	                customerSetup.waitForUpdateCateforyPopUpToBeVisible();

	                Assert.assertEquals(customerSetup.verifyUpdateCateforyPopUpTitle(),
	                        "Update Storage Category", "❌ Update Storage Category Popup not displayed");

	                customerSetup.updateValuesInUpdateCategoryFields("Calculate", "Storage Utility Surcharge and Real Estate Tax Increase", "Occurence", "0.8", "4.5", "0.134");
	                logger.info("📝 Entered new Billing Rate Configuration values.");

	                customerSetup.clickOnAddGroupPopUpSaveButton();
	                confirmPopUtil.waitForConfirmPopupToBeLoad();
	                Thread.sleep(1500);
		            confirmPopUtil.validateSaveConfirmPopupFields();
		            logger.info("Validated Confirm popup and its elements.");
		            
		            confirmPopUtil.clickOnConfirmPopupSaveButton();
		            Thread.sleep(2000);
	                confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration created successfully.");
	                logger.info("✅ New Billing Rate Configuration added successfully.");
	                
	                customerSetup.openAuditLogPopup();
		            logger.info("Opened Audit log pop up to validate the changes done");
		            Thread.sleep(2000);
		             
		            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "created customer configuration"), "Latest Created audit log not found!");
	           
		            customerSetup.clickOnAuditLogPopUpCrossButton();
		            logger.info("Closed Audit log pop up");
		            Thread.sleep(2000);
	            }

	            // Step 5️⃣: Continue with edit, update, and delete flow regardless
	            logger.info("🔁 Proceeding with Edit → Update → Delete workflow...");

	            // ---- Edit existing config ----
	            customerSetup.clickOnAddGroupEditButton();
	            customerSetup.waitForUpdateCateforyPopUpToBeVisible();

	            Assert.assertEquals(customerSetup.verifyUpdateCateforyPopUpTitle(),
	                    "Update Storage Category", "❌ Update Storage Category Popup not displayed");

	            currentValues = customerSetup.getCategoryUpdateFieldValues();
	            logger.info("📋 Current Billing Rate Configuration values: " + currentValues);

	            confirmPopUtil.clickOnConfirmPopupCancelButton();
	            logger.info("❎ Clicked Cancel on popup.");

	            // ---- Update with new values ----
	            customerSetup.clickOnAddGroupEditButton();
	            customerSetup.waitForUpdateCateforyPopUpToBeVisible();
	            Thread.sleep(2000);

	            customerSetup.updateValuesInUpdateCategoryFields("Flat", "Storage Recurring Flat", "Bin/Location", "0", "5", "115.55");
	            
	            currentValues = customerSetup.getCategoryUpdateFieldValues();
	            logger.info("📝 Updating Billing Rate Configuration values." +  currentValues);

	            customerSetup.clickOnAddGroupPopUpSaveButton();
	            confirmPopUtil.waitForConfirmPopupToBeLoad();
	            Thread.sleep(2000);
	            confirmPopUtil.validateSaveConfirmPopupFields();
	            logger.info("Validated Confirm popup and its elements.");
	            
	            confirmPopUtil.clickOnConfirmPopupSaveButton();
	            Thread.sleep(2000);
	            confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration updated successfully.");
	            logger.info("💾 Billing Rate Configuration updated successfully.");
	            
	            customerSetup.openAuditLogPopup();
	            logger.info("Opened Audit log pop up to validate the changes done");
	            Thread.sleep(2000);
	             
	            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "updated rate description"), "Latest Updated audit log not found!");
	            
	            customerSetup.clickOnAuditLogPopUpCrossButton();
	            logger.info("Closed Audit log pop up");
	            Thread.sleep(2000);
	            

	            // ---- Delete configuration ----
	            customerSetup.clickOnAddGroupDeleteButton();
	            confirmPopUtil.waitForDeletePopupToBeLoad();
	            Thread.sleep(2000);
	            confirmPopUtil.validateDeleteConfirmPopupFields();
	            logger.info("🗑️ Confirm Delete popup validated.");

	            confirmPopUtil.clickOnConfirmPopupDeleteButton();
	            Thread.sleep(2000);
	            confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration deleted successfully.");
	            logger.info("🗑️ Billing Rate Configuration deleted successfully.");
	            
	            customerSetup.openAuditLogPopup();
	            logger.info("Opened Audit log pop up to validate the changes done");
	            Thread.sleep(2000);
	             
	            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "deleted"), "Latest Deleted audit log not found!");
	            
	            customerSetup.clickOnAuditLogPopUpCrossButton();
	            logger.info("Closed Audit log pop up");
	            Thread.sleep(2000);

	            // ---- Refresh and recheck ----
	            customerSetup.refreshCustomerSetupPage();
	            advanceFilterUtil.waitForRecordsToBeLoadInCustomerSetupTable();
	            logger.info("🔄 Page refreshed to reflect changes.");

	            logger.info("✅ Completed Create → Edit → Update → Delete workflow successfully.");

	        } catch (Exception e) {
	            logger.error("❌ Exception in verifyAccessorialListGroupRateWorkflow(): " + e.getMessage(), e);
	            Assert.fail("Test failed due to exception: " + e.getMessage());
	        }
		    logger.info("******* Ending TC008_verifyStorageListGroupRateWorkflow ***********");

		}
	    
	   
	    
	    @Test(priority = 18)
	    public void verifyAccessorialListSetup() {
	        logger.info("******* Starting TC008_verifyAccessorialListSetup ***********");
	        try {
	        	
	        	Thread.sleep(2000);
	        	customerSetup.clickOnAccessotialListButton();
	        	logger.info("Clicked on first Accessorial Setup button");
	        	
	        	System.out.println("Accessorial header list : "+customerSetup.getAccessorialListHeaderText());
	        	
	        	
	            Assert.assertEquals(customerSetup.getAccessorialListHeaderText(), "Accessorial", "Accessorial header text not diplayed");
	            Assert.assertEquals(customerSetup.getAccessorialListCardTitleText(), "Accessorial List", "Accessorial List table is not displayed");
	            Assert.assertEquals(customerSetup.getOverviewOfWebElementText(), "Overview of Accessorial List", "Overview of Accessorial List card title no displayed");
	            Assert.assertEquals(customerSetup.getLocationNameOnEachTab(), "Location:AC04", "Location Name: AC04 field is not displayed on Customer Setup Setting tab");
	            Assert.assertEquals(customerSetup.getCustomerNameOnEachTab(), "Customer:NA32 (NATURAL SODA)", "Customer Name: NA32: field is not displayed on Customer Setup Setting tab");
	            
	            logger.info("Location Name : "+customerSetup.getLocationNameOnEachTab());
	            logger.info("Customer Name : "+customerSetup.getCustomerNameOnEachTab());
	            
	            logger.info("Verified Accessorial List header, card and Overview text");
	            
	            logger.info("******* Ending verifyAccessorialListSetup ***********");
	        } catch (Exception e) {
	            Assert.fail("Customer Setup tab test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyAccessorialListSetup ***********");
	    }
	    
	    
	    
	    
	    @Test(priority = 19)
	    public void verifyCustomeSetupAccessorialListTabCollapseSectionToShowOrHideAdvanceFilters() {
	        logger.info("******* Starting TC008_verifyCustomeSetupAccessorialListTabCollapseSectionToShowOrHideAdvanceFilters ***********");
	        try {
	        	//by default collapse section shown
	        	logger.info("By default Collapse section in expanded state");
	        	
	        	advanceFilterUtil.expandCollapseSection();
	        	logger.info("Clicked on Collapse section to show all Advance filters");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterEnabled(),  "Description Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterEnabled(),  "Rate By Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterEnabled(),  "Charge Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterEnabled(),  "Change UOM Advance Filter should be enabled");
	        	logger.info("By default Collapse section expanded and shows the Advance filters");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
	        	Assert.assertTrue(advanceFilterUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
	        	logger.info("Apply and Clear buttons are Disabled");
	        	
	        	//Click on collapse button to hide and validate all advance filters hidden
	        	advanceFilterUtil.hideCollapseSection();
	        	logger.info("Clicked on Collapse section to hide all Advance filters");
	        	Thread.sleep(3000);
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterHidden(),  "Description Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterHidden(),  "Rate By Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterHidden(),  "Charge Advance Filter should be hidden");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterHidden(),  "Change UOM Advance Filter should be hidden");
	        	logger.info("Advance filters are Hidden");
	        	
	        	//Again Click on collapse button to Show and validate all advance filters shown.
	        	advanceFilterUtil.expandCollapseSection();
	        	logger.info("Clicked on Collapse section to show all Advance filters");
	        	Thread.sleep(3000);
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupDescriptionFilterEnabled(),  "Description Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupRateByFilterEnabled(),  "Rate By Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChargeNameFilterEnabled(),  "Charge Advance Filter should be enabled");
	        	Assert.assertTrue(advanceFilterUtil.validateCustomerSetupChangeUOMFilterEnabled(),  "Change UOM Advance Filter should be enabled");
	        	logger.info("Advance filters are Shown");
	        	
	        	Assert.assertTrue(advanceFilterUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
	        	Assert.assertTrue(advanceFilterUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
	        	logger.info("Apply and Clear buttons are Disabled");
	        	
	            logger.info("Custome Setup Accessorial List tabs advance filters fields verified successfully");
	        } catch (Exception e) {
	            Assert.fail("Custome Setup Accessorial List tab advance filters fields test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomeSetupAccessorialListTabCollapseSectionToShowOrHideAdvanceFilters ***********");
	    }
	    
	    
	    @Test(priority = 20)
	    public void verifyCustomeSetupAccessorialListGlobalSearchByDifferentFields() {
	        logger.info("******* Starting TC008_verifyCustomeSetupAccessorialListGlobalSearchByDifferentFields***********");
	        try {
	        	
	        	 logger.info("===== Starting Customer setup Global Search Validation Test =====");
	        	 
	        	 advanceFilterUtil.FillAdvanceFiltersInCustomerSetupList("EDI & IT Service", "General Invoice Only", "Acc.Computer/Programming", "Hour");
	        	 logger.info("Entered values in the Advance filters fields");
	        	 
	        	 advanceFilterUtil.clickOnApplyButton();
	             logger.info("Clicked on Apply button and values entered in the advance filters fields are applied Successfully");
	             
	             advanceFilterUtil.waitForRecordsToBeLoadInCustomerSetupTable();
	             logger.info("Waited for the records to be loaded in the table");
	             
	             // Expected headers
	             expectedHeaders = Arrays.asList("Description", "Rate By", "Min", "Max", "Group", "Charge Name", "Change UoM", "Rate", "Edit", "Delete");

	             // Validate headers
	             actualHeaders = tableUtil.getTableHeaders();
	             
	             Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
	             System.out.println("✅ Headers verified: " + actualHeaders);
	             logger.info("Header fields verified successfully");
	             
	             logger.info("Expected Headers: " + expectedHeaders);
	             logger.info("Actual Headers: " + actualHeaders);

	         	 // Global Search by Description
	             // Capture Description name from customer Setup
	             description = customerSetup.captureDescription();
	             logger.info("Captured Description name: " + description);

	             // Search by Description Name
	             customerSetup.searchByDescription(description);
	             searchedDescription = customerSetup.getGlobalSearchedCustomerSetupDesciptionAttributeValue();
	             logger.info("Searched by Description: " + searchedDescription);

	             Assert.assertEquals(searchedDescription, description, "❌ Description Name search mismatch!");
	             logger.info("✅ Description search verified successfully");
	             
	             // Validate row data on first page
	             rowCount = tableUtil.getRowCount();
	             System.out.println("Rows on first page: " + rowCount);
	             Assert.assertTrue(rowCount > 0, "No rows found in table!");
	             logger.info("✅ Table rows verified successfully");
	             
	             // ✅ Validate first row data
	             firstRow = tableUtil.getTableRowData(0);
	             System.out.println("✅ First row data: " + firstRow);
	         	 Thread.sleep(3000);
	         	 
	         	 customerSetup.validateAndClickAddGroupButton();
	         	 logger.info("Validate and click on Add Group Button if its enabled otherwise log message");
	             
	         	 customerSetup.clearCustomerSetupDescriptionGlobalSeacrhField();
	         	 logger.info("Cleared Description field in the Global search");
	         	 
	         	advanceFilterUtil.clickOnClearButton();
	         	logger.info("Clicked on Clear button to clear all the advance filters fields");
	         	 
	             logger.info("===== Customer Setup Global Search Test Completed by Description Successfully =====");
	             
	             
	        } catch (Exception e) {
	            Assert.fail("Customer setup Global Search test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomerSetupAccessorialListFieldGlobalSearchByDifferentFields ***********");
	    }
	    
	    
	    @Test(priority = 21)
	    public void verifyAccessorialListGroupRateWorkflow() throws Exception {
	    	logger.info("******* Starting TC008_verifyAccessorialListGroupRateWorkflow ***********");
	        try {
	            logger.info("🔍 Checking if Accessorial Billing Rate Configuration exists...");

	            // Step 1️⃣: Apply filter and locate configuration
	            advanceFilterUtil.FillAdvanceFiltersInCustomerSetupListUsingDescription("Recoup Charges");
	            logger.info("Entered values in the Advance filters fields");

	            advanceFilterUtil.clickOnApplyButton();
	            logger.info("Clicked on Apply button");
	            
	            Thread.sleep(5000);
	            advanceFilterUtil.waitForRecordsToBeLoadInCustomerSetupTable();
	            logger.info("Waited for the records to be loaded in the table");

	            // Step 2️⃣: Capture description and search
	            description = customerSetup.captureDescription();
	            logger.info("Captured Description name: " + description);

	            customerSetup.searchByDescription(description);
	            searchedDescription = customerSetup.getGlobalSearchedCustomerSetupDesciptionAttributeValue();
	            Assert.assertEquals(searchedDescription, description, "❌ Description mismatch!");
	            logger.info("✅ Description search verified successfully");

	            // Step 3️⃣: Check if configuration exists
	            isConfigPresent = customerSetup.isBillingRateConfigurationPresent();

	            // Step 4️⃣: If not present, create a new one (but continue further flow)
	            if (!isConfigPresent) {
	                logger.info("⚙️ No existing Billing Rate Configuration found → Creating new one.");

	                customerSetup.clickOnAddGroupEditButton();
	                customerSetup.waitForUpdateCateforyPopUpToBeVisible();

	                Assert.assertEquals(customerSetup.verifyUpdateCateforyPopUpTitle(),
	                        "Update Accessorial Category", "❌ Update Accessorial Category Popup not displayed");

	                customerSetup.updateValuesInUpdateCategoryFields("General Invoice Only", "Acc.COD", "Hour", "0.8", "4.5", "264");
	                logger.info("📝 Entered new Billing Rate Configuration values.");

	                customerSetup.clickOnAddGroupPopUpSaveButton();
	                confirmPopUtil.waitForConfirmPopupToBeLoad();
	                Thread.sleep(1500);
		            confirmPopUtil.validateSaveConfirmPopupFields();
		            logger.info("Validated Confirm popup and its elements.");
		            
		            confirmPopUtil.clickOnConfirmPopupSaveButton();
		            Thread.sleep(2000);
	                confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration created successfully.");
	                logger.info("✅ New Billing Rate Configuration added successfully.");
	                
	                customerSetup.openAuditLogPopup();
		            logger.info("Opened Audit log pop up to validate the changes done");
		            Thread.sleep(2000);
		             
		            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "created customer configuration"), "Latest Created audit log not found!");
	           
		            customerSetup.clickOnAuditLogPopUpCrossButton();
		            logger.info("Closed Audit log pop up");
		            Thread.sleep(2000);
	            }

	            // Step 5️⃣: Continue with edit, update, and delete flow regardless
	            logger.info("🔁 Proceeding with Edit → Update → Delete workflow...");

	            // ---- Edit existing config ----
	            customerSetup.clickOnAddGroupEditButton();
	            customerSetup.waitForUpdateCateforyPopUpToBeVisible();

	            Assert.assertEquals(customerSetup.verifyUpdateCateforyPopUpTitle(),
	                    "Update Accessorial Category", "❌ Update Accessorial Category Popup not displayed");

	            currentValues = customerSetup.getCategoryUpdateFieldValues();
	            logger.info("📋 Current Billing Rate Configuration values: " + currentValues);

	            confirmPopUtil.clickOnConfirmPopupCancelButton();
	            logger.info("❎ Clicked Cancel on popup.");

	            // ---- Update with new values ----
	            customerSetup.clickOnAddGroupEditButton();
	            customerSetup.waitForUpdateCateforyPopUpToBeVisible();
	            Thread.sleep(2000);

	            customerSetup.updateValuesInUpdateCategoryFields("General Invoice Only", "Acc.Supervisor Hours", "Hour", "0", "5", "25.55");
	            
	            currentValues = customerSetup.getCategoryUpdateFieldValues();
	            logger.info("📝 Updating Billing Rate Configuration values." +  currentValues);

	            customerSetup.clickOnAddGroupPopUpSaveButton();
	            confirmPopUtil.waitForConfirmPopupToBeLoad();
	            Thread.sleep(2000);
	            confirmPopUtil.validateSaveConfirmPopupFields();
	            logger.info("Validated Confirm popup and its elements.");
	            
	            confirmPopUtil.clickOnConfirmPopupSaveButton();
	            Thread.sleep(2000);
	            confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration updated successfully.");
	            logger.info("💾 Billing Rate Configuration updated successfully.");
	            
	            customerSetup.openAuditLogPopup();
	            logger.info("Opened Audit log pop up to validate the changes done");
	            Thread.sleep(2000);
	             
	            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "updated rate description"), "Latest Updated audit log not found!");
	            
	            customerSetup.clickOnAuditLogPopUpCrossButton();
	            logger.info("Closed Audit log pop up");
	            Thread.sleep(2000);
	            

	            // ---- Delete configuration ----
	            customerSetup.clickOnAddGroupDeleteButton();
	            confirmPopUtil.waitForDeletePopupToBeLoad();
	            Thread.sleep(2000);
	            confirmPopUtil.validateDeleteConfirmPopupFields();
	            logger.info("🗑️ Confirm Delete popup validated.");

	            confirmPopUtil.clickOnConfirmPopupDeleteButton();
	            Thread.sleep(2000);
	            confirmPopUtil.validateConfirmPopupMessage("Billing Rate Configuration deleted successfully.");
	            logger.info("🗑️ Billing Rate Configuration deleted successfully.");
	            
	            customerSetup.openAuditLogPopup();
	            logger.info("Opened Audit log pop up to validate the changes done");
	            Thread.sleep(2000);
	             
	            Assert.assertTrue( tableUtil.validateLatestAuditLog("admin@trellissoft.ai", "deleted"), "Latest Deleted audit log not found!");
	            
	            customerSetup.clickOnAuditLogPopUpCrossButton();
	            logger.info("Closed Audit log pop up");
	            Thread.sleep(2000);

	            // ---- Refresh and recheck ----
	            customerSetup.refreshCustomerSetupPage();
	            advanceFilterUtil.waitForRecordsToBeLoadInCustomerSetupTable();
	            logger.info("🔄 Page refreshed to reflect changes.");

	            logger.info("✅ Completed Create → Edit → Update → Delete workflow successfully.");

	        } catch (Exception e) {
	            logger.error("❌ Exception in verifyAccessorialListGroupRateWorkflow(): " + e.getMessage(), e);
	            Assert.fail("Test failed due to exception: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyAccessorialListGroupRateWorkflow ***********");
	    }

	    
	    @Test(priority = 22)
	    public void verifyIncreaseRateSetup() {
	        logger.info("******* Starting TC008_verifyIncreaseRateListSetup ***********");
	        try {
	        	
	        	Thread.sleep(2000);
	        	customerSetup.clickOnIncreaseRateButton();
	        	logger.info("Clicked on Increase Rate Setup button");
	        	
	        	System.out.println("Increase Rate header : "+customerSetup.getIncreaseRateHeaderText());
	        	
	            Assert.assertEquals(customerSetup.getIncreaseRateHeaderText(), "Increase Rate", "Increase Rate header text not diplayed");
	            Assert.assertEquals(customerSetup.getIncreaseRateCardTitleText(), "Increase Rate", "Increase Rate table is not displayed");
	            Assert.assertEquals(customerSetup.getOverviewOfWebElementText(), "Overview of Increase Rate", "Overview of Increase Rate card title no displayed");
	            
	            Assert.assertEquals(customerSetup.getLocationNameOnEachTab(), "Location:AC04", "Location Name: AC04 field is not displayed on Customer Setup Setting tab");
	            Assert.assertEquals(customerSetup.getCustomerNameOnEachTab(), "Customer:NA32 (NATURAL SODA)", "Customer Name: NA32: field is not displayed on Customer Setup Setting tab");
	            
	            logger.info("Location Name : "+customerSetup.getLocationNameOnEachTab());
	            logger.info("Customer Name : "+customerSetup.getCustomerNameOnEachTab());
	            
	            logger.info("Verified Increase Rate header, card and Overview text");
	            
	        } catch (Exception e) {
	            Assert.fail("Increase Rate Setup tab test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyIncreaseRateListSetup ***********");
	    }
	    
    
	    @Test(priority = 23)
	    public void validatePaginationControlsIncreaseRate() throws InterruptedException {
	    	logger.info("******* Starting TC008_validatePaginationControls***********");
	        try {
	        	
	        	
	        // Validate total records
	        int totalRecords = invoiceInquiry.getTotalRecords();
	        System.out.println("Total Records: " + totalRecords);
	        Assert.assertTrue(totalRecords > 0, "Total records should be greater than 0!");
	        
	        // ✅ Validate pagination buttons default state
	        logger.info("Checking pagination button states on first load...");
	        Assert.assertFalse(invoiceInquiry.isFirstPageButtonEnabled(), "❌ First Page button should be disabled initially");
	        Assert.assertFalse(invoiceInquiry.isPrevPageButtonEnabled(), "❌ Previous Page button should be disabled initially");
	        Assert.assertTrue(invoiceInquiry.isNextPageButtonEnabled(), "❌ Next Page button should be enabled initially");
	        Assert.assertTrue(invoiceInquiry.isLastPageButtonEnabled(), "❌ Last Page button should be enabled initially");
	        logger.info("✅ Pagination button states verified successfully on first page");

	        // ✅ Navigate to next page
	        if (invoiceInquiry.isNextPageButtonEnabled()) {
	            logger.info("Clicking Next Page button...");
	            invoiceInquiry.goToNextPage();
	            Thread.sleep(2000);
	            logger.info("✅ Navigated to next page");
	        }
	        
	        Thread.sleep(1000);
	        Assert.assertTrue(invoiceInquiry.isFirstPageButtonEnabled(), "'<<' should be enabled on middle page");
	        Assert.assertTrue(invoiceInquiry.isPrevPageButtonEnabled(), "'<' should be enabled on middle page");
	        Assert.assertTrue(invoiceInquiry.isNextPageButtonEnabled(), "'>' should be enabled on first page");
	        Assert.assertTrue(invoiceInquiry.isLastPageButtonEnabled(), "'>>' should be enabled on first page");
	        System.out.println("✅ Next page buttons validated");

	        // ✅ Navigate to last page
	        if (invoiceInquiry.isLastPageButtonEnabled()) {
	            logger.info("Clicking Last Page button...");
	            invoiceInquiry.goToLastPage();
	            Thread.sleep(2000);
	            logger.info("✅ Navigated to last page");
	        }

	        // ✅ Validate pagination button states on last page
	        logger.info("Checking pagination button states on last page...");
	        Assert.assertTrue(invoiceInquiry.isFirstPageButtonEnabled(), " '<<' should be enabled on last page");
	        Assert.assertTrue(invoiceInquiry.isPrevPageButtonEnabled(), " '<' should be enabled on last page");
	        Assert.assertTrue(invoiceInquiry.isNextPageButtonDisabled(), " '>' should be disabled on last page");
	        Assert.assertTrue(invoiceInquiry.isLastPageButtonDisabled(), " '>>' should be disabled on last page");
	        logger.info("✅ Pagination button states verified successfully on last page");
	        
	        // ✅ Navigate to last page
	        if (invoiceInquiry.isPrevPageButtonEnabled()) {
	            logger.info("Clicking Prev Page button...");
	            invoiceInquiry.goToPrevPage();
	            Thread.sleep(2000);
	            logger.info("✅ Navigated to Prev page");
	        }

	        // ✅ Validate pagination button states on last page
	        logger.info("Checking pagination button states on last page...");
	        Assert.assertTrue(invoiceInquiry.isFirstPageButtonEnabled(), "'<<' should be enabled on middle page");
	        Assert.assertTrue(invoiceInquiry.isPrevPageButtonEnabled(), "'<' should be enabled on middle page");
	        Assert.assertTrue(invoiceInquiry.isNextPageButtonEnabled(), "'>' should be enabled on middle page");
	        Assert.assertTrue(invoiceInquiry.isLastPageButtonEnabled(), "'>>' should be enabled on middle page");
	        logger.info("✅ Pagination button states verified successfully on last page");

	        // ✅ Navigate back to first page
	        if (invoiceInquiry.isFirstPageButtonEnabled()) {
	            logger.info("Clicking First Page button...");
	            invoiceInquiry.goToFirstPage();
	            Thread.sleep(2000);
	            logger.info("✅ Navigated back to first page");
	        }
	        
	        Assert.assertTrue(invoiceInquiry.isFirstPageButtonDisabled(), "'<<' should be disabled on first page");
	        Assert.assertTrue(invoiceInquiry.isPrevPageButtonDisabled(), "'<' should be disabled on first page");
	        Assert.assertTrue(invoiceInquiry.isNextPageButtonEnabled(), "'>' should be enabled on first page");
	        Assert.assertTrue(invoiceInquiry.isLastPageButtonEnabled(), "'>>' should be enabled on first page");
	        System.out.println("✅ First page buttons validated");
	        logger.info("===== Invoice Inquiry Table & Pagination Test Completed Successfully =====");
	        
	        // ✅ Validate Records per Page selection
	        invoiceInquiry.selectRecordsPerPage("20");
	        Thread.sleep(2000);
	        Assert.assertTrue(invoiceInquiry.getRowCount() <= 20, "Row count exceeds 20 per page!");
	        System.out.println("✅ Records per page (20) verified");

	        invoiceInquiry.selectRecordsPerPage("50");
	        Thread.sleep(2000);
	        Assert.assertTrue(invoiceInquiry.getRowCount() <= 50, "Row count exceeds 50 per page!");
	        System.out.println("✅ Records per page (50) verified");
	        
	        invoiceInquiry.selectRecordsPerPage("100");
	        Thread.sleep(2000);
	        Assert.assertTrue(invoiceInquiry.getRowCount() <= 100, "Row count exceeds 100 per page!");
	        System.out.println("✅ Records per page (100) verified");
	        
	        // ✅ Validate Records per Page selection
	        invoiceInquiry.selectRecordsPerPage("20");
	        Thread.sleep(2000);
	        Assert.assertTrue(invoiceInquiry.getRowCount() <= 20, "Row count exceeds 20 per page!");
	        System.out.println("✅ Records per page (20) verified");
	        
	        logger.info("Invoices Inquiry Pagination Controls verified successfully");
	        } catch (Exception e) {
	        	Assert.fail("Invoices Inquiry Pagination Controls test failed: " + e.getMessage());
	        }
	        
	        logger.info("******* Ending TC008_validatePaginationControls ***********");
	    }
	    

	    
	    
	    @Test(priority = 24)
	    public void verifyIncreaseRateWithGlobalSeachWithInboundType() {
	    	logger.info("******* Starting TC008_verifyIncreaseRateWithGlobalSeachWithInboundType***********");
	    	try {
	    		
	    		advanceFilterUtil.waitForFristRecordToBeLoadInTable();
	    		logger.info("Waited for the Table records to be load");
	    		
	    		Thread.sleep(5000);
	              
	    		// Expected Invoice Increase Rate Table headers
	    		 List<String> expectedHeaders = Arrays.asList("", "", "Invoice Type", "Charge Name", "Min", "Max", "Rate","New Rate","Action");
	             
	             // Validate Invoice Increase Rate Table headers
	    		 List<String> actualHeaders = tableUtil.getInvoiceTypeTableHeaders();
	              System.out.println("Actual Headers: " + actualHeaders);
	             
	             Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
	             System.out.println("✅ Headers verified: " + actualHeaders);
	             logger.info("Header fields verified successfully");
	             
	             logger.info("Expected Headers: " + expectedHeaders);
	             logger.info("Actual Headers: " + actualHeaders);

	             // Validate row data on first page
	             rowCount = tableUtil.getRowCountOfInvoiceTypeTable();
	             System.out.println("Rows on first page: " + rowCount);
	             Assert.assertTrue(rowCount > 0, "No rows found in table!");
	             logger.info("✅ Invoice Type Table rows verified successfully");
	             
	    		
				// Global Search by Types
				// 🔹 Capture Invoice Type name from Increase Rate
				String invoiceType = customerSetup.captureInvoiceTypeName();
				logger.info("Captured Invoice Type name: " + invoiceType);

				// Search by Type Name
				customerSetup.clearInvoiceTypeGlobalSeacrhField();
				customerSetup.enterCapturedInvoiceTypeValueInGlobalSearch(invoiceType);
				String searchedInvoiceTypeName = customerSetup.getGlobalSearchedInvoiceTypeAttributeValue();
				logger.info("Searched Invoice Type Name: " + searchedInvoiceTypeName);

				Assert.assertEquals(searchedInvoiceTypeName, invoiceType, "❌ Invoice Type Name search mismatch!");
				logger.info("✅ Invoice Type name search verified successfully");
				 
				 
				 customerSetup.captureRateBeforeIncrease(); 
				 System.out.println("Captured Increased Rate befpre Rate ");
				 
				 // Method 1 -- Applied IncreaseRate 2%
				 double updatedRate = customerSetup.applyRateIncrease(2);  
				 Thread.sleep(5000);
				 
				 // Method 2 Validate Increased Rate by 2%
				 customerSetup.validateIncreasedRate(updatedRate, 2);      

				 
				 confirmPopUtil.validateConfirmPopupMessage("Amounts updated successfully.");
				 Thread.sleep(5000);
				 
				 
				 advanceFilterUtil.waitForFristRecordToBeLoadInTable();
		    	logger.info("Waited for the Table records to be load"); 
		    	
		    	Thread.sleep(5000);;
		    	
				 
				
				 logger.info("Increase Rate With Global Seach With Inbound Type completed successfully");
			} catch (Exception e) {
				 Assert.fail("Increase Rate Setup tab test failed: " + e.getMessage());
			}
	    	logger.info("******* Ending TC008_verifyIncreaseRateWithGlobalSeachWithInboundType ***********");
	    }
	
	    
	    
	    
	    @Test(priority = 25)
	    public void verifyIncreaseRateLogsFor() {
	    	logger.info("******* Starting TC008_verifyIncreaseRateLogsFor ***********");
	    	try {
	    		
	    		 customerSetup.validateIncreaseRateSelectAllFunctionality();
		         logger.info("Verified Increase Rate Sellect all functionality check boxes");
		         Thread.sleep(5000);
		         
		         advanceFilterUtil.waitForFristRecordToBeLoadInTable();
			    	logger.info("Waited for the Table records to be load"); 
		    	
		    	Thread.sleep(5000);
				 customerSetup.clickOnViewLogAction();
				 logger.info("Clicked on View Log Action button"); 
				
					customerSetup.viewAuditLogPopup();
					logger.info("Viewed Audit Log popup successfully");
				 
				 logger.info("===== Customer Setup Global Search field cleared Successfully =====");
			} catch (Exception e) {
				 Assert.fail("Increase Rate Setup tab test failed: " + e.getMessage());
			}
	    	logger.info("******* Ending TC008_verifyIncreaseRateLogsFor ***********");
	    }
	    
*/	    
	   
	    
	    
	    @Test(priority = 26)
	    public void verifyCustomerSetupSetting() {
	        logger.info("******* Starting TC008_verifyCustomerSetupSetting ***********");
	        try {
	        	
	        	Thread.sleep(2000);
	        	customerSetup.clickOnCustomerSettingsTab();
	        	logger.info("Clicked on Customer Setup Setting tab");
	        	
	        	System.out.println("Customer Setup Settings tab : "+customerSetup.getCustomerSettingsHeaderText());
	        	
	            Assert.assertEquals(customerSetup.getCustomerSettingsHeaderText(), "Settings", "Settings header text not diplayed");
	            Assert.assertEquals(customerSetup.getCustomerSettingsCardTitleText(), "Customer Setting", "Customer Setting Card title is not displayed");
	            Assert.assertEquals(customerSetup.getLocationNameOnEachTab(), "Location:AC04", "Location Name: AC04 field is not displayed on Customer Setup Setting tab");
	            Assert.assertEquals(customerSetup.getCustomerNameOnEachTab(), "Customer:NA32 (NATURAL SODA)", "Customer Name: NA32: field is not displayed on Customer Setup Setting tab");
	            
	            logger.info("Location Name : "+customerSetup.getLocationNameOnEachTab());
	            logger.info("Customer Name : "+customerSetup.getCustomerNameOnEachTab());
	            
	            logger.info("Verified Settings header and card title text");
	            
	            // All field labels validation
	            List<String> expectedLabels = Arrays.asList(
	                    "Inbound",
	                    "Outbound",
	                    "Storage",
	                    "Inbound Invoice",
	                    "Outbound Invoice",
	                    "Storage Invoice",
	                    "Start Date of Billing",
	                    "Secondary Approver",
	                    "Free Days",
	                    "H. Increment",
	                    "Hourly Minimum"
	                );

	                customerSetup.validateCustomerSettingsAllFieldLabels(expectedLabels);
	                logger.info("Verified all field labels on Customer Setup Setting tab");
	            
	           // Required field labels validation
	           List<String> expectedRequiredLabels = Arrays.asList( 
	        		   "Inbound",
	                    "Outbound",
	                    "Storage",
	                    "Inbound Invoice",
	                    "Outbound Invoice",
	                    "Storage Invoice",
	                    "Start Date of Billing");
	           
	           	customerSetup.validateCustomerSettingsRequiredLabels(expectedRequiredLabels);
	           logger.info("Verified required field labels on Customer Setup Setting tab");
	           
	           
	           // Step 1 → Capture original customer
	          String oldCustomer = customerSetup.getCurrentCustomer();
	          logger.info("Original Customer captured: " + oldCustomer);
	           
	          // Step 2 → Change customer using advance filter
	           advanceFilterUtil.fillCustomerFilter("GL61");
	           Thread.sleep(1000);
	           
	           String newCustomer = customerSetup.getCurrentCustomer();
	           logger.info("New Customer selected: " + newCustomer);

	           // Step 4 → (Optional) Validate old customer and new customer are not same
	           Assert.assertNotEquals(oldCustomer, newCustomer, "❌ Old and new customer should not be the same!");
	           logger.info("✅ Old and new customer are different as expected.");
	           Thread.sleep(2000);
	           
	           Assert.assertEquals(customerSetup.getLocationNameOnEachTab(), "Location:HL08", "Location Name: HL08 field is not displayed on Customer Setup Setting tab");
	           Assert.assertEquals(customerSetup.getCustomerNameOnEachTab(), "Customer:GL61 (AAHU BARAH USA)", "Customer Name: Gl61: field is not displayed on Customer Setup Setting tab");
	           logger.info("Location Name after customer change : "+customerSetup.getLocationNameOnEachTab());
	           logger.info("Customer Name after customer change : "+customerSetup.getCustomerNameOnEachTab());
	           
	           logger.info("Customer Setup Setting tab fields verified successfully after changing customer");
	           
	           Thread.sleep(2000);
	           // Step 2 → Change customer using advance filter
	           advanceFilterUtil.fillCustomerFilter("NA32");
	           Thread.sleep(1000);
	           logger.info("Reverted back to original customer using advance filter");
	           
	           String revertBackOriginalCustomer = customerSetup.getCurrentCustomer();
		       logger.info("Reverted back to Original Customer and captured: " + revertBackOriginalCustomer);
		          
		       Thread.sleep(2000);
		       
		       Assert.assertEquals(customerSetup.getLocationNameOnEachTab(), "Location:AC04", "Location Name: AC04 field is not displayed on Customer Setup Setting tab");
	           Assert.assertEquals(customerSetup.getCustomerNameOnEachTab(), "Customer:NA32 (NATURAL SODA)", "Customer Name: NA32: field is not displayed on Customer Setup Setting tab");
	           logger.info("Location Name after customer change : "+customerSetup.getLocationNameOnEachTab());
	           logger.info("Customer Name after customer change : "+customerSetup.getCustomerNameOnEachTab());
	           
	           logger.info("Customer Setup Setting tab fields verified successfully after reverting back to original customer");
	           
	           List<String> expected = Arrays.asList(
	        	        "Email:", "Invoice is sent to the chosen",
	        	        "Print & Email:", "Invoice is sent to the logged-in secondary approver once approved."
	        	    );

	        	    customerSetup.validateInfoTooltipContent(expected);
	        	    logger.info("Verified all Info tooltip contents on Customer Setup Setting tab");
	        	    
	        	    
	        customerSetup.validateCheckBoxesPresentInSendInvoiceVia(3);
	        logger.info("Verified check boxes are present under Send Invoice Via label");
	        
	        customerSetup.selectSendInvoiceViaCheckboxByLabel("Email");
	        logger.info("Selected Email check box in the Sending Invoice Via label");
	        
	        customerSetup.validateToEmailInputVisibility(true);
	        logger.info("Verified To Email input field is visible after selecting Email check box");
	        
	        customerSetup.selectSendInvoiceViaCheckboxByLabel("Print and Mail");
	        logger.info("Selected Print and Mail check box in the Sending Invoice Via label");
	        
	        customerSetup.validateToEmailInputVisibility(false);
	        logger.info("Verified To Email input field is not visible after deselecting Email check box");
	        
	        customerSetup.selectSendInvoiceViaCheckboxByLabel("Email");
	        logger.info("Selected Email check box in the Sending Invoice Via label");
	        
	        customerSetup.validateToEmailInputVisibility(true);
	        logger.info("Verified To Email input field is visible after selecting Email check box");
	        
	        customerSetup.validateCheckBoxesPresentInMiscSettings(4);
	        logger.info("Verified check boxes are present under Misc Settings label");
	        
	        customerSetup.selectMisSettingsCheckboxByLabel("Change 'R' type orders only");
	        logger.info("Selected Change 'R' type orders only check box in the Misc Settings label");
	        
	           
	        List<String> expectedButtons = Arrays.asList(
	                "Copy Rate By",
	                "Deactivate",
	                "Save",
	                "Calendar"  );

	        customerSetup.validateAllButtons(expectedButtons);
	        logger.info("Verified all actions button contents on Customer Setup Setting tab");

	        // Example: click Reset
	        customerSetup.clickButtonByName("Save");
	        
	        confirmPopUtil.validateConfirmationPopupDisplayed();
	        logger.info("Customer Setting confirmation popup displayed");
	        
	        confirmPopUtil.validateSaveConfirmPopupFieldsOnCustomerSettings();
	        logger.info("Validated Customer Setting Save confirmation popup fields");
	        
	        confirmPopUtil.validateConfirmPopupTextsOnCustomerSettingsFields();
	        logger.info("Validated Customer Setting Save texts on confirmation popup fields");
	        
	        confirmPopUtil.clickOnSaveButton();
	        logger.info("Clicked on Confirm Setting Save button");
	        
	        confirmPopUtil.validateConfirmPopupMessage("Billing setting updated successfully.");
	        logger.info("Successfully validated confrimation message after saving the Customer Settings");
	        
	        System.out.println("✔ Test Completed: Customer value updated correctly!");
	           
	           
	        } catch (Exception e) {
	            Assert.fail("Customer Setup setting tab test failed: " + e.getMessage());
	        }
	        logger.info("******* Ending TC008_verifyCustomerSetupSetting ***********");
	    }
	    
	    
	    
	    @Test(priority = 27)
	    public void verifyCustomerSetupSettingCopyRateByFunction() {
	    	logger.info("******* Starting TC008_verifyCopyRateByFunction ***********");
	    	try {
	    		
		        customerSetup.clickButtonByName("Copy Rate By");
		        logger.info("Clicked on Copy Rate By button");
		        
		        customerSetup.validateCopyRateByTitle("Copy Rate By");
		        logger.info("Wait and Validated Copy Rate By popup title");
		        
		        List<String> expectedButtons = Arrays.asList("Location", "Customer"  );
		        customerSetup.validateAllButtons(expectedButtons);
		        logger.info("Verified all required fields on Copy Rate By tab");
		        
		        advanceFilterUtil.fillCopyRateByFilter("AC01","FL51");
		        logger.info("Filled Copy Rate By Location and Customer fields");
		        
		        customerSetup.clickOnCopyRateBySaveButton();
		        logger.info("Clicked on Copy Rate By Save button");
		        
		        confirmPopUtil.validateCopyRateByConfirmPopUpMessage();
		        logger.info("Wait and Validated Copy Rate By confirmation popup fields");
		        
		        confirmPopUtil.validateConfirmPopupTextsOnCopyRateByFields();
		        logger.info("Validated Copy Rate By confirmation popup texts on fields");
		        
		        confirmPopUtil.clickOnCopyRateByConfirmPopupConfirmButton();
		        logger.info("Clicked on Copy Rate By Confirm button");
		        
		        confirmPopUtil.validateConfirmPopupMessage("Copied Rate By successfully.");
		        logger.info("Successfully validated confrimation message after Copy Rate By operation");
		        
				 
			} catch (Exception e) {
				 Assert.fail("Copy Rate By function test failed: " + e.getMessage());
			}
	    	logger.info("******* Ending TC008_verifyCopyRateByFunction ***********");
	    }
	    
	    @Test(priority = 28)
	    public void verifyCustomerSetupSettingCalendarFunction() {
	    	logger.info("******* Starting TC008_verifyCopyRateByFunction ***********");
	    	try {
	    		
		        customerSetup.clickButtonByName("Calendar");
		        logger.info("Clicked on Calendar button");
		        
		        customerSetup.validateCalendarTitle("Calender");
		        logger.info("Wait and Validated Calendar popup title");
		        
		        
		        datePickerUtil.selectYear(2025);
		        logger.info("Selected year 2025 in Calendar popup");
		        
		        datePickerUtil.selectDate("30");
		        
		        datePickerUtil.validateDateStates();
		        logger.info("Validated past dates are disabled and current + future dates are enabled in Calendar popup");
		        
		        datePickerUtil.selectNextAvailableDate();
		        logger.info("Selected next available date in Calendar popup");
		        
		        
		        
		        
		        
		        
		        confirmPopUtil.validateConfirmPopupMessage("Copied Rate By successfully.");
		        logger.info("Successfully validated confrimation message after Copy Rate By operation");
		        
				 
			} catch (Exception e) {
				 Assert.fail("Copy Rate By function test failed: " + e.getMessage());
			}
	    	logger.info("******* Ending TC008_verifyCopyRateByFunction ***********");
	    }
	    
}
