package com.saucedemo.pages;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

/**
 * Login Page Object - handles all login page interactions
 */
public class LoginPage extends BasePage {

    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    // XPath Locators
    private static final String USERNAME_INPUT = "//input[@id='user-name']";
    private static final String PASSWORD_INPUT = "//input[@id='password']";
    private static final String LOGIN_BUTTON = "//input[@id='login-button']";
    private static final String ERROR_MESSAGE = "//h3[@data-test='error']";
    private static final String ERROR_BUTTON = "//button[@class='error-button']";

    private static final String BASE_URL = "https://www.saucedemo.com/";

    public LoginPage(WebDriver driver) {
        super(driver);
        logger.info("LoginPage initialized");
    }

    // Given - BDD style methods
    public LoginPage givenIAmOnLoginPage() {
        logger.info("GIVEN: I am on the login page");
        driver.get(BASE_URL);
        return this;
    }

    // When - BDD style methods
    public LoginPage whenIEnterUsername(String username) {
        logger.info("WHEN: I enter username: {}", username);
        type(USERNAME_INPUT, username);
        return this;
    }

    public LoginPage whenIEnterPassword(String password) {
        logger.info("WHEN: I enter password: {}", password);
        type(PASSWORD_INPUT, password);
        return this;
    }

    public LoginPage whenIClearUsername() {
        logger.info("WHEN: I clear username field");
        clear(USERNAME_INPUT);
        return this;
    }

    public LoginPage whenIClearPassword() {
        logger.info("WHEN: I clear password field");
        clear(PASSWORD_INPUT);
        return this;
    }

    public LoginPage whenIClickLoginButton() {
        logger.info("WHEN: I click login button");
        click(LOGIN_BUTTON);
        return this;
    }

    // Then - BDD style methods
    public String thenGetErrorMessage() {
        try {
            // Wait for the error message to be visible
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ERROR_MESSAGE)));
            String errorMessage = getText(ERROR_MESSAGE);
            logger.info("THEN: Error message is: {}", errorMessage);
            return errorMessage;
        } catch (Exception e) {
            logger.error("Error message not found: {}", e.getMessage());
            // Take a screenshot for debugging
            String screenshotPath = takeScreenshot("error_message_not_found");
            logger.info("Screenshot saved to: {}", screenshotPath);
            throw new AssertionError("Error message not found on the page. Check logs for screenshot.");
        }
    }

    public boolean thenErrorIsDisplayed() {
        try {
            return isDisplayed(ERROR_MESSAGE);
        } finally {
            logger.info("THEN: Error is displayed: {}", isDisplayed(ERROR_MESSAGE));
        }
    }

    private String takeScreenshot(String testName) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String fileName = testName + "_" + System.currentTimeMillis() + ".png";
            File targetFile = new File("screenshots/" + fileName);
            FileUtils.copyFile(screenshot, targetFile);
            return targetFile.getAbsolutePath();
        } catch (Exception e) {
            logger.error("Failed to take screenshot: {}", e.getMessage());
            return "Failed to save screenshot: " + e.getMessage();
        }
    }

    // Combined actions
    public LoginPage enterCredentials(String username, String password) {
        whenIEnterUsername(username);
        whenIEnterPassword(password);
        return this;
    }

    public LoginPage clearAllFields() {
        whenIClearUsername();
        whenIClearPassword();
        return this;
    }

    public DashboardPage loginAs(String username, String password) {
        givenIAmOnLoginPage();
        whenIEnterUsername(username);
        whenIEnterPassword(password);
        whenIClickLoginButton();
        logger.info("Login performed, returning DashboardPage");
        return new DashboardPage(driver);
    }
}