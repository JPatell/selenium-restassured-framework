package com.framework.ui.pages;

import com.framework.config.Environment;
import com.framework.ui.drivers.DriverManager;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public abstract class BasePage {

    protected final Logger log = LoggerFactory.getLogger(this.getClass());
    protected final WebDriverWait wait;

    protected BasePage() {
        PageFactory.initElements(getDriver(), this);
        this.wait = new WebDriverWait(getDriver(), Duration.ofSeconds(Environment.getExplicitWait()));
    }

    protected WebDriver getDriver() { return DriverManager.getDriver(); }
    protected abstract String getPagePath();
    public abstract boolean isPageLoaded();

    @Step("Navigate to page")
    public void navigateTo() {
        String url = Environment.getUiBaseUrl() + getPagePath();
        log.info("Navigating to: {}", url);
        getDriver().get(url);
    }

    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void click(WebElement element) {
        waitForClickable(element).click();
    }

    protected void type(WebElement element, String text) {
        waitForVisibility(element);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        return waitForVisibility(element).getText();
    }

    protected String getAttribute(WebElement element, String attribute) {
        return element.getAttribute(attribute);
    }

    protected boolean isDisplayed(WebElement element) {
        try { return element.isDisplayed(); } 
        catch (NoSuchElementException | StaleElementReferenceException e) { return false; }
    }

    protected void selectByText(By locator, String text) {
        Select select = new Select(waitForVisibility(locator));
        select.selectByVisibleText(text);
    }

    public byte[] takeScreenshot() {
        return ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);
    }
}
