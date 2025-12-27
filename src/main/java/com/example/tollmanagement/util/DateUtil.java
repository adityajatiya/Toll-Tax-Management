package com.example.tollmanagement.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Utility class for date/time operations
 * 
 * This utility class provides common date/time helper methods
 * that can be reused across the application.
 * 
 * In a microservices architecture, this would be extracted to a
 * shared common library or utility service.
 */
public class DateUtil {

    /**
     * Get start of day as LocalDateTime
     * 
     * @param date The date
     * @return LocalDateTime at 00:00:00 of the given date
     */
    public static LocalDateTime getStartOfDay(LocalDate date) {
        return date.atStartOfDay();
    }

    /**
     * Get end of day as LocalDateTime
     * 
     * @param date The date
     * @return LocalDateTime at 23:59:59.999999999 of the given date
     */
    public static LocalDateTime getEndOfDay(LocalDate date) {
        return date.atTime(LocalTime.MAX);
    }

    /**
     * Check if a date is today
     * 
     * @param date The date to check
     * @return true if the date is today, false otherwise
     */
    public static boolean isToday(LocalDate date) {
        return date.equals(LocalDate.now());
    }
}

