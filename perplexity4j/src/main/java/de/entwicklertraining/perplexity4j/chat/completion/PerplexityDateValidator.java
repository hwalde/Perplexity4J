package de.entwicklertraining.perplexity4j.chat.completion;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Utility class for validating and formatting dates used in Perplexity API requests.
 * Perplexity requires dates in MM/DD/YYYY format for various filter parameters.
 * <p>
 * Supported date formats for input:
 * <ul>
 *   <li>MM/DD/YYYY (Perplexity format)</li>
 *   <li>YYYY-MM-DD (ISO format)</li>
 *   <li>MM-DD-YYYY</li>
 *   <li>DD.MM.YYYY (European format)</li>
 * </ul>
 */
public final class PerplexityDateValidator {

    // Perplexity's required date format
    private static final DateTimeFormatter PERPLEXITY_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy");
    
    // Supported input formats
    private static final DateTimeFormatter[] INPUT_FORMATS = {
        DateTimeFormatter.ofPattern("MM/dd/yyyy"),     // Already in correct format
        DateTimeFormatter.ofPattern("yyyy-MM-dd"),     // ISO format
        DateTimeFormatter.ofPattern("MM-dd-yyyy"),     // Alternative format
        DateTimeFormatter.ofPattern("dd.MM.yyyy"),     // European format
        DateTimeFormatter.ofPattern("dd/MM/yyyy")      // Alternative European
    };

    private PerplexityDateValidator() {
        // Utility class
    }

    /**
     * Validates and formats a date string to Perplexity's required MM/DD/YYYY format.
     * Accepts various input formats and converts them to the standard format.
     * 
     * @param dateString the input date string
     * @return formatted date string in MM/DD/YYYY format
     * @throws IllegalArgumentException if the date string is invalid or cannot be parsed
     */
    public static String validateAndFormat(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            throw new IllegalArgumentException("Date string cannot be null or empty");
        }

        String trimmed = dateString.trim();
        
        // Try to parse with each supported format
        for (DateTimeFormatter formatter : INPUT_FORMATS) {
            try {
                LocalDate date = LocalDate.parse(trimmed, formatter);
                return date.format(PERPLEXITY_FORMAT);
            } catch (DateTimeParseException e) {
                // Try next format
            }
        }
        
        throw new IllegalArgumentException(
            "Invalid date format: '" + dateString + "'. " +
            "Supported formats: MM/DD/YYYY, YYYY-MM-DD, MM-DD-YYYY, DD.MM.YYYY, DD/MM/YYYY"
        );
    }

    /**
     * Validates that a date string is in the correct Perplexity format (MM/DD/YYYY).
     * 
     * @param dateString the date string to validate
     * @return true if the date is in correct format and valid
     */
    public static boolean isValidPerplexityFormat(String dateString) {
        try {
            LocalDate.parse(dateString, PERPLEXITY_FORMAT);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Creates a date string from individual components.
     * 
     * @param month the month (1-12)
     * @param day the day (1-31)
     * @param year the year (e.g., 2025)
     * @return formatted date string in MM/DD/YYYY format
     * @throws IllegalArgumentException if the date components are invalid
     */
    public static String createDate(int month, int day, int year) {
        try {
            LocalDate date = LocalDate.of(year, month, day);
            return date.format(PERPLEXITY_FORMAT);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid date components: " + month + "/" + day + "/" + year, e);
        }
    }

    /**
     * Creates a date string from a LocalDate object.
     * 
     * @param date the LocalDate to format
     * @return formatted date string in MM/DD/YYYY format
     * @throws IllegalArgumentException if date is null
     */
    public static String formatDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        return date.format(PERPLEXITY_FORMAT);
    }

    /**
     * Parses a Perplexity-formatted date string to LocalDate.
     * 
     * @param perplexityDate date string in MM/DD/YYYY format
     * @return LocalDate object
     * @throws IllegalArgumentException if the date format is invalid
     */
    public static LocalDate parsePerplexityDate(String perplexityDate) {
        try {
            return LocalDate.parse(perplexityDate, PERPLEXITY_FORMAT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid Perplexity date format: " + perplexityDate, e);
        }
    }

    /**
     * Common date utilities for typical use cases.
     */
    public static final class CommonDates {
        
        /**
         * Gets today's date in Perplexity format.
         * @return today's date as MM/DD/YYYY string
         */
        public static String today() {
            return LocalDate.now().format(PERPLEXITY_FORMAT);
        }

        /**
         * Gets yesterday's date in Perplexity format.
         * @return yesterday's date as MM/DD/YYYY string
         */
        public static String yesterday() {
            return LocalDate.now().minusDays(1).format(PERPLEXITY_FORMAT);
        }

        /**
         * Gets a date N days ago in Perplexity format.
         * @param days number of days ago
         * @return date as MM/DD/YYYY string
         */
        public static String daysAgo(int days) {
            return LocalDate.now().minusDays(days).format(PERPLEXITY_FORMAT);
        }

        /**
         * Gets a date N weeks ago in Perplexity format.
         * @param weeks number of weeks ago
         * @return date as MM/DD/YYYY string
         */
        public static String weeksAgo(int weeks) {
            return LocalDate.now().minusWeeks(weeks).format(PERPLEXITY_FORMAT);
        }

        /**
         * Gets a date N months ago in Perplexity format.
         * @param months number of months ago
         * @return date as MM/DD/YYYY string
         */
        public static String monthsAgo(int months) {
            return LocalDate.now().minusMonths(months).format(PERPLEXITY_FORMAT);
        }

        /**
         * Gets a date N years ago in Perplexity format.
         * @param years number of years ago
         * @return date as MM/DD/YYYY string
         */
        public static String yearsAgo(int years) {
            return LocalDate.now().minusYears(years).format(PERPLEXITY_FORMAT);
        }

        private CommonDates() {
            // Utility class
        }
    }
}