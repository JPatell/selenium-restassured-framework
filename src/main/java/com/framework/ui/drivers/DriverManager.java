package com.framework.ui.drivers;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DriverManager {

    private static final Logger log = LoggerFactory.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    private DriverManager() {}

    public static WebDriver getDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver not initialized. Call initDriver() first.");
        }
        return driver;
    }

    public static WebDriver initDriver() {
        if (driverThreadLocal.get() != null) {
            log.warn("WebDriver already initialized. Quitting existing driver.");
            quitDriver();
        }
        WebDriver driver = DriverFactory.createDriver();
        driverThreadLocal.set(driver);
        log.info("WebDriver initialized for thread: {}", Thread.currentThread().getName());
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
                log.info("WebDriver quit for thread: {}", Thread.currentThread().getName());
            } catch (Exception e) {
                log.error("Error quitting WebDriver: {}", e.getMessage());
            } finally {
                driverThreadLocal.remove();
            }
        }
    }

    public static boolean hasDriver() {
        return driverThreadLocal.get() != null;
    }

    public static String getPageTitle() {
        try { return getDriver().getTitle(); } catch (Exception e) { return ""; }
    }

    public static String getCurrentUrl() {
        try { return getDriver().getCurrentUrl(); } catch (Exception e) { return ""; }
    }

    public static void navigateTo(String url) {
        log.info("Navigating to: {}", url);
        getDriver().get(url);
    }

    public static void refresh() { getDriver().navigate().refresh(); }
    public static void clearCookies() { getDriver().manage().deleteAllCookies(); }
}
