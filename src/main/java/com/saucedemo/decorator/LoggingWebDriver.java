package com.saucedemo.decorator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * Decorator Pattern - Adds logging functionality to WebDriver
 *
 * Wraps WebDriver to automatically log all operations
 * without modifying the original WebDriver implementation
 */
public class LoggingWebDriver implements WebDriver, JavascriptExecutor, TakesScreenshot {

    private static final Logger logger = LogManager.getLogger(LoggingWebDriver.class);
    private final WebDriver driver;

    public LoggingWebDriver(WebDriver driver) {
        this.driver = driver;
        logger.info("LoggingWebDriver decorator applied");
    }

    @Override
    public void get(String url) {
        logger.info("[NAVIGATE] URL: {}", url);
        long startTime = System.currentTimeMillis();
        driver.get(url);
        long duration = System.currentTimeMillis() - startTime;
        logger.info("[NAVIGATE] Completed in {} ms", duration);
    }

    @Override
    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        logger.debug("[GET_URL] {}", url);
        return url;
    }

    @Override
    public String getTitle() {
        String title = driver.getTitle();
        logger.info("[GET_TITLE] {}", title);
        return title;
    }

    @Override
    public List<WebElement> findElements(By by) {
        logger.debug("[FIND_ELEMENTS] {}", by);
        List<WebElement> elements = driver.findElements(by);
        logger.debug("[FIND_ELEMENTS] Found {} elements", elements.size());
        return elements;
    }

    @Override
    public WebElement findElement(By by) {
        logger.debug("[FIND_ELEMENT] {}", by);
        return driver.findElement(by);
    }

    @Override
    public String getPageSource() {
        logger.debug("[GET_PAGE_SOURCE]");
        return driver.getPageSource();
    }

    @Override
    public void close() {
        logger.info("[CLOSE] Closing current window");
        driver.close();
    }

    @Override
    public void quit() {
        logger.info("[QUIT] Quitting WebDriver");
        driver.quit();
    }

    @Override
    public Set<String> getWindowHandles() {
        Set<String> handles = driver.getWindowHandles();
        logger.debug("[GET_WINDOW_HANDLES] Count: {}", handles.size());
        return handles;
    }

    @Override
    public String getWindowHandle() {
        String handle = driver.getWindowHandle();
        logger.debug("[GET_WINDOW_HANDLE] {}", handle);
        return handle;
    }

    @Override
    public TargetLocator switchTo() {
        logger.debug("[SWITCH_TO]");
        return driver.switchTo();
    }

    @Override
    public Navigation navigate() {
        logger.debug("[NAVIGATE]");
        return driver.navigate();
    }

    @Override
    public Options manage() {
        return driver.manage();
    }

    @Override
    public Object executeScript(String script, Object... args) {
        logger.debug("[EXECUTE_SCRIPT] {}", script.substring(0, Math.min(50, script.length())));
        return ((JavascriptExecutor) driver).executeScript(script, args);
    }

    @Override
    public Object executeAsyncScript(String script, Object... args) {
        logger.debug("[EXECUTE_ASYNC_SCRIPT]");
        return ((JavascriptExecutor) driver).executeAsyncScript(script, args);
    }

    @Override
    public <X> X getScreenshotAs(OutputType<X> target) throws WebDriverException {
        logger.info("[SCREENSHOT] Taking screenshot");
        return ((TakesScreenshot) driver).getScreenshotAs(target);
    }
}