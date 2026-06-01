package com.javalab.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class DateUtils {

    private DateUtils() {
        // Prevent instantiation
    }

    public static String format(LocalDate date) {
        if (date == null) {
            return "";
        }

        return date.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public static boolean isToday(LocalDate date) {
        return date != null && LocalDate.now().equals(date);
    }
}