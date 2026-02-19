package com.framework.api.specs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class ResponseSpecs {
    private ResponseSpecs() {}

    public static ResponseSpecification statusCodeSpec(int statusCode) {
        return new ResponseSpecBuilder().expectStatusCode(statusCode).build();
    }

    public static ResponseSpecification okSpec() {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();
    }

    public static ResponseSpecification createdSpec() {
        return new ResponseSpecBuilder()
                .expectStatusCode(201)
                .expectContentType(ContentType.JSON)
                .build();
    }

    public static ResponseSpecification noContentSpec() {
        return new ResponseSpecBuilder().expectStatusCode(204).build();
    }

    public static ResponseSpecification notFoundSpec() {
        return new ResponseSpecBuilder().expectStatusCode(404).build();
    }

    public static ResponseSpecification responseTimeSpec(long maxTimeMs) {
        return new ResponseSpecBuilder().expectResponseTime(lessThan(maxTimeMs)).build();
    }

    public static ResponseSpecification jsonSchemaSpec(String schemaPath) {
        return new ResponseSpecBuilder()
                .expectBody(matchesJsonSchemaInClasspath(schemaPath))
                .build();
    }
}
