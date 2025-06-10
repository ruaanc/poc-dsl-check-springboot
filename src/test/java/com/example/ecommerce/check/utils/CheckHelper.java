package com.example.ecommerce.check.utils;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CheckHelper {

    private CheckHelper() {}

    public static <T> void checkExpect(T actual, T expected, String failMessage) {
        assertThat(actual).withFailMessage(failMessage).isEqualTo(expected);
    }

    public static <T> void checkMemberOf(T actual, List<T> expectedValues) {
        assertThat(expectedValues).contains(actual);
    }

    public static void checkRange(double actual, double min, double max) {
        assertThat(actual).isBetween(min, max);
    }
}
