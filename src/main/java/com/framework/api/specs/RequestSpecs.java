package com.framework.api.specs;

import com.framework.config.Environment;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecs {
    private RequestSpecs() {}

    public static RequestSpecification defaultRequestSpec() {
        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(Environment.getApiBaseUrl())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .addHeader("Accept", "application/json");
        if (Environment.logApiRequests()) {
            builder.log(LogDetail.ALL);
        }
        return builder.build();
    }

    public static RequestSpecification authenticatedSpec(String token) {
        return new RequestSpecBuilder()
                .addRequestSpecification(defaultRequestSpec())
                .addHeader("Authorization", "Bearer " + token)
                .build();
    }
}
