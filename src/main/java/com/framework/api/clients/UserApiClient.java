package com.framework.api.clients;

import com.framework.api.models.User;
import com.framework.api.models.UserRequest;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.List;

public class UserApiClient extends BaseApiClient {

    @Override
    protected String getBasePath() { return "/users"; }

    @Step("Get all users")
    public Response getUsers() {
        return get("");
    }

    @Step("Get user by ID: {userId}")
    public Response getUserById(int userId) {
        return get("/" + userId);
    }

    public User getUserObjectById(int userId) {
        Response response = getUserById(userId);
        if (response.getStatusCode() == 200) {
            return response.as(User.class);
        }
        return null;
    }

    @Step("Create new user")
    public Response createUser(UserRequest userRequest) {
        return post("", userRequest);
    }

    @Step("Create user with name: {name}, username: {username}")
    public Response createUser(String name, String username) {
        UserRequest request = UserRequest.builder().name(name).username(username).build();
        return createUser(request);
    }

    @Step("Update user ID: {userId}")
    public Response updateUser(int userId, UserRequest userRequest) {
        return put("/" + userId, userRequest);
    }

    @Step("Patch user ID: {userId}")
    public Response patchUser(int userId, UserRequest userRequest) {
        return patch("/" + userId, userRequest);
    }

    @Step("Delete user ID: {userId}")
    public Response deleteUser(int userId) {
        return delete("/" + userId);
    }

    public List<User> extractUsersList(Response response) {
        return response.jsonPath().getList("", User.class);
    }

    public User extractUser(Response response) {
        return response.as(User.class);
    }
}
