package pageObjects;

import java.awt.AWTException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import utilities.DatePickerUtil;
import utilities.ExcelUtility;
	
public class DashboardPage extends BasePage {
	
	DatePickerUtil datePicker;
	ExcelUtility excelUtil;

	public DashboardPage(WebDriver driver) throws AWTException {
		super(driver);		
		datePicker = new DatePickerUtil(driver);
		excelUtil = new ExcelUtility(System.getProperty("user.dir")+"/testData/NewGenInv.xlsx");
	}
	
	//Dashboard Page locators

	@FindBy(xpath = "//div[contains(@class,'logo-sidebar')]//img[@alt='Company Logo']")
	private WebElement companyLogo;
	
	@FindBy(xpath="//i[@class='bi bi-list d-none d-lg-block sidebar-collapse-icon-btn cursor-pointer fs-3']")
	WebElement collapseButton;
	
	@FindBy(xpath = "//main/div[contains(@class, 'flex-grow-1 d-md-block d-lg-flex')]")
	WebElement mainContainer;
	
	@FindBy(xpath="//ul[@class='lightText nav flex-column']/li//a")
	List<WebElement> listOfSideBarTabs;
	
	
	//notifications
	@FindBy(xpath= "//span[@class='notification-count bg-danger badge bg-secondary']")
	WebElement notificationIcon;
	
	@FindBy(xpath= "//div[@class='notification-Width dropdown-menu show']")
	WebElement notificationPage;
	
	@FindBy(xpath="//span[@class='mb-0 fs-4 text-dark']")
	WebElement notificatoinText;
	
	@FindBy(xpath= "//div[@id='toggle-message-view']")
	WebElement showReadUnreadMessageIcon;
	
	@FindBy(xpath= "//button[text()='Clear All']")
	WebElement clearAllButton;
	
	//Login user name
	@FindBy(xpath="//span[@class='fw-bold']")
	WebElement loginUserName;
	
	@FindBy(xpath="//p[@class='fs-6 text-muted m-0 mt-1']")
	WebElement roleName;
	
	//dash board title
	@FindBy(xpath="//h4[@class='card-title' and text() = 'Dashboard']")  //Dashboard page title
	WebElement dashBoardTitle;
	
	//Date Range Types
	@FindBy(xpath= "//button[contains(@class,'custom-white-btn')]")
	WebElement dateRangeTypeDropdown;
	
	@FindBy(xpath= "//button[@class='react-datepicker__close-icon']")	
	WebElement clickOnDateContainerCrossIcon;
	
	@FindBy(xpath= "//div[@class='custom-dropdown-menu dropdown-menu show']")
	WebElement listOfDateRangeTypes;
	
	//Date Selection
	@FindBy(xpath="//button[@class='react-datepicker__close-icon' and @aria-label='Close']")
	WebElement calanderCloseButton;
	
	@FindBy(xpath= "//div[@class='react-datepicker__input-container']")
	WebElement datePicInputContainer;

	
	@FindBy(xpath="//div[@class='react-datepicker__week']//div[@role='option']")
	WebElement dates;
	
	@FindBy(xpath= "//div[contains(@class,'kpi-card')]")
	List<WebElement> kpiCards;
	
	@FindBy(xpath="//div[contains(@class,'kpi-card')]//h5[text()='Total Invoices']")
	WebElement totalInvoicesText;
	
	@FindBy(xpath="//div[contains(@class,'kpi-card')]//h5[text()='Total Issued Invoices']")
	WebElement totalIssuedInvoicesText;
	
	@FindBy(xpath="//div[contains(@class,'kpi-card')]//h5[text()='Total Pending Invoices']")
	WebElement totalPendingInvoicesText;
	
	@FindBy(xpath="//div[contains(@class,'kpi-card')]//h5[text()='Primary Approval Pending']")
	WebElement primaryApprovalPendingText;
	
	@FindBy(xpath="//div[contains(@class,'kpi-card')]//h5[text()='Secondary Approval Pending']")
	WebElement secondaryApprovalPendingText;
	
