package com.javalab.util;

public final class StringUtils {

    private StringUtils() {
        // Prevent instantiation
    }

    public static boolean isNullOrEmpty(String value) {
        return value == null || value.isEmpty();
    }

    public static String capitalize(String value) {
        if (isNullOrEmpty(value)) {
            return value;
        }

        return Character.toUpperCase(value.charAt(0))
                + value.substring(1).toLowerCase();
    }
}