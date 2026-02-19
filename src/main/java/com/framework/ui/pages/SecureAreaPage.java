package com.framework.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SecureAreaPage extends BasePage {

    @FindBy(css = "h2")
    private WebElement pageTitle;

    @FindBy(css = "#flash")
    private WebElement flashMessage;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutButton;

    @Override
    protected String getPagePath() { return "/secure"; }

    @Override
    public boolean isPageLoaded() {
        return isDisplayed(logoutButton) && getPageTitle().contains("Secure Area");
    }

    @Step("Click logout button")
    public LoginPage logout() {
        click(logoutButton);
        return new LoginPage();
    }

    public String getPageTitle() { return getText(pageTitle); }
    public String getFlashMessage() { return getText(flashMessage).trim(); }

    @Step("Verify successful login")
    public boolean isLoginSuccessful() {
        return isPageLoaded() && getFlashMessage().contains("You logged into a secure area");
    }
}
