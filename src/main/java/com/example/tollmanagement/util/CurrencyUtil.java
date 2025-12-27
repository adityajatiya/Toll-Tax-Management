package com.example.tollmanagement.util;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Utility class for currency formatting
 * 
 * Provides consistent currency formatting across the application
 * using Indian Rupee (INR) format.
 * 
 * In a microservices architecture, formatting logic can be:
 * - Part of a shared library
 * - Handled by an API Gateway
 * - Managed by a separate formatting service
 */
public class CurrencyUtil {

    private static final Locale INDIAN_LOCALE = new Locale("en", "IN");
    private static final NumberFormat CURRENCY_FORMATTER = NumberFormat.getCurrencyInstance(INDIAN_LOCALE);

    /**
     * Format amount as Indian Rupee
     * 
     * Example: 42500.50 -> ₹42,500.50
     * 
     * @param amount The amount to format
     * @return Formatted currency string
     */
    public static String formatRupee(double amount) {
        return CURRENCY_FORMATTER.format(amount);
    }

    /**
     * Format amount as Indian Rupee without symbol (just number with commas)
     * 
     * Example: 42500.50 -> "42,500.50"
     * 
     * @param amount The amount to format
     * @return Formatted number string
     */
    public static String formatNumber(double amount) {
        NumberFormat numberFormat = NumberFormat.getNumberInstance(INDIAN_LOCALE);
        return numberFormat.format(amount);
    }
}

