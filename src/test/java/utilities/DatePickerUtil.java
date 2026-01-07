package utilities;

import java.awt.AWTException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import pageObjects.BasePage;

public class DatePickerUtil extends BasePage {
	
    public DatePickerUtil(WebDriver driver) throws AWTException {
    	super(driver);
       
    }
	 
	// Locators (adjust according to your HTML)
    
    @FindBy(xpath= "//input[@placeholder='MM/DD/YYYY']")
    WebElement datePicInputContainer;
   
    @FindBy (xpath= "//div[contains(@class,'react-datepicker__current-month')]")
    WebElement actualMonthAndYear;
    
	@FindBy(xpath="//div[@class='react-datepicker__header ']/div[contains(@class,'current-month react-datepicker')]")
	WebElement monthYearLabel;
	
	@FindBy(xpath="//button[@aria-label='Next Month']]")
	WebElement nextButton;   // -> button
	
	@FindBy(xpath="//button[@aria-label='Previous Month']")
	WebElement  previousButton;		  // <- button
	
	@FindBy(xpath="//span[@class='react-datepicker__year-read-view--selected-year']")
	WebElement currentYear;
	
	@FindBy(xpath="//div[@class='react-datepicker__week']//div[@role='option']")
	WebElement date;
	
	@FindBy(xpath = "//div[@class='react-datepicker__month']//div[contains(@class,'react-datepicker__day') and not(contains(@class,'outside-month'))]")
    private List<WebElement> dateCells;
	
	
	 // ----------Customer Setup - Setting Calendar LOCATORS ---------- //

    @FindBy(xpath = "//div[contains(@class, 'justify-content-between')]//h4")
    private WebElement yearHeader;
    
    @FindBy(xpath = "//button[@data-testid='chevronLeft']")
    private WebElement previousYearButton;

    @FindBy(xpath = "//button[@data-testid='chevronRight']")
    private WebElement nextYearButton;

    @FindBy(xpath = "//div[@class='dropdown']/strong/h3")
    private WebElement yearDropdown;

    @FindBy(xpath = "//div[contains(@class,'year-dropdown-scroll dropdown-menu show')]/button")
    private List<WebElement> yearDropdownItems;

    // All date elements across all months
    @FindBy(xpath = "//div[@class='calender-table']/table//td//div[contains(@class,'text-center fw-semibold')]")
    private List<WebElement> allDateButtons;
    
    
    
    // Methods for interacting with the date picker in Customer Setup - Setting Calendar
    
    /** Get the current calendar year visible */
    public int getDisplayedYear() {
        String year = yearHeader.getText().trim();
        return Integer.parseInt(year);
    }

    /** Navigate calendar to a specific year */
    public void selectYear(int targetYear) {
        int currentYear = getDisplayedYear();

        while (currentYear != targetYear) {
            if (targetYear < currentYear) {
                click(previousYearButton);
            } else {
                click(nextYearButton);
            }
            currentYear = getDisplayedYear();
        }
    }
    
    /** Open year dropdown and select a year */
    public void selectYearFromDropdown(int targetYear) {
        click(yearDropdown);
        for (WebElement year : yearDropdownItems) {
            if (year.getText().trim().equals(String.valueOf(targetYear))) {
                click(year);
                break;
            }
        }
    }
    
    /** Check if a date is enabled (clickable) */
    public boolean isDateEnabled(String day) {
        WebElement date = driver.findElement( By.xpath("//div[normalize-space()='" + day + "']"));
        return date.isEnabled();
    }

    /** Select a date only if it is enabled */
    public void selectDate(String day) {
        WebElement date = driver.findElement( By.xpath("//div[normalize-space()='" + day + "']"));

        Assert.assertTrue(date.isEnabled(), "❌ ERROR: Trying to click disabled past date: " + day);
        click(date);
        System.out.println("✔ Selected date: " + day);
    }

    /** Validates: Today + future = enabled, Past = disabled */
    public void validateDateStates() {
        LocalDate today = LocalDate.now();
        int currentDay = today.getDayOfMonth();
        int currentMonth = today.getMonthValue();

        for (WebElement dateElement : allDateButtons) {

            String dayTxt = dateElement.getText().trim();
            if (dayTxt.isEmpty()) continue;

            int day = Integer.parseInt(dayTxt);

            boolean enabled = dateElement.isEnabled();

            if (day < currentDay && currentMonth == today.getMonthValue()) {
                Assert.assertFalse(enabled, "❌ Past date is enabled: " + day);
            } else {
                Assert.assertTrue(enabled, "❌ Future date is disabled: " + day);
            }
        }

        System.out.println("✔ All date states validated successfully");
    }

    /** Select any future date automatically */
    public void selectNextAvailableDate() {
        for (WebElement date : allDateButtons) {
            if (date.isEnabled()) {
                click(date);
                System.out.println("✔ Selected first enabled date: " + date.getText());
                return;
            }
        }
        Assert.fail("❌ No enabled dates found!");
    }
    
    
    
    
    
    
    //methods for interacting with the date picker in other modules
    
    // DateTimeFormatter for parsing month and year
	
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);

	// 🔹 Click on Date Picker Input Container to open the calendar
	public void clickOnDatePickerContainer() {
		wait.until(ExpectedConditions.elementToBeClickable(datePicInputContainer));
		click(datePicInputContainer);
	}
	
	 public void clickNextMonth() {
	        nextButton.click();
	    }

	    // 🔹 Click Previous
	    public void clickPreviousMonth() {
	        previousButton.click();
	    }

	    // 🔹 Select Single Date
	    public void selectDate(String monthYear, String day) {
	        navigateToMonth(monthYear);
	        selectDay(day);
	        System.out.println("Selected single date: " + day + " " + monthYear);
	    }

	    // 🔹 Select Date Range (start → end)
	    public void selectDateRange(String startMonthYear, String startDay, 
	                                String endMonthYear, String endDay) {
	        // Select Start Date
	        navigateToMonth(startMonthYear);
	        selectDay(startDay);

	        // Select End Date
	        navigateToMonth(endMonthYear);
	        selectDay(endDay);

	        System.out.println("Selected range: " + startDay + " " + startMonthYear 
	                           + " → " + endDay + " " + endMonthYear);
	    }

	    // 🔹 Internal method: Navigate until correct month-year is displayed
	    private void navigateToMonth(String targetMonthYear) {
	        int maxTries = 24;
	        int attempts = 0;

	        while (true) {
	            String currentMonthYear = actualMonthAndYear.getText().trim();
	            YearMonth current = YearMonth.parse(currentMonthYear, formatter);
	            YearMonth target = YearMonth.parse(targetMonthYear, formatter);

	            if (current.equals(target)) break;

	            attempts++;
	            if (attempts > maxTries) {
	                throw new RuntimeException("Unable to reach target month: " + targetMonthYear);
	            }

	            if (current.isBefore(target)) {
	                clickNextMonth();
	            } else {
	                clickPreviousMonth();
	            }
	        }
	    }

	    // 🔹 Internal method: Select a single day from current visible month
	    private void selectDay(String day) {
	        for (WebElement dt : dateCells) {
	            if (dt.getText().equals(day)) {
	                dt.click();
	                return;
	            }
	        }
	        throw new RuntimeException("Day " + day + " not found in current month view");
	    }
	

}


