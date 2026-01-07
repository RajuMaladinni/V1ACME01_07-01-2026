
package utilities;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import pageObjects.BasePage;

public class AdanceFiltersAndGlobalFiltersUtility extends BasePage{
	
	
	
	public AdanceFiltersAndGlobalFiltersUtility(WebDriver driver) throws AWTException {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath="//label[contains(text(),'Location')]/following-sibling::div//input[@class='react-select__input']")
	WebElement LocationFilter;
	
	@FindBy (xpath="//label[contains(text(),'Type')]/following-sibling::div//input[@class='react-select__input']")
	WebElement TypeFilter;
	
	@FindBy (xpath="//label[contains(text(),'Customer')]/following-sibling::div//input[@class='react-select__input']")
	WebElement CustomerFilter;
	
	@FindBy(xpath="//div[contains(@class,'col-md-6')]//label[contains(text(),'Customer')]/following-sibling::div//input[@class='react-select__input']")
	WebElement copyRateByCustomerFilter;
	
	@FindBy (xpath="//label[contains(text(),'Status')]/following-sibling::div//input[@class='react-select__input']")
	WebElement StatusFilter;
	
	@FindBy (xpath="//label[contains(text(),'Rate By')]/following-sibling::div//input[@class='react-select__input']")
	WebElement RateByFilter;
	
	@FindBy (xpath="//label[contains(text(),'Invoice Charge')]/following-sibling::div//input[@class='react-select__input']")
	WebElement InvoiceChargeFilter;
	
	@FindBy (xpath="//label[text()='Category ']/following-sibling::div//input[@class='react-select__input']")
	WebElement CategoryFilter;
	
	@FindBy (xpath="//label[text()='Sub Category ']/following-sibling::div//input[@class='react-select__input']")
	WebElement SubCategoryFilter;
	
	@FindBy (xpath ="//input[@id='quantity_id']")
    WebElement quantityField;
    
    @FindBy (xpath = "//input[@id='rate_label']")
    WebElement rateField;
    
    @FindBy (xpath ="//textarea[@name='comment']")
    WebElement commentField;
	
	@FindBy(xpath= "//div[@class='react-datepicker__input-container']")
	WebElement datePicInputContainer;
	   
    @FindBy (xpath ="//input[@placeholder='MM/DD/YYYY - MM/DD/YYYY']")
    WebElement datePicker;	
    
    @FindBy(xpath= "//label[contains(text(),'Description')]/following-sibling::div//input[@class='react-select__input']")
    WebElement DescriptionFilter;
    
    @FindBy(xpath= "//label[contains(text(),'Charge Name')]/following-sibling::div//input[@class='react-select__input']")
    WebElement ChargeNameFilter;
    
    @FindBy(xpath= "//label[contains(text(),'Change UoM')]/following-sibling::div//input[@class='react-select__input']")
    WebElement ChangeUoMFilter;
    
    @FindBy(xpath="//label[contains(text(),'Role')]/following-sibling::div//input[@class='react-select__input']")
    WebElement RoleFilter;
    
    // Collapse Bar section elements
    
    @FindBy(xpath="//button[@data-testid='filterbtnTestId']")
    WebElement collapseButton;
    
    @FindBy(xpath="//div[contains(@class,'collapse')]")
    WebElement collapseDiv;
    
    @FindBy(xpath= "//button[@type='button' and text()='Clear']")
    WebElement clearButton;
    
    @FindBy(xpath="//button[@type='submit' and text()='Apply']")
    WebElement applyButton;
    
    @FindBy(xpath = "//input[contains(@placeholder,'Search by')]") 
    WebElement globalSearchBox;  
    
    @FindBy(xpath="//input[contains(@placeholder,'Search by Description')]")
    WebElement globalSearchByDescription;
    
    @FindBy(xpath="//input[contains(@placeholder,'Search by Location, Customer')]")
    WebElement globalSearchByLocationAndCustomer;
    
    @FindBy(xpath="//input[contains(@placeholder,'Search by Invoice Type')]")
    WebElement globalSearchByInvoiceType;
    
    @FindBy(xpath="//input[contains(@placeholder,'Search by Name, Email')]")
    WebElement globalSearchByNameAndEmail;
    
    //Reload page if not loaded properly
    public void reloadIfNotLoadedProperly() {
        refreshPage(this, CustomerFilter);
    }
    
   
    
 // Expand collapse section only if hidden
    public void expandCollapseSection() {
    	
        String collapseClass = collapseDiv.getAttribute("class");

        if (!collapseClass.contains("show")) {
            collapseButton.click();
            System.out.println("Collapse was hidden, clicked to expand.");
        } else {
            System.out.println("Collapse already expanded, no action needed.");
        }

        // ✅ Validation
        collapseClass = collapseDiv.getAttribute("class");
        if (collapseClass.contains("show")) {
            System.out.println("Collapse is now shown successfully.");
        } else {
            System.out.println("Collapse did not expand as expected.");
        }
    }

