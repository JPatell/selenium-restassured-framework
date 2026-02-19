package com.tests.integration;

import com.framework.api.clients.UserApiClient;
import com.framework.api.models.User;
import com.framework.config.Environment;
import com.framework.reporting.AllureListener;
import com.framework.ui.drivers.DriverManager;
import com.framework.ui.pages.LoginPage;
import com.framework.ui.pages.SecureAreaPage;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.*;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("Integration Testing")
@Feature("API + UI Integration")
@Listeners(AllureListener.class)
public class ApiUiIntegrationTests {

    protected final Logger log = LoggerFactory.getLogger(this.getClass());
    private UserApiClient userApiClient;

    @BeforeClass
    public void setUpApiClient() {
        userApiClient = new UserApiClient();
    }

    @BeforeMethod
    public void setUpDriver() {
        DriverManager.initDriver();
    }

    @AfterMethod
    public void tearDownDriver() {
        DriverManager.quitDriver();
    }

    @Test(description = "Verify API data and UI access")
    @Severity(SeverityLevel.CRITICAL)
    @Story("API to UI Verification")
    public void testApiDataAndUiAccess() {
        // Step 1: Get data from API
        Response response = userApiClient.getUsers();
        assertThat(response.getStatusCode()).isEqualTo(200);
        List<User> users = userApiClient.extractUsersList(response);
        assertThat(users).isNotEmpty();

        // Step 2: Navigate to UI
        LoginPage loginPage = new LoginPage();
        loginPage.navigateTo();
        assertThat(loginPage.isPageLoaded()).isTrue();
    }

    @Test(description = "API health check before UI tests")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Health Check")
    public void testApiHealthBeforeUiTests() {
        // API health check
        Response response = userApiClient.getUsers();
        assertThat(response.getStatusCode()).isEqualTo(200);
        assertThat(response.getTime()).isLessThan(5000);

        // UI accessibility check
        DriverManager.navigateTo(Environment.getUiBaseUrl());
        assertThat(DriverManager.getPageTitle()).isNotEmpty();
    }

    @Test(description = "Create via API, verify UI works")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Create and Verify")
    public void testCreateViaApiVerifyUiWorks() {
        // Create user via API
        Response createResponse = userApiClient.createUser("Integration Test User", "integrationuser");
        assertThat(createResponse.getStatusCode()).isEqualTo(201);

        // Verify UI is functional
        LoginPage loginPage = new LoginPage();
        loginPage.navigateTo();
        SecureAreaPage securePage = loginPage.login("tomsmith", "SuperSecretPassword!");
        assertThat(securePage.isLoginSuccessful()).isTrue();
    }
}
