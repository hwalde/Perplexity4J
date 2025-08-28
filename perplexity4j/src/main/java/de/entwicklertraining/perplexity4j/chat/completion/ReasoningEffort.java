package de.entwicklertraining.perplexity4j.chat.completion;

/**
 * Enumeration for reasoning effort levels in Perplexity deep research models.
 * Controls how much computational effort the AI dedicates to each query.
 * <p>
 * <b>WARNING:</b> This parameter is ONLY applicable for sonar-deep-research model.
 * Using this parameter with other models will have no effect.
 */
public enum ReasoningEffort {
    
    /**
     * Low effort - provides faster, simpler answers with reduced token usage.
     * Best for straightforward queries that don't require deep analysis.
     */
    LOW("low"),
    
    /**
     * Medium effort - offers a balanced approach between speed and thoroughness.
     * Default level when used with sonar-deep-research.
     */
    MEDIUM("medium"),
    
    /**
     * High effort - delivers deeper, more thorough responses with increased token usage.
     * Best for complex research questions requiring comprehensive analysis.
     */
    HIGH("high");
    
    private final String value;
    
    ReasoningEffort(String value) {
        this.value = value;
    }
    
    /**
     * Returns the string value used in API requests.
     * @return the reasoning effort identifier string
     */
    public String getValue() {
        return value;
    }
    
    @Override
    public String toString() {
        return value;
    }
    
    /**
     * Parse a reasoning effort string to enum value.
     * @param value the reasoning effort string
     * @return the corresponding enum value
     * @throws IllegalArgumentException if the reasoning effort is not recognized
     */
    public static ReasoningEffort fromString(String value) {
        for (ReasoningEffort effort : values()) {
            if (effort.value.equals(value)) {
                return effort;
            }
        }
        throw new IllegalArgumentException("Unknown reasoning effort: " + value);
    }
}