package com.framework.api.clients;

import com.framework.api.specs.RequestSpecs;
import com.framework.api.specs.ResponseSpecs;
import com.framework.config.Environment;
import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import static io.restassured.RestAssured.given;

public abstract class BaseApiClient {

    protected final Logger log = LoggerFactory.getLogger(this.getClass());

    static {
        RestAssured.baseURI = Environment.getApiBaseUrl();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    protected abstract String getBasePath();

    protected RequestSpecification baseRequest() {
        RequestSpecification spec = given()
                .spec(RequestSpecs.defaultRequestSpec())
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .basePath(getBasePath());
        if (Environment.logApiRequests()) {
            spec = spec.filter(new AllureRestAssured());
        }
        return spec;
    }

    @Step("GET {endpoint}")
    public Response get(String endpoint) {
        return baseRequest().when().get(endpoint).then().extract().response();
    }

    @Step("GET {endpoint} with query params")
    public Response getWithQueryParams(String endpoint, Map<String, ?> queryParams) {
        return baseRequest().queryParams(queryParams).when().get(endpoint).then().extract().response();
    }

    @Step("POST {endpoint}")
    public Response post(String endpoint, Object body) {
        return baseRequest().contentType(ContentType.JSON).body(body).when().post(endpoint).then().extract().response();
    }

    @Step("PUT {endpoint}")
    public Response put(String endpoint, Object body) {
        return baseRequest().contentType(ContentType.JSON).body(body).when().put(endpoint).then().extract().response();
    }

    @Step("PATCH {endpoint}")
    public Response patch(String endpoint, Object body) {
        return baseRequest().contentType(ContentType.JSON).body(body).when().patch(endpoint).then().extract().response();
    }

    @Step("DELETE {endpoint}")
    public Response delete(String endpoint) {
        return baseRequest().when().delete(endpoint).then().extract().response();
    }

    public Response validateStatusCode(Response response, int expectedStatusCode) {
        response.then().spec(ResponseSpecs.statusCodeSpec(expectedStatusCode));
        return response;
    }

    public Response validateResponseTime(Response response, long maxTimeMs) {
        response.then().spec(ResponseSpecs.responseTimeSpec(maxTimeMs));
        return response;
    }
}
