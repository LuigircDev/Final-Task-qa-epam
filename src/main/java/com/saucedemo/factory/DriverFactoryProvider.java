package com.saucedemo.factory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Factory Provider - provides the appropriate factory based on browser type
 */
public class DriverFactoryProvider {

    private static final Logger logger = LogManager.getLogger(DriverFactoryProvider.class);

    public enum BrowserType {
        CHROME, EDGE
    }

    public static AbstractDriverFactory getFactory(BrowserType browserType) {
        logger.info("Getting factory for browser: {}", browserType);
        switch (browserType) {
            case CHROME:
                return new ChromeDriverFactory();
            case EDGE:
                return new EdgeDriverFactory();
            default:
                logger.warn("Unknown browser type, defaulting to Edge");
                return new EdgeDriverFactory();
        }
    }
}