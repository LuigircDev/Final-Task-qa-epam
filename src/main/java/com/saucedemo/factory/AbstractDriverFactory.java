package com.saucedemo.factory;

import org.openqa.selenium.WebDriver;

/**
 * Abstract Factory interface for creating WebDriver instances
 */
public interface AbstractDriverFactory {
    WebDriver createDriver();
}