
package utilities;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import pageObjects.BasePage;

public class ConfirmationPopUpUtility extends BasePage{
	
	WebElement popupMsg;
	String actualMsg;
	
	
	public ConfirmationPopUpUtility(WebDriver driver) throws AWTException {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//div[@class='modal-content']//div[text()='Customer Setting Confirmation']")
	WebElement confirmSettingConfirmation;
	
	@FindBy(xpath="//div[text()='Confirm Change']")
	WebElement confirmChangeMessage;
	
	@FindBy(xpath="//div[text()='Are you sure you want to save the customer settings?']")
	WebElement confirmCustomerSettingChangeMessage;
	
	@FindBy(xpath= "//div[contains(@class,'justify-content-center modal-footer')]/button[(contains(text(), 'Cancel'))]")
	WebElement cancelButton;
	    
	@FindBy(xpath= "//div[contains(@class,'justify-content-center modal-footer')]/button[(contains(text(), 'Save'))]")
	WebElement saveButton;
	
	@FindBy(xpath="//div[@class='modal-content']//div[text()='Confirm Delete']")
	WebElement confirmDeletePopUp;
	
	@FindBy(xpath="//div[text()='Are you sure you want to delete?']")
	WebElement confirmDeleteMessage;
			
	@FindBy(xpath="//div[contains(@class,'justify-content')]//button[text()='Cancel']")
	WebElement confirmPopupCancelButton;
	
	@FindBy(xpath="//div[contains(@class,'justify-content')]//button[text()='Delete']")
	WebElement confirmPopupDeleteButton;
	
	@FindBy(xpath="//div[contains(@class,'justify-content-center')]//button[text()='Save']")
	WebElement confirmPopupSaveButton;
	
	@FindBy(xpath="//div[contains(@class,'justify-content')]//button[text()='Close']")
	WebElement confirmPopupCloseButton;
	
	@FindBy(xpath="//div[@class='modal-content']")
	WebElement confirmPopUp;
	
	@FindBy(xpath="//div[@class='text-center px-4 pt-4 modal-body']")
	WebElement copyRateByConfirmPopUp;
	
	@FindBy(xpath="//div[text()='Confirm Action']")
	WebElement copyRateByConfirmActionMessage;
	
	@FindBy(xpath="//div[text()='Are you sure you want to proceed?']")
	WebElement copyRateByConfirmProceedPopUpMessage;
	
	@FindBy(xpath="//div[contains(@class,'justify-content-center')]//button[text()='Cancel']")
	WebElement copyRateByConfirmCancelButton;
	
	@FindBy(xpath="//div[contains(@class,'justify-content-center')]//button[text()='Confirm']")
	WebElement copyRateByConfirmConfirmButton;
	
	
	
	//Get Copy Rate By Confirmation popUp message
	public boolean validateCopyRateByConfirmPopUpMessage() {
		wait.until(ExpectedConditions.visibilityOf(copyRateByConfirmProceedPopUpMessage));
		return copyRateByConfirmProceedPopUpMessage.isDisplayed();
	}
	
	public void clickOnCopyRateByConfirmPopupCancelButton() {
		click(copyRateByConfirmCancelButton);
	}
	
	public void clickOnCopyRateByConfirmPopupConfirmButton() {
		click(copyRateByConfirmConfirmButton);
	}
	
	
	//Confirmation popUp displayed
	public boolean validateConfirmationPopupDisplayed() {
		wait.until(ExpectedConditions.visibilityOf(confirmPopUp));
		return confirmPopUp.isDisplayed();
	}
	
	public void waitForConfirmPopupToBeLoad() {
    	wait.until(ExpectedConditions.visibilityOf(confirmPopUp));
    }
	
	public void waitForDeletePopupToBeLoad() {
		wait.until(ExpectedConditions.visibilityOf(confirmDeletePopUp));
	}
	
	public void validateSaveConfirmPopupFields() {
		Assert.assertTrue(confirmPopUp.isDisplayed(), "Confirm Change Popup is not displayed");
		Assert.assertTrue(confirmChangeMessage.isDisplayed(), "Confirm Change Message is not displayed");
		Assert.assertTrue(confirmPopupCancelButton.isDisplayed(), "Confirm Change Cancel Button is not displayed");
		Assert.assertTrue(confirmPopupSaveButton.isDisplayed(), "Confirm Change Save Button is not displayed");
	}
	
	public void validateDeleteConfirmPopupFields() {
		Assert.assertTrue(confirmDeletePopUp.isDisplayed(), "Confirm Delete Popup is not displayed");
		Assert.assertTrue(confirmDeleteMessage.isDisplayed(), "Confirm Delete Message is not displayed");
		Assert.assertTrue(confirmPopupCancelButton.isDisplayed(), "Confirm Delete Cancel Button is not displayed");
		Assert.assertTrue(confirmPopupDeleteButton.isDisplayed(), "Confirm Delete Delete Button is not displayed");
	}
	
	public void validateSaveConfirmPopupFieldsOnCustomerSettings() {
		Assert.assertTrue(confirmPopUp.isDisplayed(), "Confirm Popup is not displayed");
		Assert.assertTrue(confirmSettingConfirmation.isDisplayed(), "Confirm Setting Confirmation text is not displayed");
		Assert.assertTrue(confirmCustomerSettingChangeMessage.isDisplayed(), "Confirm Change Message is not displayed");
		Assert.assertTrue(confirmPopupCancelButton.isDisplayed(), "Confirm Cancel Button is not displayed");
		Assert.assertTrue(confirmPopupSaveButton.isDisplayed(), "Confirm Save Button is not displayed");
	}
	
	public void validateConfirmPopupTextsOnCustomerSettingsFields() {
		Assert.assertEquals(confirmSettingConfirmation.getText(),"Customer Setting Confirmation", "Confirm Setting Confirmation text is not displayed");
		Assert.assertEquals(confirmCustomerSettingChangeMessage.getText(),"Are you sure you want to save the customer settings?", "Confirm Change Message is not displayed");
		Assert.assertEquals(confirmPopupCancelButton.getText(),"Cancel", "Cancel Button text is not macthed");
		Assert.assertEquals(confirmPopupSaveButton.getText(),"Save", "Save Button is not matched");
	}
	
	public void validateConfirmPopupTextsOnCopyRateByFields() {
		Assert.assertEquals(copyRateByConfirmActionMessage.getText(),"Confirm Action", "Confirm Action text is not displayed");
		Assert.assertEquals(copyRateByConfirmProceedPopUpMessage.getText(),"Are you sure you want to proceed?", "Confirm proceed Message is not displayed");
		Assert.assertEquals(copyRateByConfirmCancelButton.getText(),"Cancel", "Cancel Button text is not macthed");
		Assert.assertEquals(copyRateByConfirmConfirmButton.getText(),"Confirm", "Confirm Button is not matched");
	}
	
	public void clickOnConfirmPopupCancelButton() {
		click(confirmPopupCancelButton);
	}
	
	public void clickOnConfirmPopupSaveButton() {
		click(confirmPopupSaveButton);
	}
	
	public void clickOnConfirmPopupDeleteButton() {
		click(confirmPopupDeleteButton);
	}
	
	public void clickOnConfirmPopupCloseButton() {
		click(confirmPopupCloseButton);
	}
	
	
	 public void validateErrorPopupMessage(String expectedText) {
	        // This XPath will match any popup that has the given message text
	        String dynamicXpath = String.format(
	            "//div[@role='status' and contains(normalize-space(.), '%s')]",
	            expectedText
	        );

	        try {
	            // Wait for the element to appear and be visible
	            popupMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(dynamicXpath)));
	            actualMsg = popupMsg.getText();
	            System.out.println("Error Popup Message: " + actualMsg);
	            
	            Assert.assertTrue(actualMsg.contains(expectedText),
	                "Expected text not found!\nExpected: " + expectedText + "\nActual: " + actualMsg);
	            
	        } catch (Exception e) {
	            Assert.fail("Error popup not found or not visible after Submit: " + e.getMessage());
	        }
	    }
	 
	 public void validateConfirmPopupMessage(String expectedText) {
	        // This XPath will match any popup that has the given message text
	        String dynamicXpath = String.format(
	            "//div[@role='status' and contains(normalize-space(.), '%s')]", expectedText );

	        try {
	            // Wait for the element to appear and be visible
	            popupMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(dynamicXpath)));
	            actualMsg = popupMsg.getText();
	            System.out.println("Success Popup Message: " + actualMsg);
	            
	            Assert.assertTrue(actualMsg.contains(expectedText), "Group \nExpected: " + expectedText + "\nActual: " + actualMsg);
	            
	        } catch (Exception e) {
	            Assert.fail("Error popup not found or not visible after Submit: " + e.getMessage());
	        }
	    }
	
	 
	// Confirm Save button click
		public void clickOnSaveButton() {
		    try {
		        wait.until(ExpectedConditions.elementToBeClickable(saveButton)); // Wait until popup is visible
		        if (saveButton.isDisplayed()) {
		        	click(saveButton);
		            System.out.println("Save button clicked on confirmation popup.");
		        }
		    } catch (Exception e) {
		        System.out.println("Save popup not displayed: " + e.getMessage());
		    }
		}
	    
	    
		// Cancel button click
		public void clickOnCancelButton() {
		    try {
		        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)); // Wait until popup is visible
		        if (cancelButton.isDisplayed()) {
		            cancelButton.click();
		            System.out.println("Cancel button clicked on confirmation popup.");
		        }
		    } catch (Exception e) {
		        System.out.println("Cancel popup not displayed: " + e.getMessage());
		    }
		}
	 

}

