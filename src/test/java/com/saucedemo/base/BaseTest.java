package com.saucedemo.base;

import com.saucedemo.adapter.WebDriverAdapter;
import com.saucedemo.decorator.LoggingWebDriver;
import com.saucedemo.factory.AbstractDriverFactory;
import com.saucedemo.factory.DriverFactoryProvider;
import com.saucedemo.factory.DriverFactoryProvider.BrowserType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;

/**
 * Base Test Class
 *
 * Responsibilities:
 * - Create WebDriver using Factory pattern
 * - Apply Decorator for logging
 * - Create WebDriverAdapter for Page Objects
 * - Handle teardown
 */
public abstract class BaseTest {

    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    protected WebDriver driver;
    protected WebDriverAdapter adapter;

    /**
     * Sets up test environment
     * Creates: Factory -> WebDriver -> Decorator -> Adapter
     */
    protected void setUp(BrowserType browserType) {
        logger.info("========================================");
        logger.info("Setting up test with browser: {}", browserType);
        logger.info("========================================");

        // 1. Factory creates WebDriver
        AbstractDriverFactory factory = DriverFactoryProvider.getFactory(browserType);
        WebDriver baseDriver = factory.createDriver();

        // 2. Decorator adds logging
        this.driver = new LoggingWebDriver(baseDriver);

        // 3. Adapter simplifies interface for Page Objects
        this.adapter = new WebDriverAdapter(driver);

        logger.info("Setup complete - Driver and Adapter ready");
    }

    @AfterEach
    public void tearDown() {
        logger.info("========================================");
        logger.info("Tearing down test");
        logger.info("========================================");
        if (driver != null) {
            driver.quit();
            logger.info("Browser closed");
        }
    }
}