package de.entwicklertraining.perplexity4j.chat.completion;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Represents a search result returned by Perplexity's web search functionality.
 * Contains information about sources that were used to generate the response.
 * <p>
 * Search results are returned in the API response under the "search_results" field
 * and provide transparency about the sources used by the model.
 * 
 * @param title The title of the search result source
 * @param url The URL of the search result source  
 * @param date The publication or last modified date of the source (nullable, in YYYY-MM-DD format)
 */
public record SearchResult(
        String title,
        String url,
        String date
) {

    /**
     * Creates a SearchResult with validation.
     * 
     * @param title The title of the result (cannot be null or empty)
     * @param url The URL of the result (cannot be null or empty)
     * @param date The date string in YYYY-MM-DD format (can be null)
     */
    public SearchResult {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("URL cannot be null or empty");
        }
        
        // Validate date format if provided
        if (date != null && !date.trim().isEmpty()) {
            try {
                LocalDate.parse(date);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Date must be in YYYY-MM-DD format, got: " + date, e);
            }
        }
    }

    /**
     * Creates a SearchResult without a date.
     * 
     * @param title The title of the result
     * @param url The URL of the result
     * @return SearchResult instance without date
     */
    public static SearchResult withoutDate(String title, String url) {
        return new SearchResult(title, url, null);
    }

    /**
     * Returns true if this result has a date.
     * 
     * @return true if date is specified and not empty
     */
    public boolean hasDate() {
        return date != null && !date.trim().isEmpty();
    }

    /**
     * Parses the date string to a LocalDate if available.
     * 
     * @return LocalDate instance if date is present, null otherwise
     * @throws DateTimeParseException if date format is invalid
     */
    public LocalDate getParsedDate() {
        if (!hasDate()) {
            return null;
        }
        return LocalDate.parse(date);
    }

    /**
     * Returns a short representation of the URL for display purposes.
     * Extracts the domain name from the URL.
     * 
     * @return domain name or original URL if parsing fails
     */
    public String getDomain() {
        try {
            java.net.URL urlObj = new java.net.URL(url);
            return urlObj.getHost();
        } catch (Exception e) {
            return url; // fallback to original URL
        }
    }

    /**
     * Returns a formatted string representation suitable for display.
     * 
     * @return formatted string with title, domain, and date if available
     */
    public String toDisplayString() {
        StringBuilder sb = new StringBuilder();
        sb.append(title);
        sb.append(" (").append(getDomain()).append(")");
        if (hasDate()) {
            sb.append(" - ").append(date);
        }
        return sb.toString();
    }
}