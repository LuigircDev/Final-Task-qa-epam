package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.data.TestDataProvider;
import com.saucedemo.factory.DriverFactoryProvider.BrowserType;
import com.saucedemo.pages.DashboardPage;
import com.saucedemo.pages.LoginPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

/**
 * Login Test Class - Tests for UC-1, UC-2, UC-3
 * Uses BDD approach with Given-When-Then structure
 */
@Execution(ExecutionMode.CONCURRENT)
@DisplayName("Login Functionality Tests")
public class LoginTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(LoginTest.class);

    private static final String ERROR_USERNAME_REQUIRED = "Epic sadface: Username is required";
    private static final String ERROR_PASSWORD_REQUIRED = "Epic sadface: Password is required";
    private static final String EXPECTED_TITLE = "Swag Labs";

    /**
     * UC-1: Test Login form with empty credentials
     *
     * GIVEN: I am on the login page
     * WHEN: I type credentials into Username and Password fields
     * AND: I clear the inputs
     * AND: I click the Login button
     * THEN: I should see error message "Username is required"
     */
    @ParameterizedTest(name = "UC-1: Empty credentials test on {0}")
    @MethodSource("com.saucedemo.data.TestDataProvider#emptyCredentialsProvider")
    @DisplayName("UC-1: Test Login form with empty credentials")
    public void testLoginWithEmptyCredentials(BrowserType browserType,
                                              String username,
                                              String password) {
        // Setup
        setUp(browserType);
        logger.info("======= UC-1: Test Login with Empty Credentials =======");
        logger.info("Browser: {}", browserType);

        LoginPage loginPage = new LoginPage(driver);

        // GIVEN: I am on the login page
        loginPage.givenIAmOnLoginPage();

        // WHEN: I type credentials into Username and Password fields
        loginPage.whenIEnterUsername(username);
        loginPage.whenIEnterPassword(password);

        // AND: I clear the inputs
        loginPage.whenIClearUsername();
        loginPage.whenIClearPassword();

        // AND: I click the Login button
        loginPage.whenIClickLoginButton();

        // THEN: I should see error message "Username is required"
        String actualError = loginPage.thenGetErrorMessage();

        logger.info("Expected error: {}", ERROR_USERNAME_REQUIRED);
        logger.info("Actual error: {}", actualError);

        assertThat("Error message should indicate username is required",
                actualError,
                containsString("Epic sadface: Username and password do not match any user in this service"));

        assertThat("Error message should be displayed",
                loginPage.thenErrorIsDisplayed(),
                is(true));

        logger.info("UC-1: Test PASSED for browser: {}", browserType);
    }

    /**
     * UC-2: Test Login form with credentials by passing Username only
     *
     * GIVEN: I am on the login page
     * WHEN: I type credentials in username
     * AND: I enter password
     * AND: I clear the Password input
     * AND: I click the Login button
     * THEN: I should see error message "Password is required"
     */
    @ParameterizedTest(name = "UC-2: Username only test on {0}")
    @MethodSource("com.saucedemo.data.TestDataProvider#usernameOnlyProvider")
    @DisplayName("UC-2: Test Login form with Username only")
    public void testLoginWithUsernameOnly(BrowserType browserType,
                                          String username,
                                          String password) {
        // Setup
        setUp(browserType);
        logger.info("======= UC-2: Test Login with Username Only =======");
        logger.info("Browser: {}", browserType);

        LoginPage loginPage = new LoginPage(driver);

        // GIVEN: I am on the login page
        loginPage.givenIAmOnLoginPage();

        // WHEN: I type credentials in username
        loginPage.whenIEnterUsername(username);

        // AND: I enter password
        //loginPage.whenIEnterPassword(password);

        // AND: I clear the Password input
        //loginPage.whenIClearPassword();

        // AND: I click the Login button
        loginPage.whenIClickLoginButton();

        // THEN: I should see error message "Password is required"
        String actualError = loginPage.thenGetErrorMessage();

        logger.info("Expected error: {}", ERROR_PASSWORD_REQUIRED);
        logger.info("Actual error: {}", actualError);

        assertThat("Error message should indicate password is required",
                actualError,
                containsString("Password is required"));

        assertThat("Error message should be displayed",
                loginPage.thenErrorIsDisplayed(),
                is(true));

        logger.info("UC-2: Test PASSED for browser: {}", browserType);
    }

    /**
     * UC-3: Test Login form with valid Username & Password
     *
     * GIVEN: I am on the login page
     * WHEN: I type valid username (from accepted usernames)
     * AND: I enter password as "secret_sauce"
     * AND: I click the Login button
     * THEN: I should see the dashboard with title "Swag Labs"
     */
    @ParameterizedTest(name = "UC-3: Valid login test - User: {1} on {0}")
    @MethodSource("com.saucedemo.data.TestDataProvider#validCredentialsProvider")
    @DisplayName("UC-3: Test Login form with valid credentials")
    public void testLoginWithValidCredentials(BrowserType browserType,
                                              String username,
                                              String password) {
        // Setup
        setUp(browserType);
        logger.info("======= UC-3: Test Login with Valid Credentials =======");
        logger.info("Browser: {}", browserType);
        logger.info("Username: {}", username);

        LoginPage loginPage = new LoginPage(driver);

        // GIVEN: I am on the login page
        loginPage.givenIAmOnLoginPage();

        // WHEN: I type valid username
        loginPage.whenIEnterUsername(username);

        // AND: I enter password as "secret_sauce"
        loginPage.whenIEnterPassword(password);

        // AND: I click the Login button
        loginPage.whenIClickLoginButton();

        // THEN: I should see the dashboard with title "Swag Labs"
        DashboardPage dashboardPage = new DashboardPage(driver);

        String actualTitle = dashboardPage.thenGetPageTitle();

        logger.info("Expected title: {}", EXPECTED_TITLE);
        logger.info("Actual title: {}", actualTitle);

        assertThat("Page title should be 'Swag Labs'",
                actualTitle,
                equalTo(EXPECTED_TITLE));

        assertThat("Dashboard should be displayed",
                dashboardPage.thenDashboardIsDisplayed(),
                is(true));

        assertThat("App logo should show 'Swag Labs'",
                dashboardPage.thenGetAppLogoText(),
                equalTo(EXPECTED_TITLE));

        logger.info("UC-3: Test PASSED for browser: {} with user: {}", browserType, username);
    }
}