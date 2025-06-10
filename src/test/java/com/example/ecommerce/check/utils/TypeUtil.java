package com.example.ecommerce.check.utils;

public class TypeUtil {

    private TypeUtil() {}

    public static boolean isNumeric(String str) {
        if (str == null || str.trim().isEmpty()) return false;

        String numericRegex = "^[-+]?\\d+(?:[.,]\\d+)?$";

        return str.trim().matches(numericRegex);
    }

    public static boolean isDouble(String str) {
        if (str == null || str.trim().isEmpty()) return false;

        try {
            Double.parseDouble(str.trim().replace(",", "."));
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }


}
