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

public class WorkCenter extends BasePage {
	public WorkCenter(WebDriver driver) throws AWTException {
		super(driver);
	}

	// Locators
	@FindBy(xpath = "//input[@placeholder='Search by Invoice, Type, Location, Amount, Item Number, PO Number, PO Suffix']")
	WebElement workCenterGlobalSearch;

	@FindBy(xpath = "//label[contains(text(),'Location')]/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement wcLocationFilter;

	@FindBy(xpath = "//label[contains(text(),'Type')]/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement wcTypeFilter;

	@FindBy(xpath = "//label[contains(text(),'Customer')]/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement wcCustomerFilter;

	@FindBy(xpath = "//label[contains(text(),'Status')]/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement wcStatusFilter;

	@FindBy(xpath = "//label[contains(text(),'Rate By')]/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement wcRateByFilter;

	@FindBy(xpath = "//label[contains(text(),'Invoice Charge')]/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement wcInvoiceChargeFilter;

	@FindBy(xpath = "//div[@class='react-datepicker__input-container']")
	WebElement datePicInputContainer;

	@FindBy(xpath = "//input[@placeholder='MM/DD/YYYY - MM/DD/YYYY']")
	WebElement genInvdatePicker;

	@FindBy(xpath = "//button[@aria-label='Previous Month']")
	WebElement previousMonthButton;

	@FindBy(xpath = "//button[@aria-label='Next Month']")
	WebElement nextMonthButton;

	@FindBy(xpath = "//div[@class='react-datepicker__current-month react-datepicker__current-month--hasYearDropdown']")
	WebElement currentMonthYear;

	@FindBy(xpath = "//span[@class='react-datepicker__year-read-view--selected-year']")
	WebElement currentYear;

	@FindBy(xpath = "//span[contains(text(),'Work Center')]")
	WebElement workCenterTab;

	@FindBy(xpath = "//h4[text()='Work Center']")
	WebElement workCenterHeaderText;

	@FindBy(xpath = "//h4[@class='card-title' and text()='Work Center List']")
	WebElement workCenterListText;

	@FindBy(xpath = "//button[.//span[contains(text(),'Filters')]]")
	WebElement filtersText;

	@FindBy(xpath = "//button[@data-testid='filterbtnTestId']")
	WebElement collapseButton;

	@FindBy(xpath = "//div[contains(@class,'collapse')]")
	WebElement collapseDiv;

	@FindBy(xpath = "//button[@type='button' and text()='Clear']")
	WebElement clearButton;

	@FindBy(xpath = "//button[@type='submit' and text()='Apply']")
	WebElement applyButton;

	@FindBy(xpath = "//table//tbody/tr[1]/td[1]")
	WebElement firstInvoiceNumber;

	@FindBy(xpath = "//table//tbody/tr[1]/td[2]/span")
	WebElement firstInvoiceType;

	@FindBy(xpath = "//table//tbody/tr[1]/td[3]/div")
	WebElement firstInvoiceLocationName;

	@FindBy(xpath = "//table//tbody/tr[1]/td[4]/div")
	WebElement firstInvoiceCustomerName;

	@FindBy(xpath = "//table//tbody/tr[1]/td[6]/span")
	WebElement firstInvoiceTotalAmount;

	@FindBy(xpath = "//input[contains(@placeholder,'Search by Invoice')]")
	WebElement globalSearchBox;

	// First search result row invoice number
	@FindBy(xpath = "//div[@class='table-responsive']//table//tbody/tr[1]/td[1]")
	WebElement searchResultInvoiceNumber;

	// Table records validating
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

	// Verification of General Invoice fields

	// Click on Work Center Tab
	public void clickOnWorkCenterTab() {
		wait.until(ExpectedConditions.elementToBeClickable(workCenterTab));
		workCenterTab.click();
	}

	// Work Center text validation
	public String validateWorkCenterHeaderText() {
		return workCenterHeaderText.getText();
	}

	// Work Center text validation
	public String validateWorkCenterListText() {
		return workCenterListText.getText();
	}

	// Filters text validation
	public String validateFiltersText() {
		return filtersText.getText();
	}
	
	
	
	
	
	

}
