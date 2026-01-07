package pageObjects;

import java.awt.AWTException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import utilities.DatePickerUtility;

public class InvoiceInquiryPage extends BasePage{
	
	public  InvoiceInquiryPage(WebDriver driver) throws AWTException {
		super(driver);
		
	}
	
	//Locators
		@FindBy (xpath="//input[@placeholder='Search by Invoice, Type, Location, Amount, Item Number, PO Number, PO Suffix']")
		WebElement invoiceInquiryGlobalSearch;
		
		@FindBy (xpath="//label[contains(text(),'Location')]/following-sibling::div//input[@class='react-select__input']")
		WebElement invIqLocationFilter;
		
		@FindBy (xpath="//label[contains(text(),'Type')]/following-sibling::div//input[@class='react-select__input']")
		WebElement invIqTypeFilter;
		
		@FindBy (xpath="//label[contains(text(),'Customer')]/following-sibling::div//input[@class='react-select__input']")
		WebElement invIqCustomerFilter;
		
		@FindBy (xpath="//label[contains(text(),'Status')]/following-sibling::div//input[@class='react-select__input']")
		WebElement invIqStatusFilter;
		
		@FindBy (xpath="//label[contains(text(),'Rate By')]/following-sibling::div//input[@class='react-select__input']")
		WebElement invIqRateByFilter;
		
		@FindBy (xpath="//label[contains(text(),'Invoice Charge')]/following-sibling::div//input[@class='react-select__input']")
		WebElement invIqInvoiceChargeFilter;
		
	    
	    @FindBy (xpath="//span[contains(text(),'Invoices Inquiry')]")
		WebElement invoiceInquiryTab;
	    
	    @FindBy(xpath= "//h4[text()='Invoices Inquiry']")
	    WebElement invoiceInquiryHeaderText;
	    
	    @FindBy(xpath="//h4[@class='card-title' and text()='Invoices Inquiry List']")
	    WebElement invoiceInquiryListText;
	    
	    @FindBy(xpath="//button[.//span[contains(text(),'Filters')]]")
	    WebElement filtersText;
	    
	    @FindBy(xpath="//button[@data-testid='filterbtnTestId']")
	    WebElement collapseButton;
	    
	    @FindBy(xpath="//div[contains(@class,'collapse')]")
	    WebElement collapseDiv;
	    
	    @FindBy(xpath= "//button[@type='button' and text()='Clear']")
	    WebElement clearButton;
	    
	    @FindBy(xpath="//button[@type='submit' and text()='Apply']")
	    WebElement applyButton;
	    
	    @FindBy(xpath = "//table//tbody/tr[1]/td[1]")  
	    WebElement firstInvoiceNumber;
	    
	    @FindBy(xpath = "//table//tbody/tr[1]/td[2]/span")  
	    WebElement firstInvoiceType;
	    
	    @FindBy(xpath = "//table//tbody/tr[1]/td[3]/div")  
	    WebElement firstInvoiceLocationName;
	    
	    @FindBy(xpath = "//table//tbody/tr[1]/td[4]/div")  
	    WebElement firstInvoiceCustomerName;
	    
	    @FindBy(xpath ="//table//tbody/tr[1]/td[6]/span")
	    WebElement firstInvoiceTotalAmount;
	    
	    @FindBy(xpath = "//input[contains(@placeholder,'Search by Invoice')]") 
	    WebElement globalSearchBox;   
	    
	    //Table records validating
	    // --- Table Headers ---
	    @FindBy(xpath = "//table[@data-testid='tableRecordTestId']//thead//th")
	    private List<WebElement> thHeaders;

	    // Special case header (like "Invoice") inside <div>
	    @FindBy(xpath = "//table[@data-testid='tableRecordTestId']//thead//div[contains(@class,'align-items-center')]")
	    private List<WebElement> divHeaders;
	    
	    // Table rows (tbody > tr)
	    @FindBy(xpath = "//table[@data-testid='tableRecordTestId']//tbody//tr")
	    private List<WebElement> tableRows;

	    // --- Total Records ---
	    @FindBy(xpath = "//div[@data-testid='totalNoRecordsMsgTestId']")
	    WebElement totalRecordsElement;

	    // --- Records per Page Dropdown ---
	    @FindBy(xpath = "//select[@aria-labelledby='items-per-page-label']")
	    WebElement recordsPerPageDropdown;

