package de.entwicklertraining.perplexity4j.chat.completion;

/**
 * The status of an asynchronous processing job.
 */
public enum PerplexityAsyncStatus {
    CREATED("CREATED"),
    IN_PROGRESS("IN_PROGRESS"), 
    COMPLETED("COMPLETED"),
    FAILED("FAILED");

    private final String value;

    PerplexityAsyncStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static PerplexityAsyncStatus fromString(String value) {
        for (PerplexityAsyncStatus status : PerplexityAsyncStatus.values()) {
            if (status.value.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + value);
    }
}