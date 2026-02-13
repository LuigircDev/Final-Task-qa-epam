package com.saucedemo.decorator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;

import java.util.List;
import java.util.Set;

/**
 * Decorator Pattern - Adds logging functionality to WebDriver operations
 */
public class LoggingWebDriver implements WebDriver, JavascriptExecutor, TakesScreenshot {

    private static final Logger logger = LogManager.getLogger(LoggingWebDriver.class);
    private final WebDriver driver;

    public LoggingWebDriver(WebDriver driver) {
        this.driver = driver;
        logger.info("LoggingWebDriver decorator initialized");
    }

    @Override
    public void get(String url) {
        logger.info("[GET] Navigating to: {}", url);
        long startTime = System.currentTimeMillis();
        driver.get(url);
        logger.info("[GET] Navigation completed in {} ms", System.currentTimeMillis() - startTime);
    }

    @Override
    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        logger.debug("[GET_URL] Current URL: {}", url);
        return url;
    }

    @Override
    public String getTitle() {
        String title = driver.getTitle();
        logger.info("[GET_TITLE] Page title: {}", title);
        return title;
    }

    @Override
    public List<WebElement> findElements(By by) {
        logger.debug("[FIND_ELEMENTS] Locator: {}", by);
        List<WebElement> elements = driver.findElements(by);
        logger.debug("[FIND_ELEMENTS] Found {} elements", elements.size());
        return elements;
    }

    @Override
    public WebElement findElement(By by) {
        logger.debug("[FIND_ELEMENT] Locator: {}", by);
        return driver.findElement(by);
    }

    @Override
    public String getPageSource() {
        logger.debug("[GET_PAGE_SOURCE] Retrieving page source");
        return driver.getPageSource();
    }

    @Override
    public void close() {
        logger.info("[CLOSE] Closing current window");
        driver.close();
    }

    @Override
    public void quit() {
        logger.info("[QUIT] Quitting WebDriver and closing all windows");
        driver.quit();
    }

    @Override
    public Set<String> getWindowHandles() {
        Set<String> handles = driver.getWindowHandles();
        logger.debug("[GET_WINDOW_HANDLES] Window handles: {}", handles);
        return handles;
    }

    @Override
    public String getWindowHandle() {
        String handle = driver.getWindowHandle();
        logger.debug("[GET_WINDOW_HANDLE] Current window handle: {}", handle);
        return handle;
    }

    @Override
    public TargetLocator switchTo() {
        logger.debug("[SWITCH_TO] Switching context");
        return driver.switchTo();
    }

    @Override
    public Navigation navigate() {
        logger.debug("[NAVIGATE] Getting navigation object");
        return driver.navigate();
    }

    @Override
    public Options manage() {
        return driver.manage();
    }

    @Override
    public Object executeScript(String script, Object... args) {
        logger.debug("[EXECUTE_SCRIPT] Script: {}", script);
        return ((JavascriptExecutor) driver).executeScript(script, args);
    }

    @Override
    public Object executeAsyncScript(String script, Object... args) {
        logger.debug("[EXECUTE_ASYNC_SCRIPT] Script: {}", script);
        return ((JavascriptExecutor) driver).executeAsyncScript(script, args);
    }

    @Override
    public <X> X getScreenshotAs(OutputType<X> target) throws WebDriverException {
        logger.info("[SCREENSHOT] Taking screenshot");
        return ((TakesScreenshot) driver).getScreenshotAs(target);
    }
}