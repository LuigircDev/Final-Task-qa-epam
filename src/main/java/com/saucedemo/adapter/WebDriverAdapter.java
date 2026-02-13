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
 * Adapter Pattern - Adapts WebDriver to provide simplified interface
 */
public class WebDriverAdapter {

    private static final Logger logger = LogManager.getLogger(WebDriverAdapter.class);
    private final WebDriver driver;
    private final WebDriverWait wait;

    public WebDriverAdapter(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        logger.info("WebDriverAdapter initialized with 10 seconds wait");
    }

    public void navigateTo(String url) {
        logger.info("Navigating to URL: {}", url);
        driver.get(url);
    }

    public WebElement findElementByXPath(String xpath) {
        logger.debug("Finding element by XPath: {}", xpath);
        return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
    }

    public void clickElement(String xpath) {
        logger.info("Clicking element: {}", xpath);
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        element.click();
    }

    public void enterText(String xpath, String text) {
        logger.info("Entering text '{}' into element: {}", text, xpath);
        WebElement element = findElementByXPath(xpath);
        element.clear();
        element.sendKeys(text);
    }

    public void clearField(String xpath) {
        logger.info("Clearing field: {}", xpath);
        WebElement element = findElementByXPath(xpath);
        element.clear();
    }

    public String getTitle() {
        String title = driver.getTitle();
        logger.info("Page title: {}", title);
        return title;
    }

    public String getElementText(String xpath) {
        String text = findElementByXPath(xpath).getText();
        logger.debug("Element text: {}", text);
        return text;
    }

    public boolean isElementDisplayed(String xpath) {
        try {
            return findElementByXPath(xpath).isDisplayed();
        } catch (Exception e) {
            logger.warn("Element not displayed: {}", xpath);
            return false;
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void quit() {
        logger.info("Quitting WebDriver");
        if (driver != null) {
            driver.quit();
        }
    }
}