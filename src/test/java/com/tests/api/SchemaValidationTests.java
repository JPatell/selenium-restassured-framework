package com.tests.api;

import com.framework.api.clients.UserApiClient;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

@Epic("API Testing")
@Feature("Schema Validation")
public class SchemaValidationTests extends BaseApiTest {

    private UserApiClient userApiClient;

    @BeforeClass
    public void setUpClient() {
        userApiClient = new UserApiClient();
    }

    @Test(description = "Verify users list schema")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Users List Schema")
    public void testUsersListSchema() {
        Response response = userApiClient.getUsers();
        response.then().assertThat().body(matchesJsonSchemaInClasspath("schemas/users-list-schema.json"));
    }

    @Test(description = "Verify single user schema")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Single User Schema")
    public void testSingleUserSchema() {
        Response response = userApiClient.getUserById(1);
        response.then().assertThat().body(matchesJsonSchemaInClasspath("schemas/single-user-schema.json"));
    }

    @Test(description = "Verify create user schema")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Create User Schema")
    public void testCreateUserSchema() {
        Response response = userApiClient.createUser("Test User", "testuser");
        response.then().assertThat().body(matchesJsonSchemaInClasspath("schemas/create-user-schema.json"));
    }
}
