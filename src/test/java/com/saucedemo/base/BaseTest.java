package com.saucedemo.base;

import com.saucedemo.decorator.LoggingWebDriver;
import com.saucedemo.factory.AbstractDriverFactory;
import com.saucedemo.factory.DriverFactoryProvider;
import com.saucedemo.factory.DriverFactoryProvider.BrowserType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;

/**
 * Base Test class with common test setup and teardown
 */
public abstract class BaseTest {

    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected WebDriver driver;
    protected BrowserType browserType;

    protected void setUp(BrowserType browserType) {
        this.browserType = browserType;
        logger.info("========================================");
        logger.info("Setting up test with browser: {}", browserType);
        logger.info("========================================");

        AbstractDriverFactory factory = DriverFactoryProvider.getFactory(browserType);
        WebDriver baseDriver = factory.createDriver();

        // Apply Decorator Pattern for logging
        this.driver = new LoggingWebDriver(baseDriver);

        logger.info("WebDriver initialized successfully for: {}", browserType);
    }

    @AfterEach
    public void tearDown() {
        logger.info("========================================");
        logger.info("Tearing down test");
        logger.info("========================================");
        if (driver != null) {
            driver.quit();
            logger.info("WebDriver closed successfully");
        }
    }
}