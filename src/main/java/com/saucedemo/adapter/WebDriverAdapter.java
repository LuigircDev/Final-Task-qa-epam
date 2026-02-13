package com.saucedemo.adapter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Adapter Pattern - Simplifies WebDriver interface
 *
 * Responsibilities:
 * - Provide simplified methods for common WebDriver operations
 * - Handle explicit waits
 * - Centralize logging for WebDriver operations
 */
public class WebDriverAdapter {

    private static final Logger logger = LogManager.getLogger(WebDriverAdapter.class);
    private static final int DEFAULT_TIMEOUT = 10;

    private final WebDriver driver;
    private final WebDriverWait wait;

    public WebDriverAdapter(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        logger.debug("WebDriverAdapter initialized");
    }

    public WebDriverAdapter(WebDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        logger.debug("WebDriverAdapter initialized with {} seconds timeout", timeoutSeconds);
    }

    public void navigateTo(String url) {
        logger.info("Navigating to: {}", url);
        driver.get(url);
    }

    public void type(String xpath, String text) {
        logger.info("Typing '{}' into element: {}", text, xpath);
        WebElement element = waitForPresence(xpath);
        element.clear();
        element.sendKeys(text);
    }

    public void clear(String xpath) {
        logger.info("Clearing element: {}", xpath);
        waitForPresence(xpath).clear();
    }

    public void click(String xpath) {
        logger.info("Clicking element: {}", xpath);
        waitForClickable(xpath).click();
    }

    public String getText(String xpath) {
        String text = waitForPresence(xpath).getText();
        logger.debug("Got text: '{}'", text);
        return text;
    }

    public String getTitle() {
        String title = driver.getTitle();
        logger.info("Page title: {}", title);
        return title;
    }

    public boolean isDisplayed(String xpath) {
        try {
            boolean displayed = waitForPresence(xpath).isDisplayed();
            logger.debug("Element displayed: {}", displayed);
            return displayed;
        } catch (Exception e) {
            logger.debug("Element not found: {}", xpath);
            return false;
        }
    }

    public String getAttribute(String xpath, String attribute) {
        return waitForPresence(xpath).getAttribute(attribute);
    }

    private WebElement waitForPresence(String xpath) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
    }

    private WebElement waitForClickable(String xpath) {
        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
    }

    public WebDriver getDriver() {
        return driver;
    }
}