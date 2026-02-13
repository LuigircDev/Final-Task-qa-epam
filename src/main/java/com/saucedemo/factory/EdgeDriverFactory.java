package com.saucedemo.factory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.edge.EdgeDriverService;
import java.io.File;
import java.nio.file.Paths;

/**
 * Concrete Factory for Edge WebDriver
 * Handles both automatic and manual WebDriver management
 */
public class EdgeDriverFactory implements AbstractDriverFactory {

    private static final Logger logger = LogManager.getLogger(EdgeDriverFactory.class);
    private static final String WEBDRIVER_EDGE_DRIVER = "webdriver.edge.driver";

    @Override
    public WebDriver createDriver() {
        logger.info("Initializing Edge WebDriver...");

        // Try to find the WebDriver in common locations if not already set
        if (System.getProperty(WEBDRIVER_EDGE_DRIVER) == null) {
            String[] possiblePaths = {
                "src/test/resources/drivers/msedgedriver.exe",
                "drivers/msedgedriver.exe",
                "msedgedriver.exe",
                "C:/Windows/System32/msedgedriver.exe"
            };

            for (String path : possiblePaths) {
                File driverFile = new File(path);
                if (driverFile.exists()) {
                    System.setProperty(WEBDRIVER_EDGE_DRIVER, driverFile.getAbsolutePath());
                    logger.info("Found WebDriver at: {}", driverFile.getAbsolutePath());
                    break;
                }
            }
        }

        // Configure Edge options
        EdgeOptions options = new EdgeOptions();

        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        /*
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-blink-features=AutomationControlled");
        */
        try {
            return new EdgeDriver(options);
        } catch (Exception e) {
            logger.error("Failed to initialize Edge WebDriver: {}", e.getMessage());
            throw new RuntimeException("Failed to initialize Edge WebDriver. " +
                "Please ensure Edge browser is installed and the WebDriver version matches your Edge browser version.\n" +
                "You can download it from: https://developer.microsoft.com/en-us/microsoft-edge/tools/webdriver/\n" +
                "Then place it in your project's 'drivers' folder or set the 'webdriver.edge.driver' system property.", e);
        }
    }
}