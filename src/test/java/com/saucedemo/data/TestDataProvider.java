package com.saucedemo.data;

import com.saucedemo.factory.DriverFactoryProvider.BrowserType;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

/**
 * Test Data Provider for parameterized tests
 */
public class TestDataProvider {

    // Valid usernames from saucedemo.com
    public static final String[] VALID_USERNAMES = {
            "standard_user",
            "problem_user",
            "performance_glitch_user",
            "error_user",
            "visual_user"
    };

    public static final String VALID_PASSWORD = "secret_sauce";
    public static final String EXPECTED_TITLE = "Swag Labs";

    /**
     * Provides browser types for parallel execution
     */
    public static Stream<Arguments> browserProvider() {
        return Stream.of(
                Arguments.of(BrowserType.CHROME),
                Arguments.of(BrowserType.EDGE)
        );
    }

    /**
     * Provides test data for UC-1: Empty credentials test
     * Parameters: browser, username to type, password to type
     */
    public static Stream<Arguments> emptyCredentialsProvider() {
        return Stream.of(
                Arguments.of(BrowserType.CHROME, "testuser", "testpass"),
                Arguments.of(BrowserType.EDGE, "testuser", "testpass")
        );
    }

    /**
     * Provides test data for UC-2: Username only test
     * Parameters: browser, username
     */
    public static Stream<Arguments> usernameOnlyProvider() {
        return Stream.of(
                Arguments.of(BrowserType.CHROME, "standard_user", "secret_sauce"),
                Arguments.of(BrowserType.EDGE, "standard_user", "secret_sauce")
        );
    }

    /**
     * Provides test data for UC-3: Valid credentials test
     * Parameters: browser, username, password
     */
    public static Stream<Arguments> validCredentialsProvider() {
        return Stream.of(
                Arguments.of(BrowserType.CHROME, "standard_user", VALID_PASSWORD),
                Arguments.of(BrowserType.EDGE, "standard_user", VALID_PASSWORD),
                Arguments.of(BrowserType.CHROME, "problem_user", VALID_PASSWORD),
                Arguments.of(BrowserType.EDGE, "problem_user", VALID_PASSWORD),
                Arguments.of(BrowserType.CHROME, "visual_user", VALID_PASSWORD),
                Arguments.of(BrowserType.EDGE, "visual_user", VALID_PASSWORD)
        );
    }
}