package com.framework.reporting;

import com.framework.config.Environment;
import com.framework.ui.drivers.DriverManager;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class AllureListener implements ITestListener {

    private static final Logger log = LoggerFactory.getLogger(AllureListener.class);

    @Override
    public void onStart(ITestContext context) {
        log.info("========== Test Suite Started: {} ==========", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("========== Test Suite Finished: {} ==========", context.getName());
        log.info("Passed: {}, Failed: {}, Skipped: {}",
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
    }

    @Override
    public void onTestStart(ITestResult result) {
        log.info("---------- Test Started: {} ----------", getTestName(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("✓ Test Passed: {} ({}ms)", getTestName(result), getExecutionTime(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("✗ Test Failed: {} - {}", getTestName(result), result.getThrowable().getMessage());
        if (Environment.screenshotOnFailure() && DriverManager.hasDriver()) {
            captureScreenshot(getTestName(result));
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("○ Test Skipped: {}", getTestName(result));
    }

    @Attachment(value = "Screenshot: {testName}", type = "image/png")
    public byte[] captureScreenshot(String testName) {
        try {
            return ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            log.error("Failed to capture screenshot: {}", e.getMessage());
            return new byte[0];
        }
    }

    private String getTestName(ITestResult result) {
        return result.getTestClass().getRealClass().getSimpleName() + "." + result.getMethod().getMethodName();
    }

    private long getExecutionTime(ITestResult result) {
        return result.getEndMillis() - result.getStartMillis();
    }
}
