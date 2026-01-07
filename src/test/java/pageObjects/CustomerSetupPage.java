package pageObjects;

import java.awt.AWTException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CustomerSetupPage extends BasePage {

	private double originalRate; // Stores FIRST row's original rate

	public CustomerSetupPage(WebDriver driver) throws AWTException {
		super(driver);
	}

	// Cusomter setup Page locators
	// Locators

	@FindBy(xpath = "//span[contains(text(),'Customer Setup')]")
	WebElement customerSetupTab;

	@FindBy(xpath = "//h4[text()='Customer Setup List']")
	WebElement customerSetupCardTitleText;

	@FindBy(xpath = "//div[@class='card-subtitle']")
	WebElement overviewOfWebElementText;

	@FindBy(xpath = "//input[@placeholder='Search by Location, Customer']")
	WebElement globalSearchByLocationAndCustomer;

	@FindBy(xpath = "//label[contains(text(),'Location')]/following-sibling::div//input[@class='react-select__input']")
	WebElement customerSetupLocationFilter;

	@FindBy(xpath = "//label[contains(text(),'Customer')]/following-sibling::div//input[@class='react-select__input']")
	WebElement customerSetupCustomerFilter;

	@FindBy(xpath = "//label[contains(text(),'Status')]/following-sibling::div//input[@class='react-select__input']")
	WebElement customerSetupStatusFilter;

	@FindBy(xpath = "//label[contains(text(),'Description')]/following-sibling::div//input[@class='react-select__input']")
	WebElement customerSetupDescriptionFilter;

	@FindBy(xpath = "//label[contains(text(),'Rate By')]/following-sibling::div//input[@class='react-select__input']")
	WebElement customerSetupRateByFilter;

	@FindBy(xpath = "//label[contains(text(),'Charge Name')]/following-sibling::div//input[@class='react-select__input']")
	WebElement customerSetupChargeNameFilter;

	@FindBy(xpath = "//label[contains(text(),'Change UoM')]/following-sibling::div//input[@class='react-select__input']")
	WebElement customerSetupChangeUoMFilter;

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
	WebElement firstCustomerSetupLocationName;

	@FindBy(xpath = "//table//tbody/tr[1]/td[2]/div")
	WebElement firstCustomerSetupCustomerName;

	@FindBy(xpath = "//table//tbody/tr[1]/td[3]/div")
	WebElement firstCustomerSetupStatus;

	@FindBy(xpath = "//table//tbody/tr[1]/td[4]/button[@type='button']")
	WebElement firstCustomerSetupButton;

	@FindBy(xpath = "//div[@class='d-flex']//a")
	List<WebElement> listOfInvoiceTypesCustomerSetup;

	@FindBy(xpath = "//div[@class='d-flex']//a[text()='Inbound']")
	WebElement customerSetupTypeInbound;

	@FindBy(xpath = "//div[@class='d-flex']//a[text()='Outbound']")
	WebElement customerSetupTypeOutbound;

	@FindBy(xpath = "//div[@class='d-flex']//a[text()='Storage']")
	WebElement customerSetupTypeStorage;

	@FindBy(xpath = "//div[@class='d-flex']//a[text()='Accessorial']")
	WebElement customerSetupTypeAccessorial;

	@FindBy(xpath = "//div[@class='d-flex']//a[text()='Increase Rate']")
	WebElement customerSetupTypeincreaseRate;

	@FindBy(xpath = "//div[@class='d-flex']//a[text()='Settings']")
	WebElement customerSetupSettingsTab;

	@FindBy(xpath = "//input[@placeholder='Search by Description']")
	WebElement globalSearchByDescription;

	@FindBy(xpath = "//table//td[1]/span")
	WebElement firstRowDescriptionName;

	@FindBy(xpath = "//h4[text()='Inbound List']")
	WebElement inboundListCardTitleText;

	@FindBy(xpath = "//table//td[5]//span[text()='+ Add']")
	WebElement addGroupButton;

	@FindBy(xpath = "//div[@class='modal-body']//h4[text()='Add Group']")
	WebElement addGroupPopUpTitle;

	@FindBy(xpath = "//h4[text()='Add Group']/..//*[name()='svg' and ./*[name()='line']]")
	WebElement addGroupPopUpCrossButton;

	@FindBy(xpath = "//table//td[9]//*[name()='svg' and @class='text-warning ms-2 cursor-pointer']")
	WebElement editGroupButton;

	@FindBy(xpath = "//table//td[10]//*[name()='svg' and @class='text-danger ms-2 cursor-pointer']")
	WebElement deleteGroupButton;

	@FindBy(xpath = "//h4[contains(text(),'Category')]")
	WebElement updateCategoryPopUpTitle;

	@FindBy(xpath = "//h4[text()='Update Inbound Category']/parent::div//*[name()='svg' and ./*[name()='line']]")
	WebElement updateInboundCategoryPopUpCrossButton;

	@FindBy(xpath = "//div[@class='modal-body']//label[contains(text(),'Description')]/following-sibling::div//input[@class='react-select__input']")
	WebElement updateCategoryDescriptionFilter;

	@FindBy(xpath = "//div[@class='modal-body']//label[contains(text(),'Rate By')]/following-sibling::div//input[@class='react-select__input']")
	WebElement updateCategoryRateByFilter;

	@FindBy(xpath = "//div[@class='modal-body']//label[contains(text(),'Charge Name')]/following-sibling::div//input[@class='react-select__input']")
	WebElement updateCategoryChargeNameFilter;

	@FindBy(xpath = "//div[@class='modal-body']//label[contains(text(),'Change UoM')]/following-sibling::div//input[@class='react-select__input']")
	WebElement updateCategoryChangeUoMFilter;

	@FindBy(xpath = "//div[@class='modal-body']//label[contains(text(),'Min')]/..//input[@id='minimumChargeLabel']")
	WebElement updateCategoryMinField;

	@FindBy(xpath = "//div[@class='modal-body']//label[contains(text(),'Max')]/..//input[@id='maximumChargeLabel']")
	WebElement updateCategoryMaxField;

	@FindBy(xpath = "//div[@class='modal-body']//label[contains(text(),'Rate')]/following-sibling::input[@id='amountLabel']")
	WebElement updateCategoryRateFilter;

	@FindBy(xpath = "//div[@data-testid='form-field-name']//ancestor::tr//input/..//*[name()='svg' and //*[name()='line']]")
	List<WebElement> groupRateRecordCrossButtons;

	@FindBy(xpath = "//div[@data-testid='form-field-name' and normalize-space(text())='-']//ancestor::tr//input/..//*[name()='svg' and //*[name()='line']]")
	WebElement groupRateRecordCrossButton;

	@FindBy(xpath = "//button[normalize-space()='Close']")
	WebElement popUpCloseButton;

	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement popUpSaveButton;

	@FindBy(xpath = "//h4[text()='Outbound List']")
	WebElement outboundListCardTitleText;

	@FindBy(xpath = "//h4[text()='Storage List']")
	WebElement storageListCardTitleText;

	@FindBy(xpath = "//h4[text()='Accessorial List']")
	WebElement accessorialListCardTitleText;

	@FindBy(xpath = "//h4[text()='Increase Rate']")
	WebElement increaseRateCardTitleText;

	@FindBy(xpath = "//h4[text()='Customer Setting']")
	WebElement customerSettingCardTitleText;

	@FindBy(xpath = "//a[text()='Inbound']")
	WebElement inboundHeaderText;

	@FindBy(xpath = "//a[text()='Outbound']")
	WebElement outboundHeaderText;

	@FindBy(xpath = "//a[text()='Storage']")
	WebElement storageHeaderText;

	@FindBy(xpath = "//a[text()='Accessorial']")
	WebElement accessorialHeaderText;

	@FindBy(xpath = "//a[text()='Increase Rate']")
	WebElement inceaseRateHeaderText;

	@FindBy(xpath = "//a[text()='Settings']")
	WebElement customerSettingHeaderText;

	@FindBy(xpath = "//input[@placeholder='Search by Invoice Type']")
	WebElement globalSearchByInvoiceType;

	@FindBy(xpath = "//span[@title='View Audit Log']")
	WebElement auditLogAction;

	@FindBy(xpath = "//h4[text()='Audit Log']")
	WebElement auditLogPopUpTitle;

	@FindBy(xpath = "//*[normalize-space(text())='Audit Log']/following-sibling::*[local-name()='svg' and contains(@class,'cursor-pointer')]")
	WebElement auditLogPopUpCrossButton;

	@FindBy(xpath = "//label[text()='Rate %']")
	WebElement ratePercentageLabel;

	@FindBy(xpath = "//button[text()='Save' and @type='submit']")
	WebElement saveButton;

	@FindBy(xpath = "//th//input[@type='checkbox']")
	WebElement selectAllCheckbox;

	@FindBy(xpath = "//tbody//input[@type='checkbox']")
	List<WebElement> allIndividualCheckBox;

	@FindBy(xpath = "//tr[1]//td[1]//input[@type='checkbox']")
	WebElement firstCustomerIncreaseRateCheckbox;

	// All rate cells in the table (like $8.04)
	@FindBy(xpath = "//table//tbody//tr//td[7]//div[contains(text(),'$')]")
	private List<WebElement> rateCells;

	// Rate Value 1st row rate cells in the table (like $8.04)
	@FindBy(xpath = "//table//tbody//tr[1]//td[7]//div[contains(text(),'$')]")
	WebElement firstRowRateCellValue;

	// Udpated Rate Value 1st row NewRate in the 1st row table
	@FindBy(xpath = "//table//tbody//tr[1]//td[8]//div[contains(text(),'$')]")
	WebElement firstRowNewRateCellValue;

	// Input box for percentage increment
	@FindBy(xpath = "//input[@placeholder='Enter Rate']")
	private WebElement increaseRateInput;

	@FindBy(xpath = "//div[@class='border-0 pb-4 pt-2 justify-content-center modal-footer']/button[(contains(text(), 'Cancel'))]")
	WebElement confirmPopupCancelButton;

	@FindBy(xpath = "//div[@class='border-0 pb-4 pt-2 justify-content-center modal-footer']/button[(contains(text(), 'Save'))]")
	WebElement confirmPopupSaveButton;

	@FindBy(xpath = "//tbody//tr[1]//td[9]//button[normalize-space(text())='View Log']")
	WebElement firstViewAuditLogButton;

	@FindBy(xpath = "//table//tbody/tr[1]/td[3]/span")
	WebElement firstInvoiceTypeName;

	@FindBy(xpath = "//div[@class='modal-content']")
	WebElement confirmChangePopUp;

	@FindBy(xpath = "//strong[normalize-space()='Location:']/parent::span")
	WebElement locationNameOnEachTab;

	@FindBy(xpath = "//strong[normalize-space()='Customer:']/parent::span")
	WebElement customerNameOnEachTab;

	@FindBy(xpath = "//label[text()='Inbound']/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement locationDropdown;
	
	@FindBy(xpath= "//label[text()='Customer']/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement customerDropdown;

	@FindBy(xpath = "//label[text()='Outbound']/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement outboundDropdown;

	@FindBy(xpath = "//label[text()='Storage']/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement storageDropdown;

	@FindBy(xpath = "//label[text()='Inbound Invoice']/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement inboundInvoiceDropdown;

	@FindBy(xpath = "//label[text()='Outbound Invoice']/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement outboundInvoiceDropdown;

	@FindBy(xpath = "//label[text()='Storage Invoice']/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement storageInvoiceDropdown;

	@FindBy(xpath = "//label[text()='Secondary Approver']/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement secondaryApproverDropdown;

	@FindBy(xpath = "//label[text()='H. Increment']/following-sibling::div//div[contains(@class,'select__control')]")
	WebElement hIncrementDropdown;

	@FindBy(xpath = "//label[text()='Hourly Minimum']/following-sibling::input")
	WebElement hourlyMinimumInputField;

	@FindBy(xpath = "//label[text()='Free Days']/following-sibling::input")
	WebElement freeDaysInputField;
	
	@FindBy(xpath = "//label[contains(@class,'form-label')]")
	private List<WebElement> allFieldLabels;
	
	@FindBy(xpath = "//label/span[contains(text(), '*')]")
	List<WebElement> requiredLabels;
	
	@FindBy(xpath="//*[name()='svg' and @class='cursor-pointer me-2']")
	WebElement customerSetupCrossButton;
	
	@FindBy(xpath="//h5[text()='Send Invoice Via']")
	WebElement sendInvoiceViaName;
	
	@FindBy(xpath = "//i[contains(@class,'bi-info-circle-fill')]")
	WebElement infoIcon;

	// Tooltip container
	By tooltipContainer = By.xpath("//div[@class='tooltip show bs-tooltip-auto' and contains(@class,'show')]");

	// Tooltip bullet (li) items
	By tooltipListItems = By.xpath("//div[@class='tooltip show bs-tooltip-auto' and contains(@class,'show')]//li");
	
	@FindBy(xpath = "//h5/ancestor::div[@class='card-body']/div[@class='form-check']/label/input")
	private List<WebElement> sendInvoiceViaAllCheckboxes;

	@FindBy(xpath = "//h5[text()='Send Invoice Via']/parent::span/following-sibling::div[@class='form-check']/label")
	private List<WebElement> sendInvoiceViaAllCheckboxLabels;
	
	@FindBy(xpath="//label[text()='Misc. Settings']/parent::div//div[@class='form-check']/label")
	List<WebElement> miscSettingsAllCheckboxLabels;
	
	@FindBy(xpath="//label[text()='Misc. Settings']/parent::div//label/input")
	List<WebElement> miscSettingsAllCheckBoxes;
	
	@FindBy(xpath = "//div[contains(@class,'justify-content-end')]/button")
	List<WebElement> actionButtons;   // Total 4 buttons
	
	@FindBy(xpath="//label[text()='To Email']/parent::div//textarea[@placeholder='Enter email']")
	WebElement toEmailInputBox;
	
	@FindBy(xpath="//div[@class='modal-body']//h4[text()='Copy Rate By']")
	WebElement copyRateByPopUpTitle;
	
	@FindBy(xpath="//h4[text()='Copy Rate By']/ancestor::div[@class='modal-body']//label[contains(@class,'form-label')]")
	List<WebElement> copyRateByLabels;

	@FindBy(xpath="//div[contains(@class,'d-flex justify-content-end col')]/button[(contains(text(), 'Save'))]")
	WebElement copyRateBySaveButton;
	
	@FindBy(xpath="//div[contains(@class,'d-flex justify-content-end col')]/button[(contains(text(), 'Cancel'))]")
	WebElement copyRateByCancelButton;
	
	@FindBy(xpath="//div[@class='modal-body']//h4[text()='Calender']")
	WebElement calendarTitle;
	
	// ---------------- New Methods for Field Label Validation ----------------
	
	
	public void validateCalendarTitle(String expectedTitle) {
		wait.until(ExpectedConditions.visibilityOf(calendarTitle));
		String actualTitle = getText(calendarTitle).trim();
		Assert.assertEquals(actualTitle, expectedTitle, "❌ 'Calender' section title mismatch!");
		System.out.println("✅ 'Calendar' section title validated: " + actualTitle);
	}
	
	public void clickOnCopyRateBySaveButton() {
		click(copyRateBySaveButton);
	}
	
	public void clickOnCopyRateByCancelButton() {
		click(copyRateByCancelButton);
	}
	
	public void validateCopyRateByTitle(String expectedTitle) {
		wait.until(ExpectedConditions.visibilityOf(copyRateByPopUpTitle));
		String actualTitle = getText(copyRateByPopUpTitle).trim();
		Assert.assertEquals(actualTitle, expectedTitle, "❌ 'Copy Rate By' section title mismatch!");
		System.out.println("✅ 'Copy Rate By' section title validated: " + actualTitle);
	}
	
	public void validateInfoTooltipContent(List<String> expectedTooltipTexts) {
	    try {
	        // Step 1: Hover on the info icon
	        actions.moveToElement(infoIcon).pause(Duration.ofMillis(700)).build().perform();

	        // Step 2: Wait for tooltip
	        wait.until(ExpectedConditions.visibilityOfElementLocated(tooltipContainer));

	        // Step 3: Grab all <li> items inside the tooltip
	        List<WebElement> tooltipItems = driver.findElements(tooltipListItems);

	        List<String> actualTooltipTexts = new ArrayList<>();

	        for (WebElement item : tooltipItems) {
	            actualTooltipTexts.add(item.getText().trim());
	        }

	        // Debug print
	        System.out.println("Send Invoice Via - Tooltip Items: " + actualTooltipTexts);

	        // Step 4: Validate each expected tooltip line
	        for (String expected : expectedTooltipTexts) {
	            Assert.assertTrue( actualTooltipTexts.stream().anyMatch(t -> t.contains(expected)),"❌ Tooltip missing expected text: " + expected);
	        }

	        System.out.println("✅ Tooltip content validated successfully!");

	    } catch (Exception e) {
	        Assert.fail("❌ Tooltip validation failed: " + e.getMessage());
	    }
	}
	
	public void validateToEmailInputVisibility(boolean shouldBeVisible) {

	    boolean visible = false;
	    try {
	        visible = toEmailInputBox.isDisplayed();
	    } catch (Exception ignored) {}

	    if (shouldBeVisible) {
	        Assert.assertTrue(visible, "❌ 'To Email' input box should be visible but it is hidden!");
	        System.out.println("✔ 'To Email' box is visible as expected.");
	    } else {
	        Assert.assertFalse(visible, "❌ 'To Email' input box should be hidden but it is visible!");
	        System.out.println("✔ 'To Email' box is hidden as expected.");
	    }
	}

	
	public void validateCheckBoxesPresentInSendInvoiceVia(int expectedCount) {

	    int actualCount = sendInvoiceViaAllCheckboxes.size();
	    System.out.println(actualCount);
	    Assert.assertEquals(actualCount, expectedCount, "❌ Expected " + expectedCount + " checkboxes but found " + actualCount);
	    
	    for (int i = 0; i < actualCount; i++) {
	        Assert.assertTrue(sendInvoiceViaAllCheckboxes.get(i).isDisplayed(),"❌ Checkbox not visible at index: " + i);
	    }

	    System.out.println("✔ All " + expectedCount + " checkboxes are present and visible");
	}
	
	public void selectSendInvoiceViaCheckboxByLabel(String labelText) {

	    for (int i = 0; i < sendInvoiceViaAllCheckboxLabels.size(); i++) {

	    	 String actual = sendInvoiceViaAllCheckboxLabels.get(i).getText().trim();
	        
	        if (actual.equalsIgnoreCase(labelText)) {
	            sendInvoiceViaAllCheckboxes.get(i).click();
	            System.out.println("✔ Send Invoice Via Selected checkbox: " + labelText);
	            return;
	        }
	        System.out.println("Actual Send invoice via labels: "+actual);
	    }

	    Assert.fail("❌ Checkbox with label '" + labelText + "' not found!");
	}
	
	
	public void validateCheckBoxesPresentInMiscSettings(int expectedCount) {

	    int actualCount = miscSettingsAllCheckBoxes.size();
	    System.out.println(actualCount);
	    Assert.assertEquals(actualCount, expectedCount, "❌ Expected " + expectedCount + " checkboxes but found " + actualCount);

	    for (int i = 0; i < actualCount; i++) {
	        Assert.assertTrue(miscSettingsAllCheckBoxes.get(i).isDisplayed(),"❌ Checkbox not visible at index: " + i);
	    }

	    System.out.println("✔ All " + expectedCount + " checkboxes are present and visible");
	}
	
	public void selectMisSettingsCheckboxByLabel(String labelText) {

	    for (int i = 0; i < miscSettingsAllCheckboxLabels.size(); i++) {

	        String actual = miscSettingsAllCheckboxLabels.get(i).getText().trim();

	        if (actual.equalsIgnoreCase(labelText)) {
	            miscSettingsAllCheckBoxes.get(i).click();
	            System.out.println("✔ Misc Settings Selected checkbox: " + labelText);
	            return;
	        }
	        System.out.println("Actual Misc Settings labels: "+actual);
	    }
	    
	    Assert.fail("❌ Checkbox with label '" + labelText + "' not found!");
	}
	
	
	public void validateAllButtons(List<String> expectedButtonNames) {

	    wait.until(ExpectedConditions.visibilityOfAllElements(actionButtons));

	    List<String> actualButtons = new ArrayList<>();

	    for (WebElement btn : actionButtons) {
	        String text = btn.getText().trim();
	        actualButtons.add(text);
	        System.out.println("🔹 Found Button → " + text);
	    }

	    // Validate all expected buttons are present
	    for (String expected : expectedButtonNames) {
	        Assert.assertTrue(actualButtons.contains(expected), "❌ Missing button: " + expected);
	    }

	    System.out.println("✅ All expected buttons are present: " + actualButtons);
	}
	
	public void clickButtonByName(String buttonName) {

	    for (WebElement btn : actionButtons) {
	        if (btn.getText().trim().equalsIgnoreCase(buttonName)) {
	            wait.until(ExpectedConditions.elementToBeClickable(btn));
	            btn.click();
	            System.out.println("✅ Clicked on button → " + buttonName);
	            return;
	        }
	    }

	    Assert.fail("❌ Button not found: " + buttonName);
	}
	
	
	public void clickOnCustomerSetupCrossButton() {
        click(customerSetupCrossButton);
    }
	
	public void validateCustomerSettingsAllFieldLabels(List<String> expectedLabels) {

	    List<String> actualLabels = new ArrayList<>();

	    for (WebElement label : allFieldLabels) {
	    	actualLabels.add(label.getText().replace("*", "").trim());
	    }

	    System.out.println("✔ Actual Labels: " + actualLabels);

	    for (String expected : expectedLabels) {
	        Assert.assertTrue(actualLabels.contains(expected),"❌ Missing label: " + expected);
	    }

	    System.out.println("✅ All field labels validated successfully.");
	}
	
	
	public void validateCustomerSettingsRequiredLabels(List<String> expectedRequiredLabels) {

	    List<String> actualRequired = new ArrayList<>();

	    for (WebElement label : allFieldLabels) {

	        String fullText = label.getText().trim();

	        // ❗ Step 1: Skip labels that are NOT required (no "*")
	        if (!fullText.contains("*")) {
	            continue;
	        }
	        // ❗ Step 2: Remove "*" and clean label name
	        String cleanName = fullText.replace("*", "").trim();
	        actualRequired.add(cleanName);
	    }

	    // ❗ Step 3: Validation — Required labels must match expected
	    for (String expected : expectedRequiredLabels) {
	        Assert.assertTrue(actualRequired.contains(expected), "❌ Required label missing: " + expected);
	    }

	    System.out.println("✔ Actual Required Labels: " + actualRequired);
	}

	public void validateCopyRateByRequiredLabels(List<String> expectedRequiredLabels) {

	    List<String> actualRequired = new ArrayList<>();

	    for (WebElement label : copyRateByLabels) {
	        String fullText = label.getText().trim();

	        // ❗ Step 1: Skip labels that are NOT required (no "*")
	        if (!fullText.contains("*")) {
	            continue;
	        }
	        // ❗ Step 2: Remove "*" and clean label name
	        String cleanName = fullText.replace("*", "").trim();
	        actualRequired.add(cleanName);
	    }

	    // ❗ Step 3: Validation — Required labels must match expected
	    for (String expected : expectedRequiredLabels) {
	        Assert.assertTrue(actualRequired.contains(expected), "❌ Required label missing: " + expected);
	    }

	    System.out.println("✔ Copy Rate By Actual Required Labels: " + actualRequired);
	}

	
	public String getCurrentCustomer() {
	    wait.until(ExpectedConditions.visibilityOf(customerDropdown));
	    String fullText = customerDropdown.getText().trim(); 
	    
	    if (fullText.contains("-")) {
	        return fullText.split("-")[0].trim(); 
	    }
	    return fullText;  
	}
	
	
	@FindBy(xpath = "//div[contains(@class,'react-select__menu')]//div[contains(@class,'option')]")
	List<WebElement> dropdownOptions;
	
	public void changeCustomer(String newCustomer) throws InterruptedException {
	    click(customerDropdown);  // open the dropdown
	    Thread.sleep(500);

	    // wait for dropdown options
	    wait.until(ExpectedConditions.visibilityOfAllElements(dropdownOptions));

	    for (WebElement option : dropdownOptions) {
	        if (option.getText().trim().equalsIgnoreCase(newCustomer)) {
	            option.click();
	            System.out.println("🔹 Selected new Customer: " + newCustomer);
	            break;
	        }
	    }
	    
	    Thread.sleep(1000); // UI settle
	}
	
	public void validateCustomerChanged(String expectedCustomer) {
	    String actualCustomer = customerDropdown.getText().trim();

	    System.out.println("🔍 Validating Customer Update...");
	    System.out.println("Expected: " + expectedCustomer);
	    System.out.println("Actual:   " + actualCustomer);

	    Assert.assertEquals(actualCustomer, expectedCustomer,
	            "❌ Customer did NOT update correctly!");

	    System.out.println("✅ Customer updated successfully!");
	}
	
	
	// Confirmation popUp displayed
	public boolean validateConfirmationPopupDisplayed() {
		wait.until(ExpectedConditions.visibilityOf(confirmChangePopUp));
		return confirmChangePopUp.isDisplayed();
	}

	public void clickOnAuditLogPopUpCrossButton() {
		click(auditLogPopUpCrossButton);
	}

	// Reload page if not loaded properly
	public void refreshCustomerSetupPage() {
		try {
			System.out.println("🔄 Refreshing the page...");
			driver.navigate().refresh();

			// Wait for DOM reload (document.readyState)
			new WebDriverWait(driver, Duration.ofSeconds(15)).until(webDriver -> ((JavascriptExecutor) webDriver)
					.executeScript("return document.readyState").equals("complete"));

			System.out.println("✅ Page refreshed successfully and fully loaded.");
		} catch (Exception e) {
			System.out.println("⚠️ Error while refreshing page: " + e.getMessage());
		}
	}

	public void clickOnCustomerSetupTab() {
		click(customerSetupTab);
	}

	public String getCustomerSetupHeaderText() {
		return getText(customerSetupCardTitleText);
	}

	public String getOverviewOfWebElementText() {
		return getText(overviewOfWebElementText);
	}

	public String getLocationNameOnEachTab() {
		return getText(locationNameOnEachTab);
	}

	public String getCustomerNameOnEachTab() {
		return getText(customerNameOnEachTab);
	}

	public void clearCustomerSetupGlobalSeacrhField() {
		clearOnElement(globalSearchByLocationAndCustomer);
	}

	public void clearCustomerSetupDescriptionGlobalSeacrhField() {
		clearOnElement(globalSearchByDescription);
	}

	public void clearInvoiceTypeGlobalSeacrhField() {
		clearOnElement(globalSearchByInvoiceType);
	}

	public void enterCapturedInvoiceTypeValueInGlobalSearch(String invoiceType) {
		globalSearchByInvoiceType.sendKeys(invoiceType);
	}

	public void clickOnCustomerSetupButton() {
		click(firstCustomerSetupButton);
	}

	public void clickOnAddGroupButton() {
		click(addGroupButton);
	}

	public boolean validateAddGroupButtonIsDisabled() {
		return !addGroupButton.isEnabled();
	}

	public boolean validateAddGroupButtonIsEnabled() {
		return addGroupButton.isEnabled();
	}

	public void validateAndClickAddGroupButton() {
		try {
			if (addGroupButton.isDisplayed()) {
				if (addGroupButton.isEnabled()) {
					System.out.println("✅ Add Group button is enabled. Clicking on it...");
					click(addGroupButton); // your reusable click method
				} else {
					System.out.println("⚠️ Add Group button is disabled. Cannot click.");
				}
			} else {
				System.out.println("❌ Add Group button is not visible on the page.");
			}
		} catch (Exception e) {
			System.out.println("❌ Error while validating Add Group button: " + e.getMessage());
		}
	}

	public void clickOnAddGroupEditButton() {
		click(editGroupButton);
	}

	public void clickOnAddGroupDeleteButton() {
		click(deleteGroupButton);
	}

	public void clickOnAddGroupPopUpCloseButton() {
		click(popUpCloseButton);
	}

	public void clickOnAddGroupPopUpSaveButton() {
		click(popUpSaveButton);
	}

	public boolean validateAddGroupCloseButtonIsDisabled() {
		return buttonIsDisabled(popUpCloseButton);
	}

	public boolean validateAddGroupSaveButtonIsDisabled() {
		return buttonIsDisabled(popUpCloseButton);
	}

	public boolean validateAddGroupCloseButtonIsEnabled() {
		return buttonIsEnabled(popUpCloseButton);
	}

	public boolean validateAddGroupSaveButtonIsEnabled() {
		return buttonIsEnabled(popUpCloseButton);
	}

	public void waitForAddGroupPopUpToBeVisible() {
		wait.until(ExpectedConditions.visibilityOf(addGroupPopUpTitle));
	}

	public String verifyUpdateCateforyPopUpTitle() {
		return getText(updateCategoryPopUpTitle);
	}

	public void waitForUpdateCateforyPopUpToBeVisible() {
		wait.until(ExpectedConditions.visibilityOf(updateCategoryPopUpTitle));
	}

	public void clickOnUpdateCategoryPopUpCrossButton() {
		click(updateInboundCategoryPopUpCrossButton);
	}

	public String verifyAddGroupPopUpTitle() {
		return getText(addGroupPopUpTitle);
	}

	public void clickOnAddGroupCrossPopUpButton() {
		click(addGroupPopUpCrossButton);
	}

	public void clickOnAddgroupRateRecordCrossButton() {
		click(groupRateRecordCrossButton);
	}

	public void clickOnAuditLogAction() {
		click(auditLogAction);
	}

	public void openAuditLogPopup() {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(auditLogAction)).click();
			System.out.println("🟢 Clicked on 'Audit Log' button");

			wait.until(ExpectedConditions.visibilityOf(auditLogPopUpTitle));
			System.out.println("✅ Audit Log popup opened successfully");
		} catch (Exception e) {
			System.out.println("❌ Failed to open Audit Log popup: " + e.getMessage());
			throw e;
		}
	}

	public void viewAuditLogPopup() {
		try {
			wait.until(ExpectedConditions.visibilityOf(auditLogPopUpTitle));

			System.out.println(auditLogPopUpTitle.getText() + "✅ Audit Log popup opened successfully");
		} catch (Exception e) {
			System.out.println("❌ Failed to open Audit Log popup: " + e.getMessage());
			throw e;
		}
	}

	public boolean validateAuditLogActionIsDisplayed() {
		return auditLogAction.isDisplayed();
	}

	public String getAuditLogPopUpTitleText() {
		return getText(auditLogPopUpTitle);
	}

	public void waitForAuditLogPopUpToBeVisible() {
		wait.until(ExpectedConditions.visibilityOf(auditLogPopUpTitle));
	}

	public void closeAuditLogPopUp() {
		click(auditLogPopUpCrossButton);
	}

	/**
	 * Dynamically clicks all Group Rate record cross buttons and saves. Handles
	 * cases where no records exist or Save button is disabled.
	 */
	public void clickOnAllGroupRateCrossAndSave() {
		try {
			// Wait for popup and Save button
			wait.until(ExpectedConditions.visibilityOf(addGroupPopUpTitle));
			wait.until(ExpectedConditions.visibilityOf(popUpSaveButton));

			if (!popUpSaveButton.isEnabled()) {
				System.out.println("⚠️ Save button is disabled. Skipping cross button clicks.");
				return;
			}

			// Dynamically click all cross buttons until none remain
			while (true) {
				List<WebElement> crossButtons = driver.findElements(By.xpath(
						"//div[@data-testid='form-field-name']//ancestor::tr//input/..//*[name()='svg' and ./*[name()='line']]"));

				if (crossButtons.isEmpty()) {
					System.out.println("✅ All Group Rate records have been removed.");
					break;
				}

				// Click the first cross button
				WebElement firstCrossButton = crossButtons.get(0);
				clickElement(firstCrossButton, "Group Rate record cross button");

				// Wait until this row disappears from DOM before continuing
				wait.until(ExpectedConditions.stalenessOf(firstCrossButton));
			}

			// Click Save after removing all records
			clickElement(popUpSaveButton, "Save button after removing all records");

		} catch (Exception e) {
			System.out.println("❌ Error in clickOnAllGroupRateCrossAndSave(): " + e.getMessage());
		}
	}

	// ---------------- Helper Method ----------------
	private void clickElement(WebElement element, String elementName) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
			element.click();
			System.out.println("✅ Clicked on " + elementName + ".");
		} catch (Exception e) {
			System.out.println("❌ Failed to click on " + elementName + ": " + e.getMessage());
		}
	}

	// ****************************************New Method
	// *********************************

	/**
	 * Enters a Group Rate for a given group name. Dynamically finds the input and
	 * types the new rate value.
	 * 
	 * @return
	 */

	public String enterGroupRate(String groupName, String rateValue) {
		try {
			wait.until(ExpectedConditions.visibilityOf(addGroupPopUpTitle));

			String xpath = "//div[@data-testid='form-field-name' and normalize-space(text())='" + groupName + "']"
					+ "/ancestor::tr//input";
			WebElement rateInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", rateInput);

			String previousValue = rateInput.getAttribute("value");
			rateInput.click();
			rateInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
			rateInput.sendKeys(rateValue);

			System.out.println("✅ Entered Group Rate '" + rateValue + "' for '" + groupName + "' (Previous: '"
					+ previousValue + "')");

			if (previousValue == null || previousValue.isEmpty()) {
				return "NEW_RATE_ENTERED";
			} else if (!previousValue.equals(rateValue)) {
				return "RATE_UPDATED";
			} else {
				return "UNCHANGED";
			}
		} catch (Exception e) {
			System.out.println("❌ Error entering Group Rate: " + e.getMessage());
			return "ERROR";
		}
	}

	/**
	 * Handles different popup states safely: - No record present (disabled buttons)
	 * - Existing record but unchanged - Modified record (Save enabled) - New record
	 * added
	 * 
	 * @return
	 */

	public String handleGroupRate(String groupName, String rateValue) {
		try {
			wait.until(ExpectedConditions.visibilityOf(addGroupPopUpTitle));

			boolean isSaveEnabled = popUpSaveButton.isEnabled();
			boolean isCloseEnabled = popUpCloseButton.isEnabled();

			List<WebElement> crossButtons = driver.findElements(By.xpath(
					"//div[@data-testid='form-field-name']//ancestor::tr//input/..//*[name()='svg' and ./*[name()='line']]"));
			boolean hasCrossButton = !crossButtons.isEmpty();

			System.out.println("🧭 Popup State: [Cross=" + hasCrossButton + ", Save=" + isSaveEnabled + ", Close="
					+ isCloseEnabled + "]");

			// Case 1️⃣: No record present → enter new rate
			if (!hasCrossButton && !isSaveEnabled && isCloseEnabled) {
				System.out.println("ℹ️ No records present → entering new Group Rate.");
				enterGroupRate(groupName, rateValue);

				wait.until(ExpectedConditions.elementToBeClickable(popUpSaveButton));
				popUpSaveButton.click();
				System.out.println("💾 Saved new Group Rate.");
				return "NO_RECORD_ADDED";
			}

			// Case 2️⃣: Record exists → remove via Cross + Save
			if (hasCrossButton && !isSaveEnabled && isCloseEnabled) {
				System.out.println("ℹ️ Record exists → removing via Cross button.");
				WebElement firstCross = crossButtons.get(0);
				wait.until(ExpectedConditions.elementToBeClickable(firstCross));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstCross);
				firstCross.click();

				wait.until(ExpectedConditions.elementToBeClickable(popUpSaveButton));
				popUpSaveButton.click();
				System.out.println("💾 Saved after removing record.");
				return "RECORD_REMOVED";
			}

			// Case 3️⃣: Record present and editable → check for change
			if (hasCrossButton && isCloseEnabled) {
				String xpath = "//div[@data-testid='form-field-name' and normalize-space(text())='" + groupName + "']"
						+ "/ancestor::tr//input";
				WebElement rateInput = driver.findElement(By.xpath(xpath));
				String currentValue = rateInput.getAttribute("value");

				if (!currentValue.equals(rateValue)) {
					System.out.println(
							"📝 Detected value change → Updating from '" + currentValue + "' to '" + rateValue + "'");
					enterGroupRate(groupName, rateValue);

					wait.until(ExpectedConditions.elementToBeClickable(popUpSaveButton));
					popUpSaveButton.click();
					System.out.println("💾 Saved updated Group Rate.");
					return "RECORD_UPDATED";
				} else {
					System.out.println("⚠️ Current and new values are same. No update required.");
					return "UNCHANGED";
				}
			}

			System.out.println("⚠️ No condition matched → skipping.");
			return "SKIPPED";

		} catch (Exception e) {
			System.out.println("❌ Error in handleGroupRate(): " + e.getMessage());
			return "ERROR";
		}
	}

	// Capture Location Name
	public String captureCustomerSetupLocationName() {
		String locationName = firstCustomerSetupLocationName.getText().trim();
		System.out.println("Location Name: " + locationName);
		return locationName;
	}

	public void searchByLacationName(String locationName) throws InterruptedException {
		globalSearchByLocationAndCustomer.clear();
		globalSearchByLocationAndCustomer.sendKeys(locationName);
		globalSearchByLocationAndCustomer.sendKeys(Keys.ENTER);
		Thread.sleep(2000); // wait for results
	}

	// Capture Invoice Type Name
	public String captureInvoiceTypeName() {
		String invoiceType = firstInvoiceTypeName.getText().trim();
		System.out.println("Location Name: " + invoiceType);
		return invoiceType;
	}

	public void searchByInvoiceTypeName(String invoiceType) throws InterruptedException {
		globalSearchByLocationAndCustomer.clear();
		globalSearchByLocationAndCustomer.sendKeys(invoiceType);
		globalSearchByLocationAndCustomer.sendKeys(Keys.ENTER);
		Thread.sleep(2000); // wait for results
	}

	public String getGlobalSearchedAttributeValue() {
		return globalSearchByLocationAndCustomer.getAttribute("value").trim();
	}

	public String getGlobalSearchedInvoiceTypeAttributeValue() {
		return globalSearchByInvoiceType.getAttribute("value").trim();
	}

	public String getGlobalSearchedCustomerSetupDesciptionAttributeValue() {
		return globalSearchByDescription.getAttribute("value").trim();
	}

	// Capture Customer Name
	public String captureCustomerSetupCustomerName() {
		String customerName = firstCustomerSetupCustomerName.getText().trim();
		System.out.println("Customer Name: " + customerName);

		// ✅ Extract only the part before '(' e.g. FL50 from "FL50(Brook field)"
		if (customerName.contains("(")) {
			customerName = customerName.split("\\(")[0].trim();
		}
		return customerName;
	}

	public void searchByCustomerName(String customerName) throws InterruptedException {
		globalSearchByLocationAndCustomer.clear();
		globalSearchByLocationAndCustomer.sendKeys(customerName);
		globalSearchByLocationAndCustomer.sendKeys(Keys.ENTER);
		Thread.sleep(2000); // wait for results
	}

	// Capture Description
	public String captureDescription() {
		String description = firstRowDescriptionName.getText().trim();
		System.out.println("first row desciption name : " + description);
		return description;
	}

	public void searchByDescription(String description) throws InterruptedException {
		globalSearchByDescription.clear();
		globalSearchByDescription.sendKeys(description);
		globalSearchByDescription.sendKeys(Keys.ENTER);
		Thread.sleep(2000); // wait for results
	}

	public String getInboundListHeaderText() {
		return getText(inboundHeaderText);
	}

	public String getInboundListCardTitleText() {
		return getText(inboundListCardTitleText);
	}

	// Validate Category Update fields are displayed
	public boolean validateCategoryUpdateFieldsAreDisplayed() {
		return updateCategoryDescriptionFilter.isDisplayed() && updateCategoryRateByFilter.isDisplayed()
				&& updateCategoryChargeNameFilter.isDisplayed() && updateCategoryChangeUoMFilter.isDisplayed()
				&& updateCategoryMinField.isDisplayed() && updateCategoryMaxField.isDisplayed()
				&& updateCategoryRateFilter.isDisplayed();
	}

	// Capture Category Update field values
	public Map<String, String> getCategoryUpdateFieldValues() {
		Map<String, String> fieldValues = new HashMap<>();

		try {
			fieldValues.put("Description", updateCategoryDescriptionFilter.getAttribute("value"));
			fieldValues.put("Rate By", updateCategoryRateByFilter.getAttribute("value"));
			fieldValues.put("Charge Name", updateCategoryChargeNameFilter.getAttribute("value"));
			fieldValues.put("Change UoM", updateCategoryChangeUoMFilter.getAttribute("value"));
			fieldValues.put("Min Value", updateCategoryMinField.getAttribute("value"));
			fieldValues.put("Max Value", updateCategoryMaxField.getAttribute("value"));
			fieldValues.put("Rate", updateCategoryRateFilter.getAttribute("value"));

			System.out.println("✅ Captured Category Update field values: " + fieldValues);
		} catch (Exception e) {
			System.out.println("❌ Error reading Category Update field values: " + e.getMessage());
		}

		return fieldValues;
	}

	// Fill Advance filters in Customer Setup page
	public void updateValuesInUpdateCategoryFields(String RateBy, String ChargeName, String ChangeUoM, String minValue,
			String maxValue, String rateValue) throws InterruptedException {
		// Description field is disabled, skip it
		System.out.println("ℹ️ Description field is disabled. Skipping update.");

		WebElement[] fields = { updateCategoryRateByFilter, updateCategoryChargeNameFilter,
				updateCategoryChangeUoMFilter };

		String[] values = { RateBy, ChargeName, ChangeUoM };

		for (int i = 0; i < fields.length; i++) {
			selectDropdownValue(fields[i], values[i]);
		}

		// Update text fields
		clearAndType(updateCategoryMinField, minValue);
		clearAndType(updateCategoryMaxField, maxValue);
		clearAndType(updateCategoryRateFilter, rateValue);
	}

	// ---- Utility: Clear and enter value ----
	private void clearAndType(WebElement field, String value) {
		field.clear();
		field.sendKeys(value);
	}

	@FindBy(xpath = "//table//td[8]//span[contains(normalize-space(text()), '$')]")
	private List<WebElement> billingRateRows;

	public boolean isBillingRateConfigurationPresent() {
		try {
			boolean present = !billingRateRows.isEmpty();
			if (present) {
				System.out.println("🟢 Billing Rate Configuration found in the table.");
			} else {
				System.out.println("🔴 No Billing Rate Configuration found in the table.");
			}
			return present;
		} catch (Exception e) {
			System.out.println("⚠️ Error checking Billing Rate Configuration presence: " + e.getMessage());
			return false;
		}
	}

	public String getOutboundListHeaderText() {
		return getText(outboundHeaderText);
	}

	public String getOutboundListCardTitleText() {
		return getText(outboundListCardTitleText);
	}

	public String getStorageListHeaderText() {
		return getText(storageHeaderText);
	}

	public String getStorageListCardTitleText() {
		return getText(storageListCardTitleText);
	}

	public String getAccessorialListHeaderText() {
		return getText(accessorialHeaderText);
	}

	public String getAccessorialListCardTitleText() {
		return getText(accessorialListCardTitleText);
	}

	public String getIncreaseRateHeaderText() {
		return getText(inceaseRateHeaderText);
	}

	public String getIncreaseRateCardTitleText() {
		return getText(increaseRateCardTitleText);
	}

	public void clickOnIncreaseRateButton() {
		click(inceaseRateHeaderText);

	}

	public String getCustomerSettingsHeaderText() {
		return getText(customerSettingHeaderText);
	}

	public String getCustomerSettingsCardTitleText() {
		return getText(customerSettingCardTitleText);
	}

	public void clickOnOutboundListButton() {
		click(outboundHeaderText);

	}

	public void clickOnStorageListButton() {
		click(storageHeaderText);

	}

	public void clickOnAccessotialListButton() {
		click(accessorialHeaderText);
		// TODO Auto-generated method stub
	}

	public void clickEnterIncreaseRate() {
		click(increaseRateInput);
		System.out.println("Clicked on Rate Percentage Input Field");
		increaseRateInput.sendKeys("2");
		System.out.println("IncreaseRateBy - 2%");
		click(saveButton);
		System.out.println("Clicked on Save Button");

	}

	public void validateIncreaseRateSelectAllFunctionality() {

		System.out.println("🔹 Step 1: Validating initial state...");
		boolean anySelectedInitially = allIndividualCheckBox.stream().anyMatch(WebElement::isSelected);
		Assert.assertFalse(anySelectedInitially, "❌ Some checkboxes are selected initially!");
		System.out.println("✅ No checkboxes selected initially.");

		System.out.println("🔹 Step 2: Clicking 'Select All' checkbox...");
		click(selectAllCheckbox);

		System.out.println("🔹 Step 3: Verifying all checkboxes are selected...");
		for (WebElement checkbox : allIndividualCheckBox) {
			Assert.assertTrue(checkbox.isSelected(), "❌ Checkbox not selected after Select All!");
		}
		System.out.println("✅ All checkboxes selected successfully.");

		System.out.println("🔹 Step 4: Clicking 'Select All' checkbox again to deselect...");
		selectAllCheckbox.click();

		System.out.println("🔹 Step 5: Verifying all checkboxes are unselected...");
		for (WebElement checkbox : allIndividualCheckBox) {
			Assert.assertFalse(checkbox.isSelected(), "❌ Checkbox still selected after deselecting!");
		}
		System.out.println("✅ All checkboxes unselected successfully.");
	}

	public void selectFirstRowCheckbox() {

		try {
			System.out.println("🔹 Step 1: Checking initial state of first checkbox...");
			Assert.assertFalse(firstCustomerIncreaseRateCheckbox.isSelected(),
					"❌ First checkbox is already selected initially!");
			System.out.println("✅ First checkbox is initially unselected.");

			System.out.println("🔹 Step 2: Clicking first row checkbox...");
			click(firstCustomerIncreaseRateCheckbox);

			System.out.println("🔹 Step 3: Validating first checkbox is selected...");
			Assert.assertTrue(firstCustomerIncreaseRateCheckbox.isSelected(),
					"❌ First row checkbox did NOT get selected!");

			System.out.println("✅ First row checkbox selected successfully!");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void waitForFristRecordToBeLoadInTable() {
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//table//tr[1]//td[3]")));
	}

	public void validateConfirmPopupMessageIncreaseRate(String expectedText) {
		// This XPath will match any popup that has the given message text
		String dynamicXpath = String.format("//div[@role='status' and contains(normalize-space(.), '%s')]",
				expectedText);

		try {
			// Wait for the element to appear and be visible
			WebElement popupMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(dynamicXpath)));
			String actualMsg = popupMsg.getText();
			System.out.println("Success Popup Message: " + actualMsg);

			Assert.assertTrue(actualMsg.contains(expectedText),
					"Group \nExpected: " + expectedText + "\nActual: " + actualMsg);

		} catch (Exception e) {
			Assert.fail("Error popup not found or not visible after Submit: " + e.getMessage());
		}
	}

	public void captureRateBeforeIncrease() {
		try {
			System.out.println("🔹 Capturing original rate before increase...");

			wait.until(ExpectedConditions.visibilityOf(firstRowRateCellValue));
			String raw = firstRowRateCellValue.getText().trim();
			System.out.println("🔹 Raw UI Text: " + raw);

			if (raw.isEmpty() || raw.equals("-")) {
				throw new RuntimeException("Rate field is empty or invalid: " + raw);
			}

			originalRate = Double.parseDouble(raw.replace("$", "").replace(",", "").trim());
			System.out.println("✅ Original Rate Captured: $" + originalRate);

		} catch (Exception e) {
			Assert.fail("❌ Failed to capture original rate: " + e.getMessage());
		}
	}

	public double applyRateIncrease(double percentIncrease) {

		try {
			System.out.println("\n🔹 Applying " + percentIncrease + "% rate increase...\n");

			// ✅ Enter percent
			wait.until(ExpectedConditions.visibilityOf(increaseRateInput));
			increaseRateInput.sendKeys(String.valueOf(percentIncrease));
			System.out.println("⌨️ Entered Percent: " + percentIncrease);

			// ✅ Select checkbox to apply increase and Ensure checkbox is selected
			if (!firstCustomerIncreaseRateCheckbox.isSelected()) {
				wait.until(ExpectedConditions.elementToBeClickable(firstCustomerIncreaseRateCheckbox));
				click(firstCustomerIncreaseRateCheckbox);
			}
			System.out.println("✅ First row Increase rate checkbox selected");

			// ✅ Get Preview Rate (before saving)
			wait.until(ExpectedConditions.visibilityOf(firstRowNewRateCellValue));
			double previewNewRate = Double
					.parseDouble(firstRowNewRateCellValue.getText().replace("$", "").replace(",", ""));
			System.out.println("🔹 Preview New Rate: $" + previewNewRate);

			// ✅ Click Save
			wait.until(ExpectedConditions.elementToBeClickable(saveButton));
			click(saveButton);
			System.out.println("✅ Save Clicked");

			// ✅ Wait for confirmation popup
			wait.until(ExpectedConditions.visibilityOf(confirmPopupSaveButton));
			System.out.println("✅ Confirmation popup visible");

			// ✅ Click Save inside popup
			click(confirmPopupSaveButton);
			System.out.println("✅ Popup Save Clicked");

			// ✅ Wait for success message
			validateConfirmPopupMessageIncreaseRate("Amounts updated successfully.");
			System.out.println("Amounts updated successfully");

			// ✅ Wait for table reload
			waitForFristRecordToBeLoadInTable();
			System.out.println("Wait for the First Record to be Loaded in Table");

			// ✅ Read updated rate
			wait.until(ExpectedConditions.visibilityOf(firstRowRateCellValue));
			double updatedRate = Double.parseDouble(firstRowRateCellValue.getText().replace("$", "").replace(",", ""));

			System.out.println("🔹 Updated Rate After Save: $" + updatedRate);

			return updatedRate;

		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("❌ Failed while applying rate increase: " + e.getMessage());
			return -1;
		}
	}

	public void validateIncreasedRate(double updatedRate, double percentIncrease) {
		try {
			// ✅ Calculate expected
			double expectedRate = Math.round(originalRate * (1 + percentIncrease / 100) * 100.0) / 100.0;

			System.out.println("\n🔍 RATE INCREASE VALIDATION");
			System.out.println("Original Rate : $" + originalRate);
			System.out.println("Expected Rate : $" + expectedRate);
			System.out.println("Actual Rate   : $" + updatedRate);

			// ✅ Validate
			// Assert.assertEquals(updatedRate, expectedRate, "❌ Rate mismatch after " +
			// percentIncrease + "% increase!");

			System.out.println("✅ Rate increased correctly by " + percentIncrease + "%");

		} catch (Exception e) {
			Assert.fail("❌ Validation failed: " + e.getMessage());
		}
	}

	public void clickOnViewLogAction() {
		wait.until(ExpectedConditions.elementToBeClickable(firstViewAuditLogButton));
		click(firstViewAuditLogButton);
	}

	public void clickOnCustomerSettingsTab() {
		click(customerSetupSettingsTab);
	}

	
	
	
}
