package com.example.ecommerce.check.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.util.Map;

public class JsonUtil {

    private static final ObjectMapper mapper;

    static {
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    private JsonUtil() {}

    public static Map<String, Object> readJsonString(String json) throws JsonProcessingException {
        return mapper.readValue(json, new TypeReference<>() {});
    }

    public static <T> T convertMapToObject(Map<String, Object> map, Class<T> targetType) {
        try {
            return mapper.convertValue(map, targetType);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Erro ao converter Map para " + targetType.getName(), e);
        }
    }

    public static String jsonToString(Object json) throws JsonProcessingException {
        return mapper.writeValueAsString(json);
    }

    public static boolean isJsonString(Object value) {
        if (!(value instanceof String)) {
            return false;
        }

        String json = String.valueOf(value);

        if (json.isBlank()) {
            return false;
        }

        try {
            mapper.readTree(json);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static String wrapWithSingleQuotes(String json) {
        if (json == null || json.isBlank()) {
            return "''";
        }

        if ((json.startsWith("'") && json.endsWith("'"))) {
            return json;
        }

        if ((json.startsWith("\"") && json.endsWith("\""))) {
            json = json.substring(1, json.length() - 1);
        }

        return String.format("'%s'", json);
    }
}
