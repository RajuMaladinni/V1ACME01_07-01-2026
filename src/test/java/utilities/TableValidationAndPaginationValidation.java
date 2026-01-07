package utilities;



import java.awt.AWTException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import pageObjects.BasePage;

public class TableValidationAndPaginationValidation extends BasePage {

	public TableValidationAndPaginationValidation(WebDriver driver) throws AWTException {
		super(driver);

		// TODO Auto-generated constructor stub
	}

	// Table records validating
	// --- Table Headers ---
	@FindBy(xpath = "//table[@data-testid='tableRecordTestId']//thead//th")
	private List<WebElement> thHeaders;
	
	@FindBy(xpath = "//div[@class='modal-body']//table[@data-testid='tableRecordTestId']//thead//th")
	private List<WebElement> thHeadersPopup;

	// Special case header (like "Invoice") inside <div>
	@FindBy(xpath = "//table[@data-testid='tableRecordTestId']//thead//div[contains(@class,'align-items-center')]")
	private List<WebElement> divHeaders;

	// Table rows (tbody > tr)
	@FindBy(xpath = "//table[@data-testid='tableRecordTestId']//tbody//tr")
	private List<WebElement> tableRows;
	
	@FindBy(xpath="//table//thead//th")
	List<WebElement> invoiceTypeTableHeaders;
	
	@FindBy(xpath="//table//tbody//tr")
	List<WebElement> invoiceTypeTableRows;

	@FindBy(xpath = "//table//tbody/tr[1]/td[1]")
	WebElement firstInvoiceNumber;

	@FindBy(xpath = "//table//tbody/tr[1]/td[2]/span")
	WebElement firstInvoiceType;

	@FindBy(xpath = "//table//tbody/tr[1]/td[3]/div")
	WebElement firstInvoiceLocationName;

	@FindBy(xpath = "//table//tbody/tr[1]/td[4]/div")
	WebElement firstInvoiceCustomerName;

	@FindBy(xpath = "//table//tbody/tr[1]/td[5]/span")
	WebElement firstInvoiceCreatedDate;

	@FindBy(xpath = "//table//tbody/tr[1]/td[6]/span")
	WebElement firstInvoiceTotalAmount;

	@FindBy(xpath = "//table//tbody/tr[1]/td[7]/span")
	WebElement firstInvoiceMethod;

	@FindBy(xpath = "//table//tbody/tr[1]/td[8]//span")
	WebElement firstInvoiceStatus;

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

	@FindBy(xpath = "//div[@class='modal-body']//button[@aria-label='single-next-page']")
	WebElement nextButton;

	@FindBy(xpath = "//button[@data-testid='paginationEndTestId']")
	WebElement lastPageButton;

	// Click on Button
	public void clickOnButton(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		if (element.isEnabled()) {
			actions.click(element).click().build().perform();
		}
	}

	// Reload page if not loaded properly
	public void reloadIfNotLoadedProperly() {
		refreshPage(this, firstInvoiceNumber);
	}

	// --- Methods for Table ---
	// To get headers name
	public List<String> getTableHeaders() {
		List<String> actualHeaders = new ArrayList<>();

		for (WebElement th : thHeaders) {
			actualHeaders.add(th.getText().trim());
		}

		return actualHeaders;
	}
	
	
	// --- Methods for Table ---
		// To get headers name
		public List<String> getInvoiceTypeTableHeaders() {
			List<String> actualHeaders = new ArrayList<>();

			for (WebElement th : invoiceTypeTableHeaders) {
				actualHeaders.add(th.getText().trim());
			}

			return actualHeaders;
		}
	
	// To get headers name
		public List<String> getTableHeadersPopup() {
			List<String> actualHeaders = new ArrayList<>();

			for (WebElement th : thHeadersPopup) {
				actualHeaders.add(th.getText().trim());
			}

			return actualHeaders;
		}

	// to get row data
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

