package com.saucedemo.data;

import com.saucedemo.factory.DriverFactoryProvider.BrowserType;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

/**
 * Test Data Provider
 * Provides test data for parameterized tests
 */
public class TestDataProvider {

    // ==================== Constants ====================
    public static final String VALID_PASSWORD = "secret_sauce";
    public static final String EXPECTED_TITLE = "Swag Labs";

    // Valid usernames from saucedemo.com
    public static final String STANDARD_USER = "standard_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String PROBLEM_USER = "problem_user";
    public static final String PERFORMANCE_USER = "performance_glitch_user";
    public static final String ERROR_USER = "error_user";
    public static final String VISUAL_USER = "visual_user";

    // ==================== Data Providers ====================

    /**
     * UC-1: Provides test data for empty credentials test
     * Parameters: browserType, usernameToType, passwordToType
     */
    public static Stream<Arguments> emptyCredentialsProvider() {
        return Stream.of(
                Arguments.of(BrowserType.CHROME, "testuser", "testpass"),
                Arguments.of(BrowserType.EDGE, "testuser", "testpass")
        );
    }

    /**
     * UC-2: Provides test data for username only test
     * Parameters: browserType, username, passwordToType
     */
    public static Stream<Arguments> usernameOnlyProvider() {
        return Stream.of(
                Arguments.of(BrowserType.CHROME, STANDARD_USER, VALID_PASSWORD),
                Arguments.of(BrowserType.EDGE, STANDARD_USER, VALID_PASSWORD)
        );
    }

    /**
     * UC-3: Provides test data for valid credentials test
     * Parameters: browserType, username, password
     */
    public static Stream<Arguments> validCredentialsProvider() {
        return Stream.of(
                // Chrome tests
                Arguments.of(BrowserType.CHROME, STANDARD_USER, VALID_PASSWORD),
                Arguments.of(BrowserType.CHROME, VISUAL_USER, VALID_PASSWORD),
                // Edge tests
                Arguments.of(BrowserType.EDGE, STANDARD_USER, VALID_PASSWORD),
                Arguments.of(BrowserType.EDGE, VISUAL_USER, VALID_PASSWORD)
        );
    }

    /**
     * Provides only Edge browser for quick testing
     */
    public static Stream<Arguments> edgeOnlyProvider() {
        return Stream.of(
                Arguments.of(BrowserType.EDGE, STANDARD_USER, VALID_PASSWORD)
        );
    }

    /**
     * Provides only Chrome browser for quick testing
     */
    public static Stream<Arguments> chromeOnlyProvider() {
        return Stream.of(
                Arguments.of(BrowserType.CHROME, STANDARD_USER, VALID_PASSWORD)
        );
    }
}