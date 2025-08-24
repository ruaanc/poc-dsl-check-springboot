package com.example.ecommerce.check.utils;

import com.fasterxml.jackson.core.JsonProcessingException;

import java.math.BigDecimal;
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
        CONVERTERS.put(BigDecimal.class, BigDecimal::new);
    }

    /**
     * Converts an arbitrary value to the specified type.
     * If value is already of the correct type, returns it directly.
     * Supports conversion from String and from Map (for complex objects).
     *
     * @param type Target class to convert to
     * @param value Value to convert (String, Map, or instance)
     * @param <T> Target type
     * @return Converted value
     * @throws IllegalArgumentException if conversion is not supported or fails
     */
    @SuppressWarnings("unchecked")
    public static <T> T convert(Class<T> type, Object value) {
        if (value == null) {
            return null;
        }

        // If value is already of the correct type, return it directly
        if (type.isInstance(value)) {
            return (T) value;
        }

        // If value is a Map, convert it to the target object using JsonUtil
        if (value instanceof Map && !Map.class.isAssignableFrom(type)) {
            return JsonUtil.convertMapToObject((Map<String, Object>) value, type);
        }

        // Attempt conversion via registered converter
        Function<String, ?> converter = CONVERTERS.get(type);
        if (converter != null) {
            String stringValue = (value instanceof String) ? (String) value : String.valueOf(value);
            try {
                return (T) converter.apply(stringValue);
            } catch (Exception e) {
                throw new IllegalArgumentException(
                        "Error converting value '" + stringValue + "' to type " + type.getSimpleName(), e);
            }
        }

        throw new IllegalArgumentException("Unsupported type for conversion: " + type.getName());
    }

    /**
     * Attempts to convert 'target' object to the same type as 'value' object.
     * Special handling for enums.
     *
     * @param target Object to convert
     * @param value Reference object to determine target type
     * @return Converted object if possible, or original target if conversion fails
     */
    @SuppressWarnings("unchecked")
    public static Object convertToSameType(Object target, Object value) {
        if (target == null || value == null) {
            return target;
        }

        Class<?> targetType = value.getClass();

        if (targetType.isEnum()) {
            try {
                return Enum.valueOf((Class<Enum>) targetType, target.toString());
            } catch (IllegalArgumentException e) {
                return target;
            }
        }

        try {
            return convert(targetType, target.toString());
        } catch (IllegalArgumentException e) {
            return target;
        }
    }

    /**
     * Converts non-number objects to a quoted JSON string representation.
     *
     * @param value Object to convert
     * @return Number objects are returned as-is;
     *         Strings and others are returned as quoted JSON strings
     * @throws JsonProcessingException if JSON serialization fails
     */
    public static Object convertNonNumberToQuotedString(Object value) throws JsonProcessingException {
        if (value instanceof Number) {
            return value;
        }

        if (value instanceof String) {
            String str = (String) value;
            return "\"" + str.replace("\"", "\\\"") + "\"";
        }

        return String.format("\"%s\"", JsonUtil.jsonToString(value));
    }
}