	// To get row count
	public int getRowCount() {
		 try {
		        return tableRows.size();
		    } catch (Exception e) {
		        System.out.println("⚠️ No table rows found: " + e.getMessage());
		        return 0;
		    }
	}
	
	
	// to get row data
		public List<String> getTableRowDataInvoiceTypeTable(int rowIndex) {
			if (rowIndex >= getRowCount()) {
				throw new IllegalArgumentException("Invalid row index: " + rowIndex);
			}
			List<WebElement> cells = invoiceTypeTableRows.get(rowIndex).findElements(By.tagName("td"));
			List<String> rowData = new ArrayList<>();
			for (WebElement cell : cells) {
				rowData.add(cell.getText().trim());
			}
			return rowData;
		}

	// Invoice Type To get row count
	public int getRowCountOfInvoiceTypeTable() {
		 try {
		        return invoiceTypeTableRows.size();
		    } catch (Exception e) {
		        System.out.println("⚠️ No table rows found: " + e.getMessage());
		        return 0;
		    }
	}

	// ✅ Print and validate all Table rows
	public void printAndValidateRowData(String expectedCategory, String expectedSubCategory, String expectedUOM,
			String expectedQty, String expectedRate, String expectedCharge) {

		if (tableRows.size() == 0) {
			System.out.println("❌ No rows found in invoice table!");
			return;
		}

		int rowNum = 1;
		for (WebElement row : tableRows) {
			List<WebElement> cells = row.findElements(By.tagName("td"));

			// Print row data
			System.out.print("Row " + rowNum + " -> ");
			for (WebElement cell : cells) {
				System.out.print(cell.getText().trim() + " | ");
			}
			System.out.println();

			// ✅ Validation
			if (cells.get(0).getText().trim().equalsIgnoreCase(expectedCategory)
					&& cells.get(1).getText().trim().equalsIgnoreCase(expectedSubCategory)
					&& cells.get(2).getText().trim().equalsIgnoreCase(expectedUOM)
					&& cells.get(3).getText().trim().equalsIgnoreCase(expectedQty)
					&& cells.get(4).getText().trim().equalsIgnoreCase(expectedRate)
					&& cells.get(5).getText().trim().equalsIgnoreCase(expectedCharge)) {
				System.out.println("✅ Row " + rowNum + " data is correct");
			} else {
				System.out.println("❌ Row " + rowNum + " data mismatch");
			}

			rowNum++;
		}
	}

	// ✅ Print and validate all Table rows
	public void printAndValidateRowDataFromCustomerAuditLogs(String expectedUserName, String expectedDateAndTime,
			String expectedComment) {
		

		if (tableRows.size() == 0) {
			System.out.println("❌ No rows found in invoice table!");
			return;
		}

		int rowNum = 1;
		for (WebElement row : tableRows) {
			List<WebElement> cells = row.findElements(By.tagName("td"));

			// Print row data
			System.out.print("Row " + rowNum + " -> ");
			for (WebElement cell : cells) {
				System.out.print(cell.getText().trim() + " | ");
			}
			System.out.println();

			// ✅ Validation
			if (cells.get(0).getText().trim().equalsIgnoreCase(expectedUserName)
					&& cells.get(1).getText().trim().equalsIgnoreCase(expectedDateAndTime)
					&& cells.get(2).getText().trim().equalsIgnoreCase(expectedComment)) {
				System.out.println("✅ Row " + rowNum + " data is correct");
			} else {
				System.out.println("❌ Row " + rowNum + " data mismatch");
			}

			rowNum++;
		}
	}
	
	
	// ✅ Fetch row data as {HeaderName : Value} → Map
	public Map<String, String> getRowDataAsMap(int rowIndex) {
	    Map<String, String> rowMap = new LinkedHashMap<>();
	    List<String> headers = getTableHeadersPopup();

	    if (rowIndex >= getRowCount()) {
	        throw new IllegalArgumentException("Invalid row index: " + rowIndex);
	    }

	    List<WebElement> cells = tableRows.get(rowIndex).findElements(By.tagName("td"));
	    for (int i = 0; i < Math.min(headers.size(), cells.size()); i++) {
	        rowMap.put(headers.get(i), cells.get(i).getText().trim());
	    }

	    System.out.println("🧾 Row " + (rowIndex + 1) + " Data: " + rowMap);
	    return rowMap;
	}
	
