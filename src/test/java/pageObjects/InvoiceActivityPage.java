package pageObjects;

import java.awt.AWTException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InvoiceActivityPage extends BasePage {
	
	

	public InvoiceActivityPage(WebDriver driver) throws AWTException {
		super(driver);
	}
	
	@FindBy(xpath = "//span[contains(text(),'Invoice Activity')]")
	WebElement invoiceActivityTab;
	
	@FindBy(xpath="//label[@id='date_label']")
	WebElement pullDateLabel;
	
	@FindBy(xpath="//label[@id='type_label']")
	WebElement typeLabel;
	
	
	@FindBy(xpath="//h4[text()='Invoice Activity List']")
	public WebElement invoiceActivityListTitle;
	
	@FindBy(xpath = "//div[@class='card-subtitle']")
	WebElement overviewOfWebElementText;
	
	@FindBy(xpath = "//td//button[@type='button']")
	WebElement viewInvoiceDetailsActionButton;
	
	@FindBy(xpath="//h5[@class='modal-title']")
	WebElement invoiceDetailsPullIDTitle;
	
	@FindBy(xpath="//h5[@class='modal-title']/..//*[name()='svg' and ./*[name()='line']]")
	WebElement invoiceDetailsPopUpCrossButton;
	
	@FindBy(xpath="//button[@class='bg-white text-black border-0 btn btn-secondary btn-sm']")
	WebElement expandOrHideInvoiceDetailsButton;
	
	@FindBy(xpath="//button[contains(@class,'btn-link') and contains(@title,'View')]")
	WebElement viewInWorkCenterActionButton;
	
	@FindBy(xpath="//div[@class='modal-content']//table//thead//th")
	List<WebElement> invoiceDetailsTableHeader;
	
	@FindBy(xpath="//div[@class='modal-content']//table//tbody//tr")
	List<WebElement> invoiceDetailsTableFirstRow;
	
	@FindBy(xpath="//div[@class='nested-table undefined']//thead//th")
	List<WebElement> invoiceTableHeader;
	
	@FindBy(xpath ="//div[@class='nested-table undefined']//table//tbody//tr")
	List<WebElement> invoiceTableFirstRow;
	
	@FindBy(xpath="//table//tr[1]//td[4]//span")
	WebElement dateTimeCell;
	
	
	public void clickOnInvoiceActivityTab() {
		click(invoiceActivityTab);
	}
	
	public String getPullDateLabelText() {
		return getText(pullDateLabel);
	}
	
	public String getTypeLabelText() {
		return getText(typeLabel);
	}
	
	
	public void clickOnInvoiceHeaderCrossButton() {	
		click(invoiceDetailsPopUpCrossButton);
	}
	
	public String getInvoiceActivityListTitle() {
		return getText(invoiceActivityListTitle);
	}
	
	public String getOverviewOfWebElementText() {
		return getText(overviewOfWebElementText);
	}
	
	public void clickOnViewInvoiceDetialsActionButton() {
		click(viewInvoiceDetailsActionButton);
	}
	
	public String getInvoiceDetailsPullIDTitleText() {
		wait.until(ExpectedConditions.visibilityOf(invoiceDetailsPullIDTitle));
		return getText(invoiceDetailsPullIDTitle);
	}
	
	public void clickOnExpandOrHideInvoiceDetailsButton() {
		click(expandOrHideInvoiceDetailsButton);
	}
	
	public void clickOnViewActionButtonNavigatesToWorkCenter() {
		click(viewInWorkCenterActionButton);
	}
	
	public String getDateOnly() {
	    // Get full text like "09/01/2025 12:05 AM"
	    String fullDateTime = dateTimeCell.getText().trim();
	    
	    // Split to get only the date part
	    String dateOnly = fullDateTime.split(" ")[0];
	    
	    return dateOnly;
	}
	
	// --- Methods for Table ---
		// To get headers name
		public List<String> getInvoiceDetailsTableHeaders() {
			List<String> actualHeaders = new ArrayList<>();

			for (WebElement th : invoiceDetailsTableHeader) {
				actualHeaders.add(th.getText().trim());
			}

			return actualHeaders;
		}
		
		// To get headers name
			public List<String> getInvoiceTable() {
				List<String> actualHeaders = new ArrayList<>();

				for (WebElement th : invoiceTableHeader) {
					actualHeaders.add(th.getText().trim());
				}

				return actualHeaders;
			}

		// to get row data
		public List<String> getTableRowDataOfInvoiceDetails(int rowIndex) {
			if (rowIndex >= getRowCountInvoiceDetails()) {
				throw new IllegalArgumentException("Invalid row index: " + rowIndex);
			}
			List<WebElement> cells = invoiceDetailsTableFirstRow.get(rowIndex).findElements(By.tagName("td"));
			List<String> rowData = new ArrayList<>();
			for (WebElement cell : cells) {
				rowData.add(cell.getText().trim());
			}
			return rowData;
		}
		

		// to get row data
		public List<String> getTableRowDataOfInvoice(int rowIndex) {
			if (rowIndex >= getRowCountInvoice()) {
				throw new IllegalArgumentException("Invalid row index: " + rowIndex);
			}
			List<WebElement> cells = invoiceTableFirstRow.get(rowIndex).findElements(By.tagName("td"));
			List<String> rowData = new ArrayList<>();
			for (WebElement cell : cells) {
				rowData.add(cell.getText().trim());
			}
			return rowData;
		}
		
		// ✅ Get invoice number from the first column of the specified row
		public String getInvoiceNumberFromRow(int rowIndex) {
		    List<String> rowData = getTableRowDataOfInvoice(rowIndex);
		    if (rowData.isEmpty()) {
		        System.out.println("⚠️ No data found in row index: " + rowIndex);
		        return null;
		    }
		    return rowData.get(0); // Invoice number is in column 1 (index 0)
		}


		// To get row count
		public int getRowCountInvoiceDetails() {
			 try {
			        return invoiceDetailsTableFirstRow.size();
			    } catch (Exception e) {
			        System.out.println("⚠️ No table rows found: " + e.getMessage());
			        return 0;
			    }
		}
		
		// To get row count
				public int getRowCountInvoice() {
					 try {
					        return invoiceTableFirstRow.size();
					    } catch (Exception e) {
					        System.out.println("⚠️ No table rows found: " + e.getMessage());
					        return 0;
					    }
				}
	

}