    // Collapse section only if shown
    public void hideCollapseSection() {
        String collapseClass = collapseDiv.getAttribute("class");

        if (collapseClass.contains("show")) {
        	click(collapseButton);
           // collapseButton.click();
            System.out.println("Collapse was visible, clicked to hide.");
        } else {
            System.out.println("Collapse already hidden, no action needed.");
        }

        // ✅ Validation
        collapseClass = collapseDiv.getAttribute("class");
        if (!collapseClass.contains("show")) {
            System.out.println("Collapse is now hidden successfully.");
        } else {
            System.out.println("Collapse did not collapse as expected.");
        }
    }
    
    
    //Validate all Advance filters are Enabled and displayed
    public boolean validateTypeFilterEnabled() {
    	 return fieldIsEnabled(TypeFilter);
    }
    
    public boolean validateLocationFilterEnabled() {
    	return fieldIsEnabled(LocationFilter);
    }
    
    public boolean validateCustomerFilterEnabled() {
    	return fieldIsEnabled(CustomerFilter);
    }
    
    public boolean validateStautsFilterEnabled() {
    	return fieldIsEnabled(StatusFilter);
    }
    
    //Date Picker Container enabled
    public boolean validateDatePickerContainerisEnabled() {
    	return fieldIsEnabled(datePicInputContainer);
	}
    
    //Valdiate date picked container is hidden
    public boolean validateDatePickerContainerisHidden() {
    	return fieldIsHidden(datePicInputContainer);
	}
    
    public boolean validateRateByFilterEnabled() {
    	return fieldIsEnabled(RateByFilter);
    }
    
    public boolean validateCustomerSetupDescriptionFilterEnabled() {
    	return fieldIsEnabled(DescriptionFilter);
    }
    
    public boolean validateCustomerSetupRateByFilterEnabled() {
    	return fieldIsEnabled(RateByFilter);
    }
    
    public boolean validateCustomerSetupChargeNameFilterEnabled() {
    	return fieldIsEnabled(ChargeNameFilter);
    }
    
    public boolean validateCustomerSetupChangeUOMFilterEnabled() {
    	return fieldIsEnabled(ChangeUoMFilter);
    }
    
    public boolean validateInvoiceChargeFilterEnabled() {
    	return fieldIsEnabled(InvoiceChargeFilter);
    }
    
    //Validate all Advance filters are Hidden 
    public boolean validateTypeFilterHidden() {
    	return fieldIsHidden(TypeFilter);
    }
    
    public boolean validateLocationFilterHidden() {
    	return fieldIsHidden(LocationFilter);
    }
    
    public boolean validateCustomerFilterHidden() {
    	return fieldIsHidden(CustomerFilter);
    }
    
    public boolean validateStautsFilterHidden() {
    	return fieldIsHidden(StatusFilter);
    }
    
    public boolean validateDateFilterHidden() {
    	return fieldIsHidden(datePicInputContainer);
    }
    
    public boolean validateRateByFilterHidden() {
    	return fieldIsHidden(RateByFilter);
    }
    
    public boolean validateInvoiceChargeFilterHidden() {
    	return fieldIsHidden(InvoiceChargeFilter);
    }
    
    public boolean validateCustomerSetupDescriptionFilterHidden() {
    	return fieldIsHidden(DescriptionFilter);
    }
    
    public boolean validateCustomerSetupRateByFilterHidden() {
    	return fieldIsHidden(RateByFilter);
    }
    
    public boolean validateCustomerSetupChargeNameFilterHidden() {
    	return fieldIsHidden(ChargeNameFilter);
    }
    
    public boolean validateCustomerSetupChangeUOMFilterHidden() {
    	return fieldIsHidden(ChangeUoMFilter);
    }
    
    //Validate Clear button disabled
    public boolean validateClearButtonDisabled() {
    	return buttonIsDisabled(clearButton);
    }
    
    //Validate Apply button disabled
    public boolean validateApplyButtonDisabled() {
    	return buttonIsDisabled(applyButton);
    }
    
    //Validate Clear button disabled
    public boolean validateClearButtonEnabled() {
    	return buttonIsEnabled(clearButton);
    }
    
    //Validate Apply button disabled
    public boolean validateApplyButtonEnabled() {
    	return buttonIsEnabled(applyButton);
    }
    
    //Click on clear button
    public void clickOnClearButton() {
    	clickOnButton(clearButton);
    	
    }
    
   //Click On Apply button 
    public void clickOnApplyButton() {
    	clickOnButton(applyButton);
    }
    
    public boolean validateApplyButtonHidden() {
    	return fieldIsHidden(applyButton);
    }
    
    public boolean validateClearButtonHidden() {
    	return fieldIsHidden(clearButton);
    }
    
    public boolean validateApplyButtonShown() {
    	return fieldIsDisabled(applyButton);
    }
    