	    // --- Pagination buttons ---
	    @FindBy(xpath = "//button[@data-testid='paginationStartTestId']")
	    WebElement firstPageButton;

	    @FindBy(xpath = "//button[@data-testid='paginationPrevPageTestId']")
	    WebElement prevPageButton;

	    @FindBy(xpath = "//button[@data-testid='paginationNextPageTestId']")
	    WebElement nextPageButton;

	    @FindBy(xpath = "//button[@data-testid='paginationEndTestId']")
	    WebElement lastPageButton;

	    
	  //Verification of General Invoice fields 
	    
	    //Click on Invoice Inquiry
	    public void clickOnInvoiceInquirytab() {
	    	click(invoiceInquiryTab);
	    }
	    
	    //Invoice Inquiry Header text validation
	    public String validateInvoiceInquiryHeaderText() {
	    	return getText(invoiceInquiryHeaderText);
	   }
	    
	    //Invoice Inquiry List text validation
	    public String validateInvoiceInquiryListText() {
	    	return getText(invoiceInquiryListText);
	   }
	    
	    //Filters text validation
	    public String validateFiltersText() {
	    	return getText(filtersText);
	    }
	    
	    public void clearGlobalSeacrhField() {
	    	clearOnElement(invoiceInquiryGlobalSearch);
	    }
	    
	    
	    //Search by Invoice Number
	    public void searchByInvoiceNumber() {
	    	wait.until(ExpectedConditions.elementToBeClickable(invoiceInquiryGlobalSearch));
	    	invoiceInquiryGlobalSearch.sendKeys("");
	    }
	    
	   
	    //Capture Generated Invoice Number
	    public String captureGeneratedInvoiceNumber() {
	        String invoiceNum = firstInvoiceNumber.getText().trim();
	        System.out.println("Generated Invoice Number: " + invoiceNum);
	        return invoiceNum;
	    }
	    
			    public void searchInvoice(String invoiceNum) throws InterruptedException {
			        globalSearchBox.clear();
			        globalSearchBox.sendKeys(invoiceNum);
			        globalSearchBox.sendKeys(Keys.ENTER);
			        Thread.sleep(2000);  // wait for results
			    }
		
			    public String getGlobalSearchedAttributeValue() {
			        return invoiceInquiryGlobalSearch.getAttribute("value").trim();
			    }
	    
	    //Capture First Invoice Type
	    public String captureGeneratedInvoiceType() {
	        String invoiceType = firstInvoiceType.getText().trim();
	        System.out.println("Generated Invoice Type: " + invoiceType);
	        return invoiceType;
	    }
	    
			    public void searchInvoiceType(String invoiceType) throws InterruptedException {
			        globalSearchBox.clear();
			        globalSearchBox.sendKeys(invoiceType);
			        globalSearchBox.sendKeys(Keys.ENTER);
			        Thread.sleep(2000);  // wait for results
			    }
		
			    public String getGlobalSearchedTextValue() {
			        return invoiceInquiryGlobalSearch.getText().trim();
			    }
	    
	  //Capture First Invoice Location Name
	    public String captureGeneratedInvoiceLocationName() {
	        String invoiceLocation = firstInvoiceLocationName.getText().trim();
	        System.out.println("Generated Invoice Location: " + invoiceLocation);
	        return invoiceLocation;
	    }
	    
			    public void searchInvoiceLocation(String invoiceLocation) throws InterruptedException {
			        globalSearchBox.clear();
			        globalSearchBox.sendKeys(invoiceLocation);
			        globalSearchBox.sendKeys(Keys.ENTER);
			        Thread.sleep(2000);  // wait for results
			    }
		
			    public String getSearchedInvoiceLocationName() {
			    	 return invoiceInquiryGlobalSearch.getText().trim();
			    }
	    
	    
	  	//Capture First Invoice Customer Name
	    public String captureGeneratedInvoiceCustomerName() {
	        String invoiceCustomer = firstInvoiceCustomerName.getText().trim();
	        System.out.println("Generated Invoice Location: " + invoiceCustomer);
	        
	        // ✅ Extract only the part before '(' e.g. FL50 from "FL50(Brook field)"
	        if (invoiceCustomer.contains("(")) {
	            invoiceCustomer = invoiceCustomer.split("\\(")[0].trim();
	        }
	        
	        return invoiceCustomer;
	    }
	    
