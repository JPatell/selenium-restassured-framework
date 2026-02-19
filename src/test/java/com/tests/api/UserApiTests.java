package com.tests.api;

import com.framework.api.clients.UserApiClient;
import com.framework.api.models.User;
import com.framework.api.models.UserRequest;
import com.framework.api.specs.ResponseSpecs;
import com.framework.utils.DataGenerator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("API Testing")
@Feature("User API")
public class UserApiTests extends BaseApiTest {

    private UserApiClient userApiClient;

    @BeforeClass
    public void setUpClient() {
        userApiClient = new UserApiClient();
    }

    @Test(description = "Verify list users returns results")
    @Severity(SeverityLevel.BLOCKER)
    @Story("List Users")
    public void testListUsers() {
        Response response = userApiClient.getUsers();
        response.then().spec(ResponseSpecs.okSpec());
        List<User> users = userApiClient.extractUsersList(response);
        assertThat(users).as("Users list should not be empty").isNotEmpty();
        assertThat(users.size()).as("Should have 10 users").isEqualTo(10);
    }

    @Test(description = "Verify get single user")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Get Single User")
    public void testGetSingleUser() {
        Response response = userApiClient.getUserById(1);
        response.then().spec(ResponseSpecs.okSpec());
        User user = userApiClient.extractUser(response);
        assertThat(user.getId()).as("User ID should match").isEqualTo(1);
        assertThat(user.getName()).as("User should have name").isNotEmpty();
        assertThat(user.getEmail()).as("User should have email").isNotEmpty();
    }

    @Test(description = "Verify get non-existent user returns 404")
    @Severity(SeverityLevel.NORMAL)
    @Story("Get Single User")
    public void testGetNonExistentUser() {
        Response response = userApiClient.getUserById(9999);
        response.then().spec(ResponseSpecs.notFoundSpec());
    }

    @Test(description = "Verify create user")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Create User")
    public void testCreateUser() {
        UserRequest request = UserRequest.builder()
                .name(DataGenerator.fullName())
                .username(DataGenerator.firstName().toLowerCase())
                .email(DataGenerator.email())
                .build();
        Response response = userApiClient.createUser(request);
        response.then().spec(ResponseSpecs.createdSpec());
        assertThat(response.jsonPath().getInt("id")).as("Should return ID").isNotNull();
    }

    @Test(description = "Verify update user")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Update User")
    public void testUpdateUser() {
        UserRequest request = UserRequest.builder()
                .name(DataGenerator.fullName())
                .username("updated_user")
                .email(DataGenerator.email())
                .build();
        Response response = userApiClient.updateUser(1, request);
        response.then().spec(ResponseSpecs.okSpec());
        assertThat(response.jsonPath().getString("username")).isEqualTo("updated_user");
    }

    @Test(description = "Verify patch user")
    @Severity(SeverityLevel.NORMAL)
    @Story("Update User")
    public void testPatchUser() {
        UserRequest request = UserRequest.builder()
                .name("Patched Name")
                .build();
        Response response = userApiClient.patchUser(1, request);
        response.then().spec(ResponseSpecs.okSpec());
        assertThat(response.jsonPath().getString("name")).isEqualTo("Patched Name");
    }

    @Test(description = "Verify delete user returns 200")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Delete User")
    public void testDeleteUser() {
        Response response = userApiClient.deleteUser(1);
        // JSONPlaceholder returns 200 for delete, not 204
        response.then().spec(ResponseSpecs.okSpec());
    }

    @Test(description = "Verify API response time")
    @Severity(SeverityLevel.MINOR)
    @Story("Performance")
    public void testResponseTime() {
        Response response = userApiClient.getUsers();
        userApiClient.validateResponseTime(response, 3000);
    }

    @Test(description = "Verify user has valid email format")
    @Severity(SeverityLevel.NORMAL)
    @Story("Data Validation")
    public void testUserEmailFormat() {
        Response response = userApiClient.getUserById(1);
        User user = userApiClient.extractUser(response);
        assertThat(user.getEmail()).as("Email should contain @").contains("@");
    }
}