    public boolean validateClearButtonShown() {
    	return fieldIsDisabled(clearButton);
    }
    
    public void waitForRecordsToBeLoadInTable() {
    	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
    		    By.xpath("//table//td")));
    }
    
	public void waitForFristRecordToBeLoadInTable() {
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//table//tr[1]//td[1]")));
	}
    
    public void waitForTableHeadRecordToBeLoadInCustomerSetupTable() {
    	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
    		    By.xpath("//table//th[1]")));
    }
    
    public void waitForRecordsToBeLoadInCustomerSetupTable() {
    	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
    		    By.xpath("//table//td[1]/span")));
    }
    
    
    
    //Global Search field in Work Center and Invoice Inquiry
    public void globalSearchField() {
    	wait.until(ExpectedConditions.elementToBeClickable(globalSearchBox));
    	globalSearchBox.sendKeys("");
    }
    
    
    // Fill	Advance filters in Work Center Invoice and Invoice Inquiry pages
    public void FillGeneralInvoiceFields(String location, String customer,String category, String subcategory, 
    		String rateBy, String quantity, String rate, String comment) throws InterruptedException {
    	
		WebElement[] fields = {LocationFilter, CustomerFilter, CategoryFilter ,SubCategoryFilter, RateByFilter };

		String[] values = {  location, customer, category ,subcategory, rateBy};

		for (int i = 0; i < fields.length; i++) {
			if (values[i] != null && !values[i].trim().isEmpty()) {
				
				selectDropdownValue(fields[i], values[i]);
				}
		}
		
		quantityField.sendKeys(quantity);
		rateField.sendKeys(rate);
		commentField.sendKeys(comment);
		
		System.out.println("✅ In General Invoice tab all Required fields are filled successfully.");
	}
    
    
    
    // Fill	Advance filters in Work Center Invoice and Invoice Inquiry pages
    public void FillAdvanceFilters(String type, String location, String customer, String status, String rateBy, String invoiceCharge) throws InterruptedException {
		WebElement[] fields = {TypeFilter, LocationFilter, CustomerFilter, StatusFilter, RateByFilter, InvoiceChargeFilter };

		String[] values = { type, location, customer, status, rateBy, invoiceCharge };

		for (int i = 0; i < fields.length; i++) {
			if (values[i] != null && !values[i].trim().isEmpty()) {
				
				selectDropdownValue(fields[i], values[i]);
				}
		}
		System.out.println("✅ All Advance Filters filled successfully.");
	}
    
   
    // Fill Advance filters in Customer Setup page
    public void FillAdvanceFiltersInCustomerSetup(String Location, String Customer, String Status) throws InterruptedException {
		WebElement[] fields = {LocationFilter, CustomerFilter, StatusFilter };

		String[] values = { Location, Customer, Status };

		for (int i = 0; i < fields.length; i++) {
			selectDropdownValue(fields[i], values[i]);
				}
			}
    
    // Fill Advance filters in Customer Setup page
    public void FillAdvanceFiltersInCustomerSetupList(String Description, String RateBy, String ChargeName, String ChangeUoM) throws InterruptedException {
		WebElement[] fields = {
				DescriptionFilter, RateByFilter, ChargeNameFilter,ChangeUoMFilter };

		String[] values = { Description, RateBy, ChargeName, ChangeUoM };

		for (int i = 0; i < fields.length; i++) {
			selectDropdownValue(fields[i], values[i]);
				}
			}
    
    // Fill Advance filters in Customer Setup page
    public void FillAdvanceFiltersInCustomerSetupListUsingDescription(String Description) throws InterruptedException {
		WebElement[] fields = { DescriptionFilter };

		String[] values = { Description};

		for (int i = 0; i < fields.length; i++) {
			selectDropdownValue(fields[i], values[i]);
				}
			}
    
 // Fill Advance filters in Customer Setup page
    public void FillAdvanceFiltersInInvoiceActivityListUsingType(String Type) throws InterruptedException {
		WebElement[] fields = { TypeFilter };

		String[] values = {Type};

		for (int i = 0; i < fields.length; i++) {
			selectDropdownValue(fields[i], values[i]);
				}
			}
    
 // Fill Advance filters in Customer Setup page
    public void fillCustomerFilter(String Customer) throws InterruptedException {
		WebElement[] fields = { CustomerFilter };

		String[] values = {Customer};

		for (int i = 0; i < fields.length; i++) {
			selectDropdownValue(fields[i], values[i]);
				}
			}
    
 // Fill Advance filters in Customer Setup page
    public void fillCopyRateByFilter(String Location, String Customer) throws InterruptedException {
		WebElement[] fields = { LocationFilter, copyRateByCustomerFilter };

		String[] values = {Location, Customer};

		for (int i = 0; i < fields.length; i++) {
			selectDropdownValue(fields[i], values[i]);
				}
			}

}