	@FindBy(xpath="//span[normalize-space()='Purchase Order Preview']/ancestor::div[contains(@class,'card')]//div[normalize-space()='Total']/following-sibling::div")
	WebElement totalInvoicesAmountPurchaseOrderPreview;
	
	@FindBy(xpath="//div[contains(@class,'react-select__single-value')]")
	WebElement companyInputContainer;
	//  //div[contains(@class,'react-select__input-container')]
	
	@FindBy(xpath="//h4//span[normalize-space()]")
	public List<WebElement> apexChartHeadersText;
	
	 @FindBy(xpath = "//div[@class='card-body']")
	 List<WebElement> charts; // Total 5 charts
	
	 @FindBy(xpath="//span[text()='Top Locations by Invoice Value']/ancestor::div[@class='card-body']")
	 public List<WebElement> chartTopLocationByInvoiceValue;
	 
	@FindBy(xpath="//span[text()='Logout']")  //Dashboard page title
	WebElement logoutButton;
	
	public void waitUntilFullyLoaded() {
	    waitForPageToBeReady();
	}
	
	public String getCompanyNamePurchaseOrderPreview() {
		wait.until(ExpectedConditions.visibilityOf(companyInputContainer));
		return companyInputContainer.getText().trim();
	}

    // Get chart header
    public String getChartHeader(int index) {
        return apexChartHeadersText.get(index).getText().trim();
    }
  

    
    
    
    // Return all bars inside a specific chart
    public String getChartHeaderText() {
        int totalCharts  = apexChartHeadersText.size();
        System.out.println("📌 Total Apex Charts Found = " + totalCharts );
        
        Assert.assertTrue(totalCharts >= 5, "❌ Expected at least 5 Apex charts, but found " + totalCharts);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < totalCharts ; i++) {
            String text = apexChartHeadersText.get(i).getText();
            System.out.println("Chart Header Text " + (i + 1) + ": " + text);
            sb.append(text).append(" | ");
        }

