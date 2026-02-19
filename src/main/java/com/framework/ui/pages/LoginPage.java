package com.framework.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(id = "flash")
    private WebElement flashMessage;

    @Override
    protected String getPagePath() { return "/login"; }

    @Override
    public boolean isPageLoaded() {
        return isDisplayed(usernameInput) && isDisplayed(passwordInput);
    }

    @Step("Enter username: {username}")
    public LoginPage enterUsername(String username) {
        type(usernameInput, username);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    @Step("Click login button")
    public void clickLogin() {
        click(loginButton);
    }

    @Step("Login with username: {username}")
    public SecureAreaPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new SecureAreaPage();
    }

    @Step("Attempt invalid login")
    public LoginPage loginExpectingFailure(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return this;
    }

    public String getFlashMessage() {
        waitForVisibility(flashMessage);
        return getText(flashMessage).trim();
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return getFlashMessage().contains("invalid");
        } catch (Exception e) { return false; }
    }

    public boolean isLoginButtonEnabled() { return loginButton.isEnabled(); }
}
