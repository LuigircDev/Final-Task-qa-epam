package com.saucedemo.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

/**
 * Dashboard Page Object - handles dashboard page interactions
 */
public class DashboardPage extends BasePage {

    private static final Logger logger = LogManager.getLogger(DashboardPage.class);

    // XPath Locators
    private static final String APP_LOGO = "//div[@class='app_logo']";
    private static final String PRODUCTS_TITLE = "//span[@class='title']";
    private static final String BURGER_MENU = "//button[@id='react-burger-menu-btn']";
    private static final String LOGOUT_LINK = "//a[@id='logout_sidebar_link']";

    public DashboardPage(WebDriver driver) {
        super(driver);
        logger.info("DashboardPage initialized");
    }

    // Then - BDD style methods
    public String thenGetPageTitle() {
        String title = getTitle();
        logger.info("THEN: Dashboard page title is: {}", title);
        return title;
    }

    public String thenGetAppLogoText() {
        String logoText = getText(APP_LOGO);
        logger.info("THEN: App logo text is: {}", logoText);
        return logoText;
    }

    public String thenGetProductsTitle() {
        String productsTitle = getText(PRODUCTS_TITLE);
        logger.info("THEN: Products title is: {}", productsTitle);
        return productsTitle;
    }

    public boolean thenDashboardIsDisplayed() {
        boolean isDisplayed = isDisplayed(APP_LOGO);
        logger.info("THEN: Dashboard is displayed: {}", isDisplayed);
        return isDisplayed;
    }

    public void logout() {
        logger.info("Performing logout");
        click(BURGER_MENU);
        click(LOGOUT_LINK);
    }
}