
package testCases;


import java.awt.AWTException;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.GeneralInvoice;
import testBase.BaseClass;
import utilities.AdanceFiltersAndGlobalFiltersUtility;
import utilities.DatePickerUtil;
import utilities.ExcelUtility;
import utilities.LoginUtility;

public class TC004_GeneralInvoiceTest extends BaseClass {

	GeneralInvoice genInv;
    ExcelUtility excel;
    LoginUtility loginUtil;
    AdanceFiltersAndGlobalFiltersUtility advanceFiltersUtil;
    DatePickerUtil datePicker;

    @BeforeClass
    public void setupPageObjects() throws AWTException {
    	genInv = new GeneralInvoice(driver);
        loginUtil = new LoginUtility(driver);
        advanceFiltersUtil = new AdanceFiltersAndGlobalFiltersUtility(driver);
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
    public void verifyGeneralInvoiceTab() {
        logger.info("******* Starting TC004_verifyGeneralInvoiceTab ***********");
        try {
        	
        	Thread.sleep(1000);
            genInv.clickOnGeneralInvoiceTab();
            
            Assert.assertEquals(genInv.validateGeneralInvoiceHeader(), "General Invoice","General Invoice header not displayed");
            
            logger.info("General Invoice tab verified successfully");
        } catch (Exception e) {
            Assert.fail("General Invoice tab test failed: " + e.getMessage());
        }
        logger.info("********* Ending TC004_verifyGeneralInvoiceTab **********");
    }
    
   
    
    @Test(priority = 3)
    public void verifyGeneralInvoiceTabFields() {
        logger.info("******* Starting TC004_verifyGeneralInvoiceTabFields ***********");
        try {
        	    
        	Assert.assertTrue(genInv.locationFieldEnabled(), "lcoation field should be enabled");
        	Assert.assertTrue(genInv.categoryFieldEnabeld(), "Category field should be enabled");
        	Assert.assertTrue(genInv.dateFieldEnabled(), "Date field should be enabled");
        	Assert.assertTrue(genInv.rateByFieldEnabeld(), "RateBy field should be enabled");
        	Assert.assertTrue(genInv.quantityFieldEnabled(), "Quantityfield should be enabled");
        	Assert.assertTrue(genInv.rateFieldEnabled(), "Rate field should be enabled");
        	
        	Assert.assertTrue(genInv.customerFieldDisabled(), "Customer field should be disabled");
        	Assert.assertTrue(genInv.subCategoryFieldDisabled(), "Sub Category field should be disabled ");
        	Assert.assertTrue(genInv.uomFieldDisabled(), "UOM field should be disabled");
        	Assert.assertTrue(genInv.chargeFieldDisabled(), "Charge field should be Disabled");
        	Assert.assertTrue(genInv.commentFieldEnabled(), "Charge field should be Disabled");
        	
            
            logger.info("General Invoice tab fields are verified successfully");
        } catch (Exception e) {
            Assert.fail("General Invoice tab test failed: " + e.getMessage());
        }
        logger.info("********* Ending TC004_verifyGeneralInvoiceTabFields **********");
    }
    
    
    @Test(priority = 4)
    public void verifyAddingSingleGeneralInvoiceLineItemCreation() {
        logger.info("******* Starting verifyAddingSingleGeneralInvoiceLineItemCreation ***********");
        try {
        	
        	Assert.assertTrue(genInv.validateAddLineItemButtonDisabled(), "Add line Item button should be Disabled");
        	Assert.assertTrue(genInv.validateSaveInvoiceHeaderButtonDisabled(), "Save Invoice Header button should be disabled");
        	logger.info("******* Before filling any required field Validated Add line Item and Save Invoice Header button is Disabled ***********");
        	
          //  genInv.fillInvoiceForm("AC04", "NA32", "Operations", "Disposal", "Box", "11", "11", "Included 1st line");
        	
        	advanceFiltersUtil.FillGeneralInvoiceFields("AC04", "NA32", "Operations", "Disposal", "Box", "11", "11", "Included 1st line");
            
            genInv.clickOnDatePickerContainer();
           // genInv.selectDateFromGenInv("November 2025", "30");
            datePicker.selectDate("November 2025", "30");
            logger.info("Filled all mandatory fields in General Invoice form");
            
            Assert.assertTrue(genInv.validateAddLineItemButtonEnabled(), "Add line Item button should be enabled");
            Assert.assertTrue(genInv.validateSaveInvoiceHeaderButtonDisabled(), "Save Invoice Header button should be disabled");
            Assert.assertTrue(genInv.validateClearButtonEnabled(), "Clear button should be enabled");
            logger.info("Validated Add line Item button is enabled and Save Invoice Header button is disabled");
            
            genInv.clickOnClearButton();
            logger.info("Clicked on Clear button in General Invoice form");
            
            Assert.assertTrue(genInv.validateConfirmationPopupDisplayed(), "Clear Confirmation Popup should be enabled");
            
            Assert.assertEquals(genInv.validateConfirmClearFormHeaderTextOnClearPopup(),
               			"Confirm Clear Form", "Confirm Clear Form - popup message validation failed!");
            Assert.assertEquals(genInv.validateConfirmClearFormDescriptionTextOnClearPopup(),
               			"Are you sure you want to clear form?", "Are you sure you want to clear form? - popup message validation failed!");
            
            Assert.assertTrue(genInv.validateCanclePopupButtonDisplayed(), "Cancle Popup button should be enabled");
            Assert.assertTrue(genInv.validateClearPopupButtonEnabled(), "Clear popup button should be enabled");
            logger.info("Validated Clear Confirmation popup details successfully");
            
            genInv.clickOnClearPopupButton();
            logger.info("Clicked on Clear button and all fields are cleared successfully");
            
            
            logger.info("Again creating Manual Invoice using different data input");
            
            genInv.reloadPage();
            logger.info("Reloaded page");
            
            genInv.clickOnGeneralInvoiceTab();
            System.out.println("Clicked On General Invoice Tab");
            
            advanceFiltersUtil.FillGeneralInvoiceFields("AC11", "CE70", "Accounting", "Deposit", "Line", "111", "11","Included 1st line");
            genInv.clickOnDatePickerContainer();
            datePicker.selectDate("November 2025", "30");
            logger.info("Filled Invoice form with all fields");
            
            genInv.clickOnAddLineItem();
            logger.info("Clicked on Add Line Item button");
            
            Assert.assertEquals(genInv.validateConfirmInvoiceLineItemSavePopupText(),
               		"Confirm Invoice Line Item Save", "Confirm Invoice Line Item Save - popup message validation failed!");
            Assert.assertEquals(genInv.validateConfirmInvoiceLineItemSaveDescriptionPopupText(),
               		"Are you sure you want to save the invoice line item with new line item?",
               		"Are you sure you want to save the invoice line item with new line item? - popup message validation failed!");
            
            genInv.clickOnSaveButton();
            logger.info("Clicked on Save button in Confirmation popup");
            
            Assert.assertTrue(genInv.validateAddLineItemButtonDisabled(), "Add line Item button should be Disabled");
            Assert.assertTrue(genInv.validateSaveInvoiceHeaderButtonEnabled(), "Save Invoice Header button should be enabled");
            Thread.sleep(3000);
			 
            logger.info("Manual invoice creation verified successfully");
            
        } catch (Exception e) {
            Assert.fail("Single General invoice line item test failed: " + e.getMessage());
        }
        logger.info("********* Ending TC004_verifyManualInvoiceCreation **********");
    }
    
  
    @Test(priority = 5)
    public void verifyEditAndDeleteCursorAction() {
        logger.info("******* Starting TC004_verifyEditAndDeleteCusrsorsActionForLineItem ***********");
        
        try {
        	
			Thread.sleep(5000);

			Assert.assertTrue(genInv.validateEditCursorPointerEnabled(), "Edit cursor pointer is NOT Enabled!");
			Assert.assertTrue(genInv.validateDeleteCursorPointerEnabled(), "Delete cursor pointer is NOT Enabled!");
			logger.info("Edit & Delete cursor Pointer Enabled ");

			genInv.clickOnEditCursorPointer();
			logger.info(" clicked on Edit cursor Pointer ");
			Thread.sleep(3000);

			Assert.assertTrue(genInv.validateUpdateLineButtonDisplayed(), "Update line button should be Displayed");
			logger.info(" Update Line Item Button displyed");

			genInv.clickOnUpdateLineItemButton();
			logger.info(" clicked on Update Line Item Button ");
			Thread.sleep(3000);

			Assert.assertTrue(genInv.validateUpdatePopupButtonDispalyed(), "Update popup button should be Displayed");
			
			genInv.clickOnUdpatePopButton();
			logger.info(" clicked on Update popup button ");

			genInv.clickOnDeleteCursorPointer();
			logger.info(" clicked on Delete Cursor Pointer ");
			Thread.sleep(2000);

			Assert.assertTrue(genInv.validateConfirmationPopupDisplayed(), "Confirmation popup should be Disabled");
			genInv.clickOnWarningPopupCancelButton();
			logger.info(" clicked on Warning popup cancel button ");

			System.out.println("Verified all actions Delete and Edit Cursor Pointer");

			Assert.assertTrue(genInv.validateAddLineItemButtonDisabled(), "Add line Item button should be Disabled");
			Assert.assertTrue(genInv.validateSaveInvoiceHeaderButtonEnabled(),"Save Invoice Header button should be enabled");
            
            logger.info("Edit and delete cursors for an line item verified successfully");
            
        } catch (Exception e) {
            Assert.fail("Edit/Delete cursor action on Line Item test failed: " + e.getMessage());
        }
        logger.info("********* Ending TC004_verifyEditAndDeleteCusrsorsActionForLineItem **********");
        
    }
    
    
   
    @Test (priority = 6)
	public void validateDataAndRowForGeneralInvoiceSingleLineItem() {
		logger.info("******** Starting TC004_validateGeneralManualInvoiceRow *******");
		
		try {
			
			 // ✅ Validate row count
    	    int rows = genInv.getRowCount();
    	    Assert.assertEquals(rows, 1, " Expected 1 row after adding manually!");
    	    
    	    // Expected values (from manual input)
    	    String expCategory = "Accounting";
    	    String expSubCategory = "Deposit";
    	    String expUOM = "LIN";
    	    String expQty = "111.00";
    	    String expRate = "$11.00";
    	    String expCharge = "$1,221.00";

    	    genInv.printAndValidateRowData(expCategory, expSubCategory, expUOM, expQty, expRate, expCharge);

    	    logger.info("General Invoice single line table row verified successfully");
		 } catch (Exception e) {
            Assert.fail("Single line General Invoice validation test failed: " + e.getMessage());
        }
		logger.info("******** Ending TC004_validateGeneralManualInvoiceRow *******");
	}
    
   
    
    @Test (priority = 7)
   	public void validateCreationGeneralInvoice() {
   		logger.info("******** Starting TC004_validateCreationGeneralInvoice *******");
   		
   		try {
   			
   			genInv.clickOnSaveInvoiceHeader();
   			Thread.sleep(3000);
   			
   			Assert.assertTrue(genInv.validateConfirmationPopupDisplayed(), "Confirmation popup should be Displayed");
   			
   			Assert.assertEquals(genInv.validateConfirmInvoiceHeaderTextOnConfirmPopup(),
               		"Confirm Invoice Header Save", "Confirm Invoice Header Save - popup message validation failed!");
   			
   			Assert.assertEquals(genInv.validateConfirmInvoiceHeaderDescriptionTextOnConfirmationPopup(),
               		"Are you sure you want to save the invoice header with new line items?",
               		"Are you sure you want to save the invoice header with new line items? - popup message validation failed!");
            
   			Assert.assertTrue(genInv.validateSaveButtonDisplayed(), "Save button Popup should be Displayed");
   			Assert.assertTrue(genInv.validateCancelButtonDisplayed(), "Cancel button Popup should be Displayed");
   			Thread.sleep(3000);
   			
   			genInv.clickOnSaveButton();
   			logger.info("Clicked on Save button in Confirmation popup");
   			
   			Assert.assertTrue(genInv.validateTheInvoiceHasBeenCreatedsuccessfullyPopupDisplayed(),
   					"The invoice has been created successfully popup should be displayed");
   			genInv.validatePopupMessage("The invoice has been created successfully.");
   			Assert.assertEquals(genInv.validateTheInvoiceHasBeenCreatedsuccessfullyPopupText(),
               		"The invoice has been created successfully.", "The invoice has been created successfully - popup message validation failed!");
   			logger.info("The invoice has been created successfully popup displayed");
   			
   			advanceFiltersUtil.refreshPage();
   			logger.info("Page is refreshed after creating General Invoice");
   			Thread.sleep(3000);
   			
   			
       	    logger.info("General Invoice has been created successfully");
   		 } catch (Exception e) {
               Assert.fail("General Invoice validation test failed: " + e.getMessage());
           }
   		logger.info("******** Ending TC004_validateCreationGeneralInvoice *******");
   	}
    
   
    
    @Test (priority = 8)
	public void validateAfterDeletingSingleLineItemNoRecordsAvaialable() {
		logger.info("******** Starting TC004_validateAfterDeletingSingleLineItemNoRecordsAvaialable *******");
		
		try {
			
			genInv.clickOnGeneralInvoiceTab();
			logger.info("Again Clicked on General Invoice tab");
        	
            genInv.fillInvoiceForm("AC11", "CE70", "Accounting", "Deposit", "Line", "111", "11", "Included 1st line");
            genInv.clickOnDatePickerContainer();
            //genInv.selectDateFromGenInv("November 2025", "30");
            datePicker.selectDate("November 2025", "30");
            logger.info("Filled all mandatory fields in General Invoice form");
            
            genInv.clickOnAddLineItem();
            logger.info("Added line item in General Invoice table");
            Thread.sleep(3000);
            genInv.clickOnSaveButton();
            logger.info("Clicked on Save button in Confirmation popup");
            Thread.sleep(3000);
            
			genInv.clickOnDeleteCursorPointer();
            logger.info("******* clicked on Delete Cursor Pointer ***********");
            Thread.sleep(3000);
            
            Assert.assertTrue(genInv.validateConfirmationPopupDisplayed(), "The Confimation popup should be displayed");
            
            genInv.clickOnWarningPopupDeleteButton();
            logger.info("******* clicked on Delete warning popup button ***********");
            
            genInv.validatePopupMessage("All items cleared successfully");
            Assert.assertEquals(genInv.validateAllitemsclearedsuccessfullyPopupText(),
            		"All items cleared successfully", "All items cleared successfully - popup message validation failed!");
            Assert.assertEquals(genInv.validateNoRecordsAvailableAfterDeletingLineItems(), "No Records Available", "No Records Available validation failed!");
            logger.info("******* All Items cleared successfully popup displayed ***********");
            
            
            // ✅ Validate row count
    	    int rows = genInv.getRowCount();
    	    Assert.assertEquals(rows, 0, "❌ Expected 0 row after adding manually!");

    	    logger.info("General Invoice delete single line item table row verified successfully");

    	    logger.info("Deleting single line item in General Invoice table row verified successfully");
		 } catch (Exception e) {
            Assert.fail("Deleting single line item in General Invoice table row validation test failed: " + e.getMessage());
        }
		logger.info("******** Ending TC004_validateAfterDeletingSingleLineItemNoRecordsAvaialable *******");
	}
    
	
	
	@Test(priority = 9)
    public void verifyInvoiceDeitalsDataFetchingFromExcel() {
        logger.info("******* Starting TC004_verifyInvoiceDetailsGFetchingFromExcel ***********");
        try {
        	advanceFiltersUtil.refreshPage();
   			logger.info("Page is refreshed after creating General Invoice");
   			Thread.sleep(3000);
   			
        	genInv.clickOnGeneralInvoiceTab();
			logger.info("Again Clicked on General Invoice tab");
        	
            String filePath = System.getProperty("user.dir") + "/testData/NewGenInv.xlsx";
            ExcelUtility excelUtil = new ExcelUtility(filePath);
            int totalRows = excelUtil.getRowCount("Sheet1");

            genInv.clickOnDatePickerContainer();
            datePicker.selectDate("November 2025", "30");

            for (int i = 1; i <= totalRows; i++) {
                String location = excelUtil.getCellData("Sheet1", i, 0);
                String customer = excelUtil.getCellData("Sheet1", i, 1);
                String category = excelUtil.getCellData("Sheet1", i, 2);
                String subCategory = excelUtil.getCellData("Sheet1", i, 3);
                String rateBy = excelUtil.getCellData("Sheet1", i, 4);
                String quantity = excelUtil.getCellData("Sheet1", i, 5);
                String rate = excelUtil.getCellData("Sheet1", i, 6);
                String comment = excelUtil.getCellData("Sheet1", i, 7);

               // genInv.fillInvoiceForm(location, customer, category, subCategory, rateBy, quantity, rate, comment);
                advanceFiltersUtil.FillGeneralInvoiceFields(location, customer, category, subCategory, rateBy, quantity, rate, comment);
                genInv.clickOnAddLineItem();
                genInv.clickOnSaveButton();
                logger.info("Invoice created for row: " + i + " with Customer: " + customer);
                
            }
            logger.info("Invoice Deitals Data aFetching From Excel Successfully verified");
            
            
        } catch (Exception e) {
            Assert.fail("Invoice Deitals Data aFetching From Excel test failed: " + e.getMessage());
        }
        logger.info("********* Ending TC004_verifyInvoiceDetailsGFetchingFromExcel **********");
    }
	
	
	@Test(priority = 10)
	public void validateInvoiceTableRowsAgainstExcel() throws Exception {
		logger.info("******** Starting TC004_validateInvoiceTableRowsAgainstExcel *******");
		
	    try {
	    	
	    	// Count rows from UI table
		    int uiRowCount = genInv.getTableRowCount();
		
		    // Count rows from Excel
		    String filePath = System.getProperty("user.dir") + "/testData/NewGenInv.xlsx";
		    ExcelUtility excelUtil = new ExcelUtility(filePath);
		    int excelRowCount = excelUtil.getRowCount("Sheet1");
		
		    System.out.println("UI Table Rows: " + uiRowCount);
		    System.out.println("Excel Rows: " + excelRowCount);
		
		    // Assert
		    Assert.assertEquals(uiRowCount, excelRowCount,  "Mismatch between UI Table rows and Excel rows!");
		  
		    logger.info("Invoice Table Rows Against Excel rows verified successfully");
	    }catch (Exception e) {
            Assert.fail("Invoice Table Rows Against Excel rows test failed: " + e.getMessage());
        }
	    logger.info("******** Ending TC004_validateInvoiceTableRowsAgainstExcel *******");
	}
	
	
	@Test (priority = 11)
	public void validateGeneralInvoiceCreationFromExcelData() {
		logger.info("******** Starting TC004_validateGeneralInvoiceCreationFromExcelData *******");
		
		try {
			
            genInv.clickOnSaveInvoiceHeader();

            Assert.assertTrue(genInv.validateSaveButtonDisplayed(), "Save button should be displayed");
            Assert.assertTrue(genInv.validateCancelButtonDisplayed(), "Cancel button should be displayed");

            genInv.clickOnSaveButton();
            logger.info("Clicked on Save button in Confirmation popup");
            
            genInv.validatePopupMessage("The invoice has been created successfully.");
            logger.info("The invoice has been created successfully popup displayed");
            

            logger.info("Save invoice header and General Invoice got created from Excel data - verified successfully");
		 } catch (Exception e) {
            Assert.fail("Save invoice header and General Invoice got created from Excel data validation test failed: " + e.getMessage());
        }
		logger.info("******** Ending TC004_validateGeneralInvoiceCreationFromExcelData *******");
	}

	
    	

   
  
    
}
