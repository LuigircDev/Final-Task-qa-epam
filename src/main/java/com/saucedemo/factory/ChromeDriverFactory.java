package com.saucedemo.factory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Concrete Factory for Chrome WebDriver
 * Uses Selenium Manager (built into Selenium 4.6+) for driver management
 */
public class ChromeDriverFactory implements AbstractDriverFactory {

    private static final Logger logger = LogManager.getLogger(ChromeDriverFactory.class);

    @Override
    public WebDriver createDriver() {
        logger.info("Creating Chrome WebDriver instance using Selenium Manager");

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        /*
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");
        options.addArguments("--disable-features=VizDisplayCompositor");
        */

        // Selenium Manager will automatically download the correct chromedriver
        return new ChromeDriver(options);
    }
}