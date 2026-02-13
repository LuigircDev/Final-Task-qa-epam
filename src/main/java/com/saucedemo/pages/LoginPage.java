package com.saucedemo.pages;

import com.saucedemo.adapter.WebDriverAdapter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Login Page Object
 *
 * Responsibilities:
 * - Encapsulate login page elements
 * - Provide BDD-style methods for login actions
 */
public class LoginPage extends BasePage {

    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    // Locators
    private static final String USERNAME_INPUT = "//input[@id='user-name']";
    private static final String PASSWORD_INPUT = "//input[@id='password']";
    private static final String LOGIN_BUTTON = "//input[@id='login-button']";
    private static final String ERROR_MESSAGE = "//h3[@data-test='error']";
    private static final String BASE_URL = "https://www.saucedemo.com/";

    public LoginPage(WebDriverAdapter adapter) {
        super(adapter);
        logger.info("LoginPage initialized");
    }

    // ==================== GIVEN ====================

    public LoginPage givenIAmOnLoginPage() {
        logger.info("GIVEN: I am on the login page");
        adapter.navigateTo(BASE_URL);
        return this;
    }

    // ==================== WHEN ====================

    public LoginPage whenIEnterUsername(String username) {
        logger.info("WHEN: I enter username: {}", username);
        adapter.type(USERNAME_INPUT, username);
        return this;
    }

    public LoginPage whenIEnterPassword(String password) {
        logger.info("WHEN: I enter password: ****");
        adapter.type(PASSWORD_INPUT, password);
        return this;
    }

    public LoginPage whenIClearUsername() {
        logger.info("WHEN: I clear username field");
        adapter.clear(USERNAME_INPUT);
        return this;
    }

    public LoginPage whenIClearPassword() {
        logger.info("WHEN: I clear password field");
        adapter.clear(PASSWORD_INPUT);
        return this;
    }

    public LoginPage whenIClickLoginButton() {
        logger.info("WHEN: I click login button");
        adapter.click(LOGIN_BUTTON);
        return this;
    }

    // ==================== THEN ====================

    public String thenGetErrorMessage() {
        String error = adapter.getText(ERROR_MESSAGE);
        logger.info("THEN: Error message: {}", error);
        return error;
    }

    public boolean thenErrorIsDisplayed() {
        boolean displayed = adapter.isDisplayed(ERROR_MESSAGE);
        logger.info("THEN: Error displayed: {}", displayed);
        return displayed;
    }
}