	/*
	
	// ✅ Validate dynamic Audit Log row by expected values (by header names)
	public boolean validateAuditLogRecord(String expectedUserName, String expectedDateAndTime, String expectedComment) {
	    boolean matchFound = false;

	    if (tableRows.isEmpty()) {
	        System.out.println("❌ No rows found in Audit Logs table!");
	        return false;
	    }

	    for (int i = 1; i < getRowCount(); i++) {
	        Map<String, String> rowData = getRowDataAsMap(i);

	        // Dynamic lookup by column name
	        String userName = rowData.getOrDefault("User Name", "");
	        String dateTime = rowData.getOrDefault("DateAndTime", ""); // optional
	       // String action = rowData.getOrDefault("Action", "");
	        String comment = rowData.getOrDefault("Comment", "");
	        

	        System.out.println("🔎 Checking Row " + (i + 1) + ": " + rowData);

	        // Flexible partial match for comment
	        if (userName.equalsIgnoreCase(expectedUserName)
	                && dateTime.equalsIgnoreCase(expectedDateAndTime)
	                && comment.toLowerCase().contains(expectedComment.toLowerCase())) {
	            System.out.println("✅ Match found at Row " + (i + 1) + ": [User=" + userName + ", Action=" + dateTime + "]");
	            matchFound = true;
	            break;
	        }
	    }

	    if (!matchFound) {
	        System.out.println("❌ No matching record found for [User=" + expectedUserName +
	                ", Action=" + expectedDateAndTime + ", Comment~=" + expectedComment + "]");
	    }

	    return matchFound;
	}
	
	
	// ✅ Validate Latest Audit Log row by expected values
	public boolean validateLatestAuditLog(String expectedUser, String expectedDate, String expectedCommentPart) {
	    try {
	        wait.until(ExpectedConditions.visibilityOfAllElements(tableRows));

	        if (tableRows.isEmpty()) {
	            System.out.println("❌ No audit log records found!");
	            return false;
	        }

	        // 🟢 Take only the latest (first/top) row
	        WebElement latestRow = tableRows.get(1);

	        List<WebElement> cells = latestRow.findElements(By.tagName("td"));
	        if (cells.size() < 3) {
	            System.out.println("⚠️ Row doesn't contain enough columns to validate");
	            return false;
	        }

	        String actualUser = cells.get(0).getText().trim();
	        String actualDate = cells.get(1).getText().trim();
	        String actualComment = cells.get(2).getText().trim();

	        System.out.println("🧾 Latest Row Data → User: " + actualUser + 
	                           " | Date: " + actualDate + 
	                           " | Comment: " + actualComment);

	        boolean userMatch = actualUser.equalsIgnoreCase(expectedUser);
	        boolean dateMatch = actualDate.contains(expectedDate);
	        boolean commentMatch = actualComment.toLowerCase().contains(expectedCommentPart.toLowerCase());

	        if (userMatch && dateMatch && commentMatch) {
	            System.out.println("✅ Latest Audit Log validated successfully!");
	            return true;
	        } else {
	            System.out.println("❌ Validation failed for latest row → " +
	                    "Expected [User=" + expectedUser + ", Date~=" + expectedDate + ", Comment~=" + expectedCommentPart + "]" +
	                    " but found [User=" + actualUser + ", Date=" + actualDate + ", Comment=" + actualComment + "]");
	            return false;
	        }

	    } catch (Exception e) {
	        System.out.println("⚠️ Error while validating latest audit log: " + e.getMessage());
	        return false;
	    }
	}

	*/
	
	
	
	// ✅ Validate Latest Audit Log row by expected values (improved version)
	
