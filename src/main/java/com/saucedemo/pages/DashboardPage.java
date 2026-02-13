package com.saucedemo.pages;

import com.saucedemo.adapter.WebDriverAdapter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Dashboard Page Object
 *
 * Responsibilities:
 * - Encapsulate dashboard page elements
 * - Provide methods to verify successful login
 */
public class DashboardPage extends BasePage {

    private static final Logger logger = LogManager.getLogger(DashboardPage.class);

    // Locators
    private static final String APP_LOGO = "//div[@class='app_logo']";
    private static final String INVENTORY_LIST = "//div[@class='inventory_list']";
    private static final String PRODUCTS_TITLE = "//span[@class='title']";

    public DashboardPage(WebDriverAdapter adapter) {
        super(adapter);
        logger.info("DashboardPage initialized");
    }

    // ==================== THEN ====================

    public String thenGetPageTitle() {
        String title = adapter.getTitle();
        logger.info("THEN: Page title: {}", title);
        return title;
    }

    public String thenGetAppLogoText() {
        String logo = adapter.getText(APP_LOGO);
        logger.info("THEN: App logo: {}", logo);
        return logo;
    }

    public boolean thenDashboardIsDisplayed() {
        boolean displayed = adapter.isDisplayed(APP_LOGO) && adapter.isDisplayed(INVENTORY_LIST);
        logger.info("THEN: Dashboard displayed: {}", displayed);
        return displayed;
    }

    public String thenGetProductsTitle() {
        return adapter.getText(PRODUCTS_TITLE);
    }
}