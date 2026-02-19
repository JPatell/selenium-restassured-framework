package com.framework.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

public class JsonUtils {
    private static final ObjectMapper objectMapper = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    private JsonUtils() {}

    public static ObjectMapper getObjectMapper() { return objectMapper; }

    public static String toJson(Object object) {
        try { return objectMapper.writeValueAsString(object); }
        catch (Exception e) { throw new RuntimeException("Failed to convert to JSON", e); }
    }

    public static <T> T fromJson(String json, Class<T> clazz) {
        try { return objectMapper.readValue(json, clazz); }
        catch (Exception e) { throw new RuntimeException("Failed to parse JSON", e); }
    }
}
