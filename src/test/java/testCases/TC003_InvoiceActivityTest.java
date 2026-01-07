
package testCases;

import java.awt.AWTException;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.InvoiceActivityPage;
import pageObjects.InvoiceInquiryPage;
import pageObjects.WorkCenter;
import testBase.BaseClass;
import utilities.AdanceFiltersAndGlobalFiltersUtility;
import utilities.ConfirmationPopUpUtility;
import utilities.DatePickerUtil;
import utilities.LoginUtility;
import utilities.TableValidationAndPaginationValidation;

public class TC003_InvoiceActivityTest extends BaseClass {

	InvoiceActivityPage invoiceActivity;
	LoginUtility loginUtil;
	WorkCenter workCenter;
	AdanceFiltersAndGlobalFiltersUtility advanceFiltersUtil;
	TableValidationAndPaginationValidation tableUtil;
	ConfirmationPopUpUtility confirmPopUtil;
	InvoiceInquiryPage invoiceInquiry;
	DatePickerUtil datePicker;

	List<String> actualHeaders;
	List<String> expectedHeaders;
	int rowCount;
	List<String> firstRow;

	String invoiceNumber;

	@BeforeClass(alwaysRun = true)
	public void setupPageObjects() throws AWTException {

		invoiceActivity = new InvoiceActivityPage(driver);
		loginUtil = new LoginUtility(driver);
		advanceFiltersUtil = new AdanceFiltersAndGlobalFiltersUtility(driver);
		tableUtil = new TableValidationAndPaginationValidation(driver);
		confirmPopUtil = new ConfirmationPopUpUtility(driver);
		invoiceInquiry = new InvoiceInquiryPage(driver);
		workCenter = new WorkCenter(driver);
		invoiceInquiry = new InvoiceInquiryPage(driver);
		datePicker = new DatePickerUtil(driver);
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
	public void verifyInvoiceActivityTab() {
		logger.info("******* Starting TC003_verifyInvoiceActivityTab ***********");
		try {

			Thread.sleep(2000);
			invoiceActivity.clickOnInvoiceActivityTab();
			logger.info("Clicked on Invoice Activity Tab");

			Assert.assertEquals(invoiceActivity.getInvoiceActivityListTitle(), "Invoice Activity List",
					"Invoice Activity List header text not diplayed");
			Assert.assertEquals(invoiceActivity.getOverviewOfWebElementText(), "Overview of Invoice Activity",
					"Overview of Invoice Activity card title no displayed");
			Assert.assertEquals(invoiceActivity.getPullDateLabelText(), "Pull Date",
					"Pull Date label text not displayed");
			Assert.assertEquals(invoiceActivity.getTypeLabelText(), "Type", "Type label text not displayed");

			logger.info("Verified Invoice Activity Header and Overview text");

			logger.info("******* Ending verifyInvoiceActivityTab ***********");
		} catch (Exception e) {
			Assert.fail("Invoice Activity tab test failed: " + e.getMessage());
		}
		logger.info("********* Ending TC003_verifyInvoiceActivityTab **********");
	}

	@Test(priority = 3)
	public void verifyInvoiceActivityTabCollapseSectionToShowOrHideAdvanceFilters() {
		logger.info(
				"******* Starting TC003_verifyInvoiceActivityTabCollapseSectionToShowOrHideAdvanceFilters ***********");
		try {
			// by default collapse section shown
			logger.info("By default Collapse section in expanded state");

			advanceFiltersUtil.expandCollapseSection();
			logger.info("Clicked on Collapse section to show all Advance filters");

			Assert.assertTrue(advanceFiltersUtil.validateTypeFilterEnabled(), "Type Advance Filter should be enabled");
			Assert.assertTrue(advanceFiltersUtil.validateDatePickerContainerisEnabled(),
					"Invoice Charge Advance Filter should be enabled");
			logger.info("By default Collapse section expanded and shows the Advance filters");

			Assert.assertTrue(advanceFiltersUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
			Assert.assertTrue(advanceFiltersUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
			logger.info("Apply and Clear buttons are Disabled");

			// Click on collapse button to hide and validate all advance filters hidden
			advanceFiltersUtil.hideCollapseSection();
			logger.info("Clicked on Collapse section to hide all Advance filters");
			Thread.sleep(3000);

			Assert.assertTrue(advanceFiltersUtil.validateTypeFilterHidden(),
					"Location Advance Filter should be Hidden");
			Assert.assertTrue(advanceFiltersUtil.validateDateFilterHidden(), "Date Picker Container should be Hidden");
			logger.info("Advance filters are Hidden");

			// Again Click on collapse button to Show and validate all advance filters
			// shown.
			advanceFiltersUtil.expandCollapseSection();
			logger.info("Clicked on Collapse section to show all Advance filters");
			Thread.sleep(3000);

			Assert.assertTrue(advanceFiltersUtil.validateTypeFilterEnabled(),
					"Location Advance Filter should be enabled");
			Assert.assertTrue(advanceFiltersUtil.validateDatePickerContainerisEnabled(),
					"Invoice Charge Advance Filter should be enabled");
			logger.info("Advance filters are Shown");

			Assert.assertTrue(advanceFiltersUtil.validateApplyButtonDisabled(), "Apply button should be Disabled");
			Assert.assertTrue(advanceFiltersUtil.validateClearButtonDisabled(), "Clear button should be Disabled");
			logger.info("Apply and Clear buttons are Disabled");

			logger.info("Invoice Activity tabs advance filters fields verified successfully");
		} catch (Exception e) {
			Assert.fail("Invoice Activity tab advance filters fields test failed: " + e.getMessage());
		}
		logger.info(
				"********* Ending TC003_verifyInvoiceActivityTabCollapseSectionToShowOrHideAdvanceFilters **********");
	}

	@Test(priority = 4)
	public void verifyInvoiceActivityRecord() {
		logger.info("******* Starting TC003_verifyInvoiceActivityRecord ***********");
		try {

			advanceFiltersUtil.FillAdvanceFiltersInInvoiceActivityListUsingType("Outbound");
			datePicker.clickOnDatePickerContainer();
			logger.info("Clicked on Date Picker Container");

			datePicker.selectDate("November 2025", "19");
			logger.info("Selected Pull Date from Date Picker");

			advanceFiltersUtil.clickOnApplyButton();
			logger.info("Clicked on Apply Button to apply the Advance filters");
			Thread.sleep(2000);

			// Validate Invoice Activity Table
			 expectedHeaders = Arrays.asList("Activity ID", "Activity Type", "Total Invoice Count", "Pull Date", "Action");

			// Validate Invoice Activity headers Table
			 actualHeaders = tableUtil.getTableHeaders();

			Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
			System.out.println("✅ Headers verified: " + actualHeaders);
			logger.info("Header fields verified successfully");

			logger.info("Expected Headers: " + expectedHeaders);
			logger.info("Actual Headers: " + actualHeaders);

			// Validate row data on first page
			int rowCount = tableUtil.getRowCount();
			System.out.println("Rows on first page: " + rowCount);
			Assert.assertTrue(rowCount > 0, "No rows found in table!");
			logger.info("✅ Table rows verified successfully");

			// ✅ Validate first row data
			List<String> firstRow = tableUtil.getTableRowData(0);
			System.out.println("✅ First row data: " + firstRow);

			invoiceActivity.clickOnViewInvoiceDetialsActionButton();
			logger.info("Clicked on View Invoice Details Action Button");

			Thread.sleep(5000);

			invoiceActivity.getInvoiceDetailsPullIDTitleText();
			logger.info("Invoice Details Pull ID Title text verified: "
					+ invoiceActivity.getInvoiceDetailsPullIDTitleText());

			// Validate Invoice Header Details Table
			expectedHeaders = Arrays.asList("Invoice Details", "Invoice counts", "Location", "Customer");

			// Validate Invoice headers
			actualHeaders = invoiceActivity.getInvoiceDetailsTableHeaders();

			Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
			System.out.println("✅ Invoice Details Headers verified: " + actualHeaders);
			logger.info("Header fields verified successfully");

			logger.info("Invoice Detials Expected Headers: " + expectedHeaders);
			logger.info("Invoice Details Actual Headers: " + actualHeaders);

			// Validate row data on first page
			rowCount = invoiceActivity.getRowCountInvoiceDetails();
			System.out.println("Rows on first page: " + rowCount);
			Assert.assertTrue(rowCount > 0, "No rows found in table!");
			logger.info("✅ Invoice details Table rows verified successfully");

			// ✅ Validate first row data
			firstRow = invoiceActivity.getTableRowDataOfInvoiceDetails(0);
			System.out.println("✅Invoice details First row data: " + firstRow);

			invoiceActivity.clickOnExpandOrHideInvoiceDetailsButton();
			logger.info("Clicked on Expand/Hide Invoice Details Button");

			// Validate Invoice Table Details
			expectedHeaders = Arrays.asList("Invoice Number", "Created On", "Amount", "Status", "Action");

			// Validate Invoice headers
			actualHeaders = invoiceActivity.getInvoiceTable();

			Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
			System.out.println("✅ Invoice Headers verified: " + actualHeaders);
			logger.info("Invoice Header fields verified successfully");

			logger.info("Invoice Expected Headers: " + expectedHeaders);
			logger.info("Invoice Actual Headers: " + actualHeaders);

			// Validate row data on first page
			rowCount = invoiceActivity.getRowCountInvoice();
			System.out.println("Rows on first page: " + rowCount);
			Assert.assertTrue(rowCount > 0, "No rows found in table!");
			logger.info("✅ Invoice Table rows verified successfully");

			// ✅ Validate first row data
			firstRow = invoiceActivity.getTableRowDataOfInvoice(0);
			logger.info("Invoice First row data: " + firstRow);
			System.out.println("✅ Invoice First row data: " + firstRow);

			// ✅ Fetch invoice number from the first row
			invoiceNumber = invoiceActivity.getInvoiceNumberFromRow(0);
			System.out.println("🧾 Invoice Number from Invoice Activity first row: " + invoiceNumber);

			invoiceActivity.clickOnViewActionButtonNavigatesToWorkCenter();
			logger.info("Clicked on View Action Button and Navigates to Work Center Tab ");

			Thread.sleep(3000);

			logger.info("Invoice Activity record verified successfully");
		} catch (Exception e) {
			Assert.fail("Invoice Activity record test failed: " + e.getMessage());
		}
		logger.info("********* Ending TC003_verifyInvoiceActivityRecord **********");
	}

	@Test(priority = 5, dependsOnMethods = "verifyInvoiceActivityRecord")
	public void verifyInvoiceActivityDetailsOnWorkCenterTab() {
		logger.info("******* Starting TC003_verifyInvoiceActivityDetailsOnWorkCenterTab ***********");
		try {

			advanceFiltersUtil.waitForFristRecordToBeLoadInTable();
			logger.info("Waited for the first record to be loaded in Work Center table");

			// Validate Work Center Tab Header
			Assert.assertEquals(workCenter.validateWorkCenterHeaderText(), "Work Center",
					"Work Center header text not diplayed");
			Assert.assertEquals(workCenter.validateWorkCenterListText(), "Work Center List",
					"Work Center List text not diplayed");
			logger.info("Validated Invoices Inquiry header and List text on the tab");

			Thread.sleep(5000);

			// Validate Work Center Table Headers
			List<String> expectedHeaders = Arrays.asList("Invoice", "Type", "Location", "Customer", "Created Date",
					"Total", "Method", "Status", "Action");

			// Validate Work Center headers Table
			List<String> actualHeaders = tableUtil.getTableHeaders();

			Assert.assertEquals(actualHeaders, expectedHeaders, "Table headers mismatch!");
			System.out.println("✅ Work Center Headers verified: " + actualHeaders);
			logger.info("Work Center Header fields verified successfully");

			logger.info("Work Center Expected Headers: " + expectedHeaders);
			logger.info("Work Center Actual Headers: " + actualHeaders);

			// Validate row data on first page
			int rowCount = tableUtil.getRowCount();
			System.out.println("Rows on first page: " + rowCount);
			Assert.assertTrue(rowCount > 0, "No rows found in table!");
			logger.info("✅ Work Center Table rows verified successfully");

			// ✅ Validate first row data
			List<String> firstRow = tableUtil.getTableRowData(0);
			System.out.println("✅ Work Center First row data: " + firstRow);

			String invoiceDetialsInvoiceNum = invoiceInquiry.getGlobalSearchedAttributeValue();
			logger.info("Searched Invoice Number: " + invoiceDetialsInvoiceNum);

			System.out.println("🧾 Captured Invoice Number from Invoice Activity: " + invoiceNumber);
			System.out.println("🔍 Invoice Number found in Work Center: " + invoiceDetialsInvoiceNum);

			Assert.assertEquals(invoiceDetialsInvoiceNum, invoiceNumber, "❌ Invoice Number search mismatch!");
			logger.info("✅ Invoice Number search verified successfully");

			logger.info("Invoice on Work Center tab verified successfully with Invoice Activity tab");

		}

		catch (Exception e) {
			Assert.fail("Invoice on Work Center tab test failed: " + e.getMessage());
		}
		logger.info("********* Ending TC003_verifyInvoiceActivityDetailsOnWorkCenterTab **********");
	}

}