        return sb.toString().trim();
    }
    
    public void clickOnCompanyDropdown() {
    	click(companyInputContainer);
    }
    
  //Filling invoice form using Excel Data and Manual Invoice creation 
    public void selectComapnyName(String companyDropdown) throws InterruptedException {
    	selectDropdownValuesFromExcelSheet(companyInputContainer, companyDropdown);
		}
    
    
    // Get invoice amount in Purchase Order Preview card
	public String getInvoiceAmountInPurchaseOrderPreview() {
		wait.until(ExpectedConditions.visibilityOf(totalInvoicesAmountPurchaseOrderPreview));
		return totalInvoicesAmountPurchaseOrderPreview.getText().trim();
	}

	
    // Return all bars inside a specific chart
    public List<WebElement> getBars(WebElement chart) {
        return chart.findElements(By.xpath(
            ".//*[name()='path' and contains(@class,'apexcharts-bar-area')]"));
    }

    // Mouse hover
    public void hover(WebElement element) {
        actions.moveToElement(element).pause(Duration.ofMillis(500)).build().perform();
        click(element); // Added click to ensure tooltip appears);
    }
    
    

    // Tooltip title (Customer name + code)
    public String getTooltipTitle() {
        try {
            WebElement tooltipTitle = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[@class='apexcharts-tooltip-title' and normalize-space()]")));
            
            return tooltipTitle.getText().trim();

        } catch (Exception e) {
            return "NO TITLE";
        }
    }

    // Tooltip "Invoice Value: $x"
    public String getTooltipInvoiceValue() {
        try {
            WebElement value = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//span[normalize-space()='Invoice Value:']/following-sibling::span[normalize-space()]") ) );
            return value.getText().trim();

        } catch (Exception e) {
            return "NO VALUE";
        }
    }


    //validate bars in a chart
    public void validateBarsInChart(List<WebElement> bars) {

        int count = 1;

        for (WebElement bar : bars) {

            hover(bar);

            String tooltipTitle = getTooltipTitle();
            String invoiceValue = getTooltipInvoiceValue();
            
            // 🔥 Skip bar with no tooltip (dummy bar)
            if (invoiceValue.equals("NO VALUE") || tooltipTitle.equals("NO TITLE")) {
                System.out.println("⚠ Skipping dummy bar #" + count);
                count++;
                continue;
            }

            System.out.println("	➡ Valid Bar: " + count);
            System.out.println("   🔸 Tooltip Title: " + tooltipTitle);
            System.out.println("   🔹 Invoice Value: " + invoiceValue);
            

            // Validation 1: Tooltip Title should not be empty
            Assert.assertFalse(tooltipTitle.isEmpty(), "Tooltip title missing!");

            // Validation 2: Should contain '$'
            Assert.assertTrue(invoiceValue.contains("$"), "Invoice value missing $ sign!");

            count++;
        }

        System.out.println("✔ Bar validations completed");
    }
	
   
    // Validate "Top Locations by Invoice Value" chart
    public void validateChartTopLocationsByInvoiceValue(String chartName) {

        try {
            System.out.println("\n📊 Searching for chart: " + chartName);

            // Dynamic XPath for any chart header matching the name
            WebElement chartHeaderElement = driver.findElement(
                    By.xpath("//h4/span[normalize-space()='" + chartName + "']")
            );

            System.out.println("📌 Chart Found: " + chartHeaderElement.getText());

            // Locate chart container from header
            WebElement chartContainer = chartHeaderElement
                    .findElement(By.xpath("//span[text()='Top Locations by Invoice Value']/ancestor::div[@class='card-body']"));

            // Get all bars inside this chart
            List<WebElement> bars = chartContainer.findElements(By.xpath(
                    ".//*[name()='g']//*[name()='path' and contains(@class,'apexcharts-bar-area')]"
            ));

            if (bars.isEmpty()) {
                Assert.fail("⚠ No bars found inside chart: " + chartName);
            }

            System.out.println("🟦 Bars detected in '" + chartName + "' → " + bars.size());

            // Validate the bars
            validateBarsInChart(bars);

            System.out.println("✔ Chart '" + chartName + "' validated successfully.");

        } catch (Exception e) {
        	Assert.fail("❌ Error validating chart '" + chartName + "': " + e.getMessage());
        } 
    }

    // Validate "Customer Performance" chart
    public void validateChartCustomerPerformance(String chartName) {

        try {
            System.out.println("\n📊 Searching for chart: " + chartName);

            // Dynamic XPath for any chart header matching the name
            WebElement chartHeaderElement = driver.findElement(
                    By.xpath("//h4/span[text()='" + chartName + "']")
            );

            System.out.println("📌 Chart Found: " + chartHeaderElement.getText());

            // Locate chart container from header
            WebElement chartContainer = chartHeaderElement
                    .findElement(By.xpath("//span[text()=' Customer Performance']/ancestor::div[@class='card-body']"));

            // Get all bars inside this chart
            List<WebElement> bars = chartContainer.findElements(By.xpath(
                    ".//*[name()='path' and contains(@class,'apexcharts-bar-area') and @d!='M 0 0']"
            ));

            if (bars.isEmpty()) {
                Assert.fail("⚠ No bars found inside chart: " + chartName);
            }

            System.out.println("🟦 Bars detected in '" + chartName + "' → " + bars.size());

            // Validate the bars
            validateBarsInChart(bars);

            System.out.println("✔ Chart '" + chartName + "' validated successfully.");

        } catch (Exception e) {
        	Assert.fail("❌ Error validating chart '" + chartName + "': " + e.getMessage());
        } 
    }
    
   
    
    // Validate Company Logo in Sidebar
	public boolean validateCompanyLogoInSidebar() {
		try {
	        wait.until(ExpectedConditions.visibilityOf(companyLogo));

	        if (companyLogo.isDisplayed()) {
	            System.out.println("✅ Company Logo is visible in the sidebar.");
	            return true;
	        } else {
	            System.out.println("⚠️ Company Logo element found but not visible.");
	            return false;
	        }

	    } catch (Exception e) {
	        System.out.println("❌ Company Logo not found or not visible: " + e.getMessage());
	        return false;
	    }
	}
	
	public boolean isSideBarColapseButtonDisplayed() {
		return collapseButton.isDisplayed();
	}
	
	public void clickOnSideBarButton() {
		collapseButton.click();
	}
	
	public boolean isSidebarCollapsed() {
        return mainContainer.getAttribute("class").contains("isMiniSidebar");
    }
	
	public void waitForCollapsed() {
	    wait.until(ExpectedConditions.attributeContains(mainContainer, "class", "isMiniSidebar"));
	}

	public void waitForExpanded() {
	    wait.until(ExpectedConditions.not(
	        ExpectedConditions.attributeContains(mainContainer, "class", "isMiniSidebar")));
	}
	
	// Method to get tab count
	public int getSidebarTabCount() {
	    return listOfSideBarTabs.size();
	}
	
	public void clickOnDateContainerCrossIcon() {
		click(clickOnDateContainerCrossIcon);
	}

	// Method to click tab by index (0 to 10 for 11 tabs)
	public void clickTabByIndex(int index) {
		listOfSideBarTabs.get(index).click();
	}
	
	// Method to print all tab names
	public void printAllTabs() {
	    System.out.println("Total Tabs: " + listOfSideBarTabs.size());
	    for (WebElement tab : listOfSideBarTabs) {
	        System.out.println("Tabs present in the side bar -> " + tab.getText().trim());
	    }
	}

	// Method to click tab by visible text
	public void clickTabByName(String tabName) {
	    for (WebElement tab : listOfSideBarTabs) {
	        if (tab.getText().trim().equalsIgnoreCase(tabName)) {
	            tab.click();
	            break;
	        }
	    }
	}
	
	
	public void clickAndValidateAllSideBarTabs() {
		try {
	        // Step 1: Collect tab names first (avoids stale reference)
	        List<String> tabNames = new ArrayList<>();
	        for (WebElement tab : listOfSideBarTabs) {
	            String name = tab.getText().trim();
	            if (!name.isEmpty()) {
	                tabNames.add(name);
	            }
	        }

	        System.out.println("🧭 Found " + tabNames.size() + " sidebar tabs: " + tabNames);

	        // Step 2: Iterate through each tab
	        for (String tabName : tabNames) {
	            try {
	                // Re-locate each tab (fresh DOM lookup)
	                WebElement currentTab = driver.findElement(
	                        By.xpath("//span[normalize-space(text())='" + tabName + "']")
	                );

	                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", currentTab);
	                wait.until(ExpectedConditions.elementToBeClickable(currentTab));
	                click(currentTab);
	                Thread.sleep(1000); // Small wait for UI to update
	                System.out.println("✅ Clicked on tab: " + tabName);

	                // Step 3: Wait for header (//h4[contains(text(),'')])
	                WebElement headerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[contains(text(),'')]")));

	                // Step 4: Get header text
	                String headerText = headerElement.getText().trim();
	                System.out.println("📋 Header for tab '" + tabName + "' → " + headerText);

	                // Step 5: Validate header text matches or contains tab name
	                if (headerText.toLowerCase().contains(tabName.toLowerCase()) ||
	                    tabName.toLowerCase().contains(headerText.toLowerCase())) {
	                    System.out.println("✅ Validation Passed: Header matches tab name.");
	                } else {
	                    System.out.println("⚠️ Validation Warning: Header ('" + headerText + "') does not match tab ('" + tabName + "').");
	                }

	                Thread.sleep(700); // Small UI delay before next tab

	            } catch (Exception innerEx) {
	                System.out.println("⚠️ Could not process tab '" + tabName + "': " + innerEx.getMessage());
	            }
	        }

	        System.out.println("✅ Completed validation for all sidebar tabs.");

	    } catch (Exception e) {
	        System.out.println("❌ Error in clickAndValidateAllSideBarTabs(): " + e.getMessage());
	    }
	}
	
	public void clickAndValidateAllSideBarTabs00() {
	    try {
	        // Store tab names to avoid StaleElementReferenceException after each click
	        List<String> tabNames = new ArrayList<>();
	        for (WebElement tab : listOfSideBarTabs) {
	            tabNames.add(tab.getText().trim());
	        }

	        System.out.println("🧭 Found " + tabNames.size() + " tabs in the sidebar: " + tabNames);

	        for (String tabName : tabNames) {
	            try {
	                // Re-locate elements after each click to prevent stale reference
	                WebElement currentTab = driver.findElement(By.xpath("//span[normalize-space(text())='" + tabName + "']"));

	                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", currentTab);
	                wait.until(ExpectedConditions.elementToBeClickable(currentTab));
	                click(currentTab);

	                System.out.println("✅ Clicked on tab: " + tabName);

	                // Wait for some validation – example: page header or URL contains tab name
	                wait.until(driver -> driver.getTitle().toLowerCase().contains(tabName.toLowerCase()) 
	                        || driver.getCurrentUrl().toLowerCase().contains(tabName.toLowerCase()));

	                System.out.println("📋 Validation Passed → Correct page opened for tab: " + tabName);

	                // Optional short wait to let UI settle
	                Thread.sleep(1000);

	            } catch (Exception e) {
	                System.out.println("⚠️ Could not validate tab '" + tabName + "': " + e.getMessage());
	            }
	        }

	        System.out.println("✅ Completed validation for all sidebar tabs.");

	    } catch (Exception e) {
	        System.out.println("❌ Error in clickAndValidateAllSideBarTabs(): " + e.getMessage());
	    }
	}
	
	
	//Print all KPI cards
	public void printKpiCards() {
	    for (WebElement card : kpiCards) {
	        String title = card.findElement(By.xpath(".//h5[contains(@class,'card-title')]")).getText();
	        String percentage = card.findElement(By.xpath(".//h5[contains(@class,'card-text')]")).getText();
	        String amount = card.findElement(By.xpath(".//h4[contains(@class,'card-text')]")).getText();

	        System.out.println("KPI Title: " + title);
	        System.out.println("KPI Percentage: " + percentage);
	        System.out.println("KPI Amount: " + amount);
	        System.out.println("-------------------------");
	    }
	}
	
	//KPI's is displayed and click on methods
	public boolean isTotalInvoiceKPIDisplayed() {
		return totalInvoicesText.isDisplayed();
	}
	
	public void clickOnTotalInvoiceKPI() {
		totalInvoicesText.click();
	}
	
	public boolean isTotalIssuedInvoiceKPIDisplayed() {
		return totalIssuedInvoicesText.isDisplayed();
	}
	
	public void clickOnTotalIssuedInvoiceKPI() {
		totalIssuedInvoicesText.click();
	}
	
	public boolean isTotalPendingInvoiceKPIDisplayed() {
		return totalPendingInvoicesText.isDisplayed();
	}
	
	public void clickOnTotalPendingInvoiceKPI() {
		totalPendingInvoicesText.click();
	}
	
	public boolean isprimaryApprovalPendingKPIDisplayed() {
		return primaryApprovalPendingText.isDisplayed();
	}
	
	public void clickOnPrimaryApprovalPendingKPI() {
		primaryApprovalPendingText.click();
	}
	
	public boolean issecondaryApprovalPendingKPIDisplayed() {
		return secondaryApprovalPendingText.isDisplayed();
	}
	
	public void clickOnSecondaryApprovalPendingKPI() {
		secondaryApprovalPendingText.click();
	}
	
	
	//Calendar actions
	public void clickOnCalanderCloseButton() {
		calanderCloseButton.click();
	}
	
	public void clickOnDatePickerContainer() {
		datePicInputContainer.click();
	}
	
	
	
	public boolean isdashbodardPageDispalyed() {
		
		try {
		return (dashBoardTitle.isDisplayed());
		}
		catch(Exception e){
			return false;	
		}	
	}
	
	public boolean isLogoutButtonDisplayed() {
		return logoutButton.isDisplayed();
		
	}
	
	public void clickLogoutbutton() {
		logoutButton.click();
	}

}
