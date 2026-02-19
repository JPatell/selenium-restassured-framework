package com.framework.utils;

import com.framework.config.Environment;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;

public class WaitUtils {
    private static final Logger log = LoggerFactory.getLogger(WaitUtils.class);

    private WaitUtils() {}

    public static void waitForPageLoad(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Environment.getPageLoadTimeout()));
        wait.until((ExpectedCondition<Boolean>) d -> {
            JavascriptExecutor js = (JavascriptExecutor) d;
            return js.executeScript("return document.readyState").equals("complete");
        });
    }

    public static void hardWait(long milliseconds) {
        try { Thread.sleep(milliseconds); } 
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
