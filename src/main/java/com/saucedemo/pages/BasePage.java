package com.saucedemo.pages;

import com.saucedemo.adapter.WebDriverAdapter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Base Page - Parent class for all Page Objects
 *
 * Responsibilities:
 * - Store adapter reference
 * - Provide common page methods
 */
public abstract class BasePage {

    protected static final Logger logger = LogManager.getLogger(BasePage.class);
    protected final WebDriverAdapter adapter;

    public BasePage(WebDriverAdapter adapter) {
        this.adapter = adapter;
    }

    public String getTitle() {
        return adapter.getTitle();
    }
}