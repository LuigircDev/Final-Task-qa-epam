package com.saucedemo.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base Page class with common page operations
 */
public abstract class BasePage {

    protected static final Logger logger = LogManager.getLogger(BasePage.class);
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement findByXPath(String xpath) {
        logger.debug("Finding element by XPath: {}", xpath);
        return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
    }

    protected void click(String xpath) {
        logger.info("Clicking element: {}", xpath);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
    }

    protected void type(String xpath, String text) {
        logger.info("Typing '{}' into element: {}", text, xpath);
        WebElement element = findByXPath(xpath);
        element.clear();
        element.sendKeys(text);
    }

    protected void clear(String xpath) {
        logger.info("Clearing element: {}", xpath);
        findByXPath(xpath).clear();
    }

    protected String getText(String xpath) {
        String text = findByXPath(xpath).getText();
        logger.debug("Got text: {}", text);
        return text;
    }

    protected boolean isDisplayed(String xpath) {
        try {
            return findByXPath(xpath).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getTitle() {
        return driver.getTitle();
    }
}