			    public void searchInvoiceCustomer(String invoiceCustomer) throws InterruptedException {
			        globalSearchBox.clear();
			        globalSearchBox.sendKeys(invoiceCustomer);
			        globalSearchBox.sendKeys(Keys.ENTER);
			        Thread.sleep(2000);  // wait for results
			    }
		
			    public String getSearchedInvoiceCustomerName() {
			    	 return invoiceInquiryGlobalSearch.getText().trim();
			    }
	    
	    //Capture First Invoice Total Amount
	    public String captureGeneratedInvoiceTotalAmount() {
	        String invoiceTotalAmount = firstInvoiceTotalAmount.getText().trim();
	        System.out.println("Generated Invoice Total Amount (raw): " + invoiceTotalAmount);

	        // Remove everything except digits and dot
	        String numericAmount = invoiceTotalAmount.replaceAll("[^0-9.]", "").trim();
	        System.out.println("Generated Invoice Total Amount (numeric only): " + numericAmount);

	        return numericAmount;  // ✅ returns "0.00"
	    }
	    
	    public void searchInvoiceTotalAmount(String invoiceTotalAmount) throws InterruptedException {
	        globalSearchBox.clear();
	        globalSearchBox.sendKeys(invoiceTotalAmount);
	        globalSearchBox.sendKeys(Keys.ENTER);
	        Thread.sleep(2000);  // wait for results
	    }	   
	    
	 // --- Methods for Table ---
	    // To get headers name
	    public List<String> getTableHeaders() { 
	    		List<String> actualHeaders = new ArrayList<>();

	        for(WebElement th : thHeaders) {
	            actualHeaders.add(th.getText().trim());
	        }
	      
	        return actualHeaders;
	    }
	    
	    
	    	//to get row data
	    public List<String> getTableRowData(int rowIndex) {
	        if (rowIndex >= getRowCount()) {
	            throw new IllegalArgumentException("Invalid row index: " + rowIndex);
	        }
	        List<WebElement> cells = tableRows.get(rowIndex).findElements(By.tagName("td"));
	        List<String> rowData = new ArrayList<>();
	        for (WebElement cell : cells) {
	            rowData.add(cell.getText().trim());
	        }
	        return rowData;
	    }
	    
	    	//To get row count
	    public int getRowCount() {
	        return tableRows.size();
	    }

	    // --- Methods for Pagination ---
	    public int getTotalRecords() {
	        String text = totalRecordsElement.getText().trim(); 
	        return Integer.parseInt(text.split(" ")[0]);
	    }
	    
	    //Select record perpage 
	    public void selectRecordsPerPage(String value) {
	        new Select(recordsPerPageDropdown).selectByVisibleText(value);
	    }
	    
	 // ---------- Methods for Pagination ----------
	    
	    	//Click on FirstPage button
	    public void goToFirstPage() {
	        if (firstPageButton.isEnabled()) {
	        	clickOnButton(firstPageButton);
	        }
	    }
	    	
	    	//Click on PreviousPage button
	    public void goToPrevPage() {
	        if (prevPageButton.isEnabled()) {
	        	clickOnButton(prevPageButton);
	        }
	    }
	    	//Click on NextPage button
	    public void goToNextPage() {
	        if (nextPageButton.isEnabled()) {
	        	clickOnButton(nextPageButton);
	        }
	    }
	 		//Click on LastPage button
	    public void goToLastPage() {
	        if (lastPageButton.isEnabled()) {
	        	clickOnButton(lastPageButton);
	        }
	    }

	    public boolean isFirstPageButtonEnabled() { 
	    	return buttonIsEnabled(firstPageButton);
	    	}
	    
	    public boolean isFirstPageButtonDisabled() { 
	    	return buttonIsDisabled(firstPageButton);
	    	}
	    
	    public boolean isPrevPageButtonEnabled() { 
	    	return buttonIsEnabled(prevPageButton);
	    	}
	    
	    public boolean isPrevPageButtonDisabled() { 
	    	return buttonIsDisabled(prevPageButton);
	    	}
	    
	    public boolean isNextPageButtonEnabled() { 
	    	return buttonIsEnabled(nextPageButton);
	    	}
	    
	    public boolean isNextPageButtonDisabled() { 
	    	return buttonIsDisabled(nextPageButton);
	    	}
	    
	    public boolean isLastPageButtonEnabled() { 
	    	return buttonIsEnabled(lastPageButton);
	    	}
	    
	    public boolean isLastPageButtonDisabled() { 
	    	return buttonIsDisabled(lastPageButton);
	    	}
	
	  
	    
	   

}
