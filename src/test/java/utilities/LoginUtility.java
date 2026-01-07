package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class LoginUtility {

    private WebDriver driver;

    public LoginUtility(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void performLogin() {

        try {
            if (isAlreadyLoggedIn()) {
                BaseClass.logger.info("Already logged in → skipping login.");
                return;
            }

            LoginPage lp = new LoginPage(driver);

            lp.enterEmailId(BaseClass.prop.getProperty("emailID"));
            lp.enterPassword(BaseClass.prop.getProperty("password"));
            lp.clickRememberMe();
            lp.clickOnSubmitButton();

            BaseClass.logger.info("Login performed successfully.");

        } catch (Exception e) {
            Assert.fail("Login failed: " + e.getMessage());
        }
    }

    private boolean isAlreadyLoggedIn() {
        try {
            return driver.findElement(By.xpath("//span[text()='Logout']")).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
