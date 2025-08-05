package com.example.ecommerce.check.utils;

import com.fasterxml.jackson.core.JsonProcessingException;

import java.time.Instant;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

public class ConverterUtil {

    private ConverterUtil() {}

    private static final Map<Class<?>, Function<String, ?>> CONVERTERS = new HashMap<>();

    static {
        CONVERTERS.put(String.class, s -> s);
        CONVERTERS.put(int.class, Integer::parseInt);
        CONVERTERS.put(Integer.class, Integer::parseInt);
        CONVERTERS.put(long.class, Long::parseLong);
        CONVERTERS.put(Long.class, Long::parseLong);
        CONVERTERS.put(double.class, Double::parseDouble);
        CONVERTERS.put(Double.class, Double::parseDouble);
        CONVERTERS.put(float.class, Float::parseFloat);
        CONVERTERS.put(Float.class, Float::parseFloat);
        CONVERTERS.put(boolean.class, Boolean::parseBoolean);
        CONVERTERS.put(Boolean.class, Boolean::parseBoolean);
        CONVERTERS.put(short.class, Short::parseShort);
        CONVERTERS.put(Short.class, Short::parseShort);
        CONVERTERS.put(byte.class, Byte::parseByte);
        CONVERTERS.put(Byte.class, Byte::parseByte);
        CONVERTERS.put(char.class, s -> {
            if (s.length() != 1) {
                throw new IllegalArgumentException("Cannot convert to char: " + s);
            }
            return s.charAt(0);
        });
        CONVERTERS.put(Character.class, CONVERTERS.get(char.class));
        CONVERTERS.put(Instant.class, Instant::parse);
    }

    public static Object convert(Class<?> type, Object value) {
        Function<String, ?> converter = CONVERTERS.get(type);
        if (converter != null) {
            if (!(value instanceof String)) {
                value = String.valueOf(value);
            }
            return converter.apply((String) value);
        }

        if (value instanceof LinkedHashMap<?, ?>) {
            return JsonUtil.convertMapToObject((Map<String, Object>) value, type);
        }

        throw new IllegalArgumentException("Unsupported type for conversion: " + type.getName());
    }

    public static Object convertToSameType(Object target, Object value) {
        if (value == null || target == null) return target;

        Class<?> targetType = value.getClass();

        if (targetType.isEnum()) {
            @SuppressWarnings("unchecked")
            Object enumValue = Enum.valueOf((Class<Enum>) targetType, target.toString());
            return enumValue;
        }

        try {
            return convert(targetType, target.toString());
        } catch (IllegalArgumentException e) {
            return target;
        }
    }

    public static Object convertNonNumberToQuotedString(Object value) throws JsonProcessingException {
        if (value instanceof Number) {
            return value;
        }

        if(value instanceof String) {
            String str = String.valueOf(value);
            return "\"" + str.replace("\"", "\\\"") + "\"";
        }

        return String.format("\"%s\"", JsonUtil.jsonToString(value));

    }
}
