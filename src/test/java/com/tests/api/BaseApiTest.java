package com.tests.api;

import com.framework.config.Environment;
import com.framework.reporting.AllureListener;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.*;

@Listeners(AllureListener.class)
public abstract class BaseApiTest {

    protected final Logger log = LoggerFactory.getLogger(this.getClass());

    @BeforeSuite(alwaysRun = true)
    public void suiteSetUp() {
        log.info("========== API Test Suite Starting ==========");
        RestAssured.baseURI = Environment.getApiBaseUrl();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        if (Environment.logApiRequests()) {
            RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter(), new AllureRestAssured());
        }
    }

    @AfterSuite(alwaysRun = true)
    public void suiteTearDown() {
        RestAssured.reset();
    }
}
