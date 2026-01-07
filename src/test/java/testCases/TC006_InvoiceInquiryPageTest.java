package testCases;

import java.awt.AWTException;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.InvoiceInquiryPage;
import testBase.BaseClass;
import utilities.AdanceFiltersAndGlobalFiltersUtility;
import utilities.DatePickerUtil;
import utilities.LoginUtility;

public class TC006_InvoiceInquiryPageTest extends BaseClass {
	
	
	InvoiceInquiryPage invoiceInquiry;
    LoginUtility loginUtil;
    AdanceFiltersAndGlobalFiltersUtility advanceFiltersUtil;
    DatePickerUtil datePickerUtil;

    @BeforeClass
    public void setupPageObjects() throws AWTException {
    	invoiceInquiry = new InvoiceInquiryPage(driver);
        loginUtil = new LoginUtility(driver);
        advanceFiltersUtil = new AdanceFiltersAndGlobalFiltersUtility(driver);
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
    public void verifyInvoicesInquiryTab() {
        logger.info("******* Starting TC006_verifyInvoicesInquiryTab***********");
        try {
        	
        	invoiceInquiry.clickOnInvoiceInquirytab();
        	logger.info("Clicked on Work Center Tab");
        	
            Assert.assertEquals(invoiceInquiry.validateInvoiceInquiryHeaderText(), "Invoices Inquiry", "Invoices Inquiry header text not diplayed");
            Assert.assertEquals(invoiceInquiry.validateInvoiceInquiryListText(), "Invoices Inquiry List", "Invoices Inquiry List text not diplayed");
            logger.info("Validated Invoices Inquiry header and List text on the tab");
        	
            logger.info("Invoices Inquiry tab verified successfully");
        } catch (Exception e) {
            Assert.fail("Invoices Inquiry tab test failed: " + e.getMessage());
        }
        logger.info("******* Completed TC006_verifyInvoicesInquiryTab ***********");
    }
    
    
    @Test(priority = 3)
    public void verifyInvoiceInquiryTabCollapseSectionToShowOrHideAdvanceFilters() {
        logger.info("******* Starting TC006_verifyInvoiceInquiryTabCollapseSectionToShowOrHideAdvanceFilters ***********");
        try {
        	
        	//by default collapse section shown
        	logger.info("By default Collapse section in expanded state");
        	
        	advanceFiltersUtil.expandCollapseSection();
        	logger.info("Clicked on Collapse section to show all Advance filters");
        	
        	Assert.assertTrue(advanceFiltersUtil.validateDatePickerContainerisEnabled(),  "Date Picker Container should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateLocationFilterEnabled(),  "Location Advance Filter should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateCustomerFilterEnabled(),  "Customer Advance Filter should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateStautsFilterEnabled(),  "Status Advance Filter should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateTypeFilterEnabled(),  "Type Advance Filter should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateRateByFilterEnabled(),  "Rate By Advance Filter should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateInvoiceChargeFilterEnabled(),  "Invoice Charge Advance Filter should be enabled");
        	
        	logger.info("By default Collapse section expanded and shows the Advance filters");
        	
        	Assert.assertTrue(advanceFiltersUtil.validateClearButtonShown(), "Clear button should be displayed");
        	Assert.assertTrue(advanceFiltersUtil.validateApplyButtonShown(), "Apply button should be displayed");
        	logger.info("Apply and Clear buttons are displayed");
        	
        	//Click on collapse button to hide and validate all advance filters hidden
        	advanceFiltersUtil.hideCollapseSection();
        	logger.info("Clicked on Collapse section to hide all Advance filters");
        	Thread.sleep(3000);
        	
        	Assert.assertTrue(advanceFiltersUtil.validateLocationFilterHidden(),  "Location Advance Filter should be Hidden");
        	Assert.assertTrue(advanceFiltersUtil.validateCustomerFilterHidden(),  "Customer Advance Filter should be Hidden");
        	Assert.assertTrue(advanceFiltersUtil.validateStautsFilterHidden(),  "Status Advance Filter should be Hidden");
        	Assert.assertTrue(advanceFiltersUtil.validateTypeFilterHidden(),  "Type Advance Filter should be Hidden");
        	Assert.assertTrue(advanceFiltersUtil.validateRateByFilterHidden(),  "Rate By Advance Filter should be Hidden");
        	Assert.assertTrue(advanceFiltersUtil.validateInvoiceChargeFilterHidden(),  "Invoice Charge Advance Filter should be Hidden");
        	Assert.assertTrue(advanceFiltersUtil.validateDatePickerContainerisHidden(),  "Date Picker Container should be Hidden");
        	
        	logger.info("Advance filters are Hidden");
        	
        	Assert.assertTrue(advanceFiltersUtil.validateClearButtonHidden(), "Clear button should be displayed");
        	Assert.assertTrue(advanceFiltersUtil.validateApplyButtonHidden(), "Apply button should be displayed");
        	logger.info("Apply and Clear buttons are hidden");
        	
        	//Again Click on collapse button to Show and validate all advance filters shown.
        	advanceFiltersUtil.expandCollapseSection();
        	logger.info("Clicked on Collapse section to show all Advance filters");
        	Thread.sleep(3000);
        	
        	Assert.assertTrue(advanceFiltersUtil.validateDatePickerContainerisEnabled(),  "Date Picker Container should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateLocationFilterEnabled(),  "Location Advance Filter should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateCustomerFilterEnabled(),  "Customer Advance Filter should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateStautsFilterEnabled(),  "Status Advance Filter should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateTypeFilterEnabled(),  "Type Advance Filter should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateRateByFilterEnabled(),  "Rate By Advance Filter should be enabled");
        	Assert.assertTrue(advanceFiltersUtil.validateInvoiceChargeFilterEnabled(),  "Invoice Charge Advance Filter should be enabled");
        	
        	logger.info("Advance filters are Shown");
        	
        	
        	Assert.assertTrue(advanceFiltersUtil.validateClearButtonShown(), "Clear button should be displayed");
        	Assert.assertTrue(advanceFiltersUtil.validateApplyButtonShown(), "Apply button should be displayed");
        	logger.info("Apply and Clear buttons are displayed");
        	
        	
            logger.info("Invoice Inquiry tabs advance filters fields verified successfully");
        } catch (Exception e) {
            Assert.fail("Invoice Inquiry tab advance filters fields test failed: " + e.getMessage());
        }
        logger.info("******* Completed TC006_verifyInvoiceInquiryTabCollapseSectionToShowOrHideAdvanceFilters ***********");
    }
    
    
    
    @Test(priority = 4)
    public void verifyInvoicesInquiryGlobalSearchByDifferentFields() {
        logger.info("******* Starting TC006_verifyInvoicesInquiryGlobalSearchByDifferentFields***********");
        try {
        	
        	advanceFiltersUtil.FillAdvanceFilters("Outbound", "HL08", "RA49", "Voided", "Pallet", "Acc.Pallet Charges");
        	datePickerUtil.selectDateRange("August 2025", "1", "August 2025", "31");
        	logger.info("Applied Advance filters to get the data in the table");
        	
        	advanceFiltersUtil.clickOnApplyButton();
			logger.info("Clicked on Apply button and values entered in the advance filters fields are applied Successfully");
			Thread.sleep(1000);
        	
        	 logger.info("===== Starting Invoice Inquiry Search Validation Test =====");

             // 🔹 Capture invoice number from first row
             String invoiceNum = invoiceInquiry.captureGeneratedInvoiceNumber();
             logger.info("Captured Invoice Number: " + invoiceNum);

             // Search by Invoice Number
             invoiceInquiry.searchInvoice(invoiceNum);
             String searchedInvoiceNum = invoiceInquiry.getGlobalSearchedAttributeValue();
             logger.info("Searched Invoice Number: " + searchedInvoiceNum);

             Assert.assertEquals(searchedInvoiceNum, invoiceNum, "❌ Invoice Number search mismatch!");
             logger.info("✅ Invoice Number search verified successfully");

             // 🔹 Capture invoice type from first row
             String invoiceType = invoiceInquiry.captureGeneratedInvoiceType();
             logger.info("Captured Invoice Type: " + invoiceType);

             // Search by Invoice Type
             invoiceInquiry.searchInvoiceType(invoiceType);
             String searchedInvoiceType = invoiceInquiry.getGlobalSearchedAttributeValue();
             logger.info("Searched Invoice Type: " + searchedInvoiceType);
             
             Assert.assertEquals(searchedInvoiceType, invoiceType, "❌ Invoice Type search mismatch!");
             logger.info("✅ Invoice Type search verified successfully");

             // 🔹 Capture invoice location from first row
             String invoiceLocation = invoiceInquiry.captureGeneratedInvoiceLocationName();
             logger.info("Captured Invoice Location: " + invoiceLocation);

             // Search by Invoice Location
             invoiceInquiry.searchInvoiceLocation(invoiceLocation);
             String searchedInvoiceLocation = invoiceInquiry.getGlobalSearchedAttributeValue();
             logger.info("Searched Invoice Location: " + searchedInvoiceLocation);

             Assert.assertEquals(searchedInvoiceLocation, invoiceLocation, "❌ Invoice Location search mismatch!");
             logger.info("✅ Invoice Location search verified successfully");
             
             // 🔹 Capture invoice customer name from first row
             String invoiceCustomer = invoiceInquiry.captureGeneratedInvoiceCustomerName();
             logger.info("Captured Invoice Customer: " + invoiceCustomer);

             // Search by Invoice Customer name
             invoiceInquiry.searchInvoiceCustomer(invoiceCustomer);
             String searchedInvoiceCustomer = invoiceInquiry.getGlobalSearchedAttributeValue();
             logger.info("Searched Invoice Customer: " + searchedInvoiceCustomer);

             Assert.assertEquals(searchedInvoiceCustomer, invoiceCustomer, "❌ Invoice Customer search mismatch!");
             logger.info("✅ Invoice Customer search verified successfully");

             
             // 🔹 Capture invoice Total Amount from first row
             String invoiceTotalAmount = invoiceInquiry.captureGeneratedInvoiceTotalAmount();
             logger.info("Captured Invoice Total Amount: " + invoiceTotalAmount);

             // Search by Invoice Customer
             invoiceInquiry.searchInvoiceTotalAmount(invoiceTotalAmount);
             String searchedInvoiceTotalAmount = invoiceInquiry.getGlobalSearchedAttributeValue();
             logger.info("Searched Invoice Total Amount: " + searchedInvoiceTotalAmount);

             Assert.assertEquals(searchedInvoiceTotalAmount, invoiceTotalAmount, "❌ Invoice Total Amount search mismatch!");
             logger.info("✅ Invoice Total Amount search verified successfully");
             
             invoiceInquiry.clearGlobalSeacrhField();
             logger.info("===== Invoice Inquiry Global Search field cleared Successfully =====");
             advanceFiltersUtil.clickOnClearButton();
             logger.info("Clicked on Clear button and Advance filter values cleared Successfully");
             Thread.sleep(3000);
             
             advanceFiltersUtil.refreshPage();
         	logger.info("Page is refreshed Successfully to clear the previous applied filters");
             
             logger.info("===== Invoice Inquiry Global Search Test Completed by Invoice, Type, Location, Customer and Amount Successfully =====");
             
        } catch (Exception e) {
            Assert.fail("Invoices Inquiry Global Search test failed: " + e.getMessage());
        }
        logger.info("******* Completed TC006_verifyInvoicesInquiryGlobalSearchByDifferentFields ***********");
    }
    
    
    
    @Test(priority = 5)
    public void verifyInvoicesInquiryAdvanceFiltes() {
        logger.info("******* Starting TC006_verifyInvoicesInquiryAdvanceFiltes***********");
        try {
        	
        	
        	//Advance filters values enters and Apply & Clear enabled
        	advanceFiltersUtil.FillAdvanceFilters("Inbound", "AC04", "PR53", "Emailed To Customer", "Hour", "Acc.Extra Labor Charges");
        	datePickerUtil.selectDateRange("September 2025", "1", "September 2025", "31");
        	Thread.sleep(2000);
        	
        	Assert.assertTrue(advanceFiltersUtil.validateClearButtonEnabled(),  "Clear button should be enabled");
            Assert.assertTrue(advanceFiltersUtil.validateApplyButtonEnabled(),  "Apply button should be enabled");
            
            advanceFiltersUtil.clickOnApplyButton();
            logger.info("Clicked on Apply button and values entered in the advance filters fields are applied Successfully");
            
            logger.info("Invoices Inquiry Advance filter is applied for the AC04 & PR53 - Emailed to Customer status verified successfully");
        } catch (Exception e) {
            Assert.fail("Invoices Inquiry Advance filter test failed: " + e.getMessage());
        }
        logger.info("******* Completed TC006_verifyInvoicesInquiryAdvanceFiltes ***********");
    }
    
   
    
    @Test(priority = 6)
    public void validateInvoiceInquiryTableHeadersAndData() {
        logger.info("******* Starting TC006_validateInvoiceInquiryTableHeadersAndData***********");
        try {
        	
        	 // Validate Advance filters values
            List<String> expectedHeaders = Arrays.asList("Invoice", "Type", "Location", "Customer", "Created Date", "Total", "Method", "Status","Action");

            // Validate headers
            List<String> actualHeaders = invoiceInquiry.getTableHeaders();
            
            Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
            System.out.println("✅ Headers verified: " + actualHeaders);
            logger.info("Header fields verified successfully");
            
            logger.info("Expected Headers: " + expectedHeaders);
            logger.info("Actual Headers: " + actualHeaders);

            // Validate row data on first page
            int rowCount = invoiceInquiry.getRowCount();
            System.out.println("Rows on first page: " + rowCount);
            Assert.assertTrue(rowCount > 0, "No rows found in table!");
            logger.info("✅ Table rows verified successfully");
            
            // ✅ Validate first row data
            List<String> firstRow = invoiceInquiry.getTableRowData(0);
            System.out.println("✅ First row data: " + firstRow);
            
            advanceFiltersUtil.clickOnClearButton();
        	logger.info("Clicked on clear button values entered in the fields are cleared successfully");
        	
        	advanceFiltersUtil.refreshPage();
        	logger.info("Page is refreshed Successfully to clear the previous applied filters");
        	Thread.sleep(3000);
        	
            logger.info("Invoices Inquiry tab verified successfully");
        } catch (Exception e) {
            Assert.fail("Invoices Inquiry tab test failed: " + e.getMessage());
        }
        logger.info("******* Completed TC006_validateInvoiceInquiryTableHeadersAndData ***********");
    }
    
    
    @Test(priority = 7)
    public void validatePaginationControls() throws InterruptedException {
    	logger.info("******* Starting TC006_validatePaginationControls***********");
        try {

        // Validate total records on the table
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
        logger.info("******* Completed TC006_validatePaginationControls ***********");
    }
    
   
    
}