	public boolean validateLatestAuditLog(String expectedUser, String expectedCommentPart) {
	    try {
	        // 👉 Format today's date like "2025-10-31"
	        String todayDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
	        System.out.println("📅 Today's Date for Validation → " + todayDate);

	        By rowsLocator = By.xpath("//h4[text()='Audit Log']/../../..//div[@class=\"table-responsive\"]/table//tbody//tr[1]");
	        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(rowsLocator));

	        List<WebElement> rows = driver.findElements(rowsLocator);
	        if (rows.isEmpty()) {
	            System.out.println("❌ No audit log records found!");
	            return false;
	        }

	        // ✅ Always read latest (top) row
	        WebElement latestRow = rows.get(0);
	        List<WebElement> cells = latestRow.findElements(By.tagName("td"));

	        if (cells.size() < 3) {
	            System.out.println("⚠️ Not enough columns in latest row");
	            return false;
	        }

	        String actualUser = cells.get(0).getText().trim();
	        String actualDate = cells.get(1).getText().trim();
	        String actualComment = cells.get(2).getText().trim();

	        System.out.println("🧾 Latest Row → User: " + actualUser +
	                           " | Date: " + actualDate +
	                           " | Comment: " + actualComment);

	        boolean userMatch = actualUser.equalsIgnoreCase(expectedUser);
	        boolean dateMatch = actualDate.contains(todayDate);
	        boolean commentMatch = actualComment.toLowerCase().contains(expectedCommentPart.toLowerCase());

	        if (userMatch && dateMatch && commentMatch) {
	            System.out.println("✅ Audit Log validated successfully for today's date!");
	            return true;
	        } else {
	            System.out.println("❌ Validation failed → Expected [User=" + expectedUser +
	                    ", Date~=" + todayDate + ", Comment~=" + expectedCommentPart + "] but found → " +
	                    "[User=" + actualUser + ", Date=" + actualDate + ", Comment=" + actualComment + "]");
	            return false;
	        }

	    } catch (Exception e) {
	        System.out.println("⚠️ Error while validating audit log: " + e.getMessage());
	        return false;
	    }
	}

	

	// Method: count total rows across all pages
	public int getTableRowCount() {
		int totalRecords = 0;

		while (true) {
			List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElements(tableRows));
			totalRecords += rows.size();

			// If no more pages, exit
			if (nextButton.getAttribute("disabled") != null) {
				break;
			}
			nextButton.click();
			wait.until(ExpectedConditions.stalenessOf(rows.get(0))); // wait until next page loads
		}
		System.out.println("📊 Total records across pages: " + totalRecords);
		return totalRecords;
	}

	// --- Methods for Pagination ---
	public int getTotalRecords() {
		String text = totalRecordsElement.getText().trim();
		return Integer.parseInt(text.split(" ")[0]);
	}
	
	// Fetch total records shown on UI
	public int getTotalRecordsFromUI() {
	    try {
	        String text = totalRecordsElement.getText().trim();
	        String num = text.replaceAll("[^0-9]", "");
	        return Integer.parseInt(num);
	    } catch (Exception e) {
	        System.out.println("⚠️ Could not parse total record count: " + e.getMessage());
	        return 0;
	    }
	}

	// Select or change "Records Per Page"
	public void selectRecordsPerPage(String value) {
		try {
			new Select(recordsPerPageDropdown).selectByVisibleText(value);
			 System.out.println("🔄 Records per page changed to: " + value);
		} catch (Exception e) {
			System.out.println("⚠️ Failed to select records per page: " + e.getMessage());
		}
	}

	// ---------- Methods for Pagination ----------

	// Click on FirstPage button
	public void goToFirstPage() {
		if (firstPageButton.isEnabled()) {
			clickOnButton(firstPageButton);
		}
	}

	// Click on PreviousPage button
	public void goToPrevPage() {
		if (prevPageButton.isEnabled()) {
			clickOnButton(prevPageButton);
		}
	}

	// Click on NextPage button
	public void goToNextPage() {
		if (nextPageButton.isEnabled()) {
			clickOnButton(nextPageButton);
		}
	}

	// Click on LastPage button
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
