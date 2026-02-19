package com.tests.ui;

import com.framework.ui.pages.LoginPage;
import com.framework.ui.pages.SecureAreaPage;
import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Authentication")
@Feature("Login")
public class LoginTests extends BaseUiTest {

    private LoginPage loginPage;
    private static final String VALID_USERNAME = "tomsmith";
    private static final String VALID_PASSWORD = "SuperSecretPassword!";

    @BeforeMethod
    public void setUpPage() {
        loginPage = new LoginPage();
        loginPage.navigateTo();
    }

    @Test(description = "Verify login page is displayed")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Login Page Display")
    public void testLoginPageDisplayed() {
        assertThat(loginPage.isPageLoaded()).as("Login page should be loaded").isTrue();
    }

    @Test(description = "Verify successful login")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Valid Login")
    public void testSuccessfulLogin() {
        SecureAreaPage secureAreaPage = loginPage.login(VALID_USERNAME, VALID_PASSWORD);
        assertThat(secureAreaPage.isLoginSuccessful()).as("Login should be successful").isTrue();
    }

    @Test(description = "Verify error with invalid username")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Invalid Login")
    public void testInvalidUsername() {
        loginPage.loginExpectingFailure("invalid_user", VALID_PASSWORD);
        assertThat(loginPage.isErrorMessageDisplayed()).as("Error should be displayed").isTrue();
    }

    @Test(description = "Verify error with invalid password")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Invalid Login")
    public void testInvalidPassword() {
        loginPage.loginExpectingFailure(VALID_USERNAME, "wrong_password");
        assertThat(loginPage.isErrorMessageDisplayed()).as("Error should be displayed").isTrue();
    }

    @Test(description = "Verify logout")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Logout")
    public void testLogout() {
        SecureAreaPage secureAreaPage = loginPage.login(VALID_USERNAME, VALID_PASSWORD);
        LoginPage loginPageAfterLogout = secureAreaPage.logout();
        assertThat(loginPageAfterLogout.isPageLoaded()).as("Login page should be displayed").isTrue();
    }
}
