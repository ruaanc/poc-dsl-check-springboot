package com.example.ecommerce.check.utils;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CheckHelper {

    private CheckHelper() {}

    public static <T> void checkExpect(T actual, T expected, String failMessage) {
        if (actual instanceof String actualStr && expected instanceof String expectedStr) {
            actual = (T) stripQuotes(actualStr);
            expected = (T) stripQuotes(expectedStr);
        }
        assertThat(actual).withFailMessage(failMessage).isEqualTo(expected);
    }

    private static String stripQuotes(String str) {
        if (str != null && str.startsWith("\"") && str.endsWith("\"") && str.length() >= 2) {
            return str.substring(1, str.length() - 1);
        }
        return str;
    }
}
