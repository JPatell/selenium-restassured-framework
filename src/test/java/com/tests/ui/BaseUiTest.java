package com.tests.ui;

import com.framework.config.Environment;
import com.framework.reporting.AllureListener;
import com.framework.ui.drivers.DriverManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.*;

@Listeners(AllureListener.class)
public abstract class BaseUiTest {

    protected final Logger log = LoggerFactory.getLogger(this.getClass());

    @BeforeMethod(alwaysRun = true)
    public void setUpDriver() {
        DriverManager.initDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownDriver(ITestResult result) {
        DriverManager.quitDriver();
    }

    @BeforeSuite(alwaysRun = true)
    public void suiteSetUp() {
        log.info("========== UI Test Suite Starting ==========");
        log.info("Browser: {}", Environment.getBrowser());
    }

    protected void navigateTo(String path) {
        DriverManager.navigateTo(Environment.getUiBaseUrl() + path);
    }

    protected String getCurrentUrl() { return DriverManager.getCurrentUrl(); }
    protected String getPageTitle() { return DriverManager.getPageTitle(); }
}
