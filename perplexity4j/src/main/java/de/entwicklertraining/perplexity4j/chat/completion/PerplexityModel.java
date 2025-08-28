package de.entwicklertraining.perplexity4j.chat.completion;

/**
 * Enumeration of available Perplexity models.
 * These models offer different capabilities for search, reasoning, and research tasks.
 */
public enum PerplexityModel {
    
    /**
     * Lightweight search model optimized for fast responses.
     * Supports: web search, regex response format
     */
    SONAR("sonar"),
    
    /**
     * Advanced search model with enhanced capabilities.
     * Supports: web search, JSON schema response format
     */
    SONAR_PRO("sonar-pro"),
    
    /**
     * Exhaustive research model for comprehensive analysis.
     * Supports: reasoning effort parameter, deep research capabilities
     */
    SONAR_DEEP_RESEARCH("sonar-deep-research"),
    
    /**
     * Fast reasoning model for logical analysis.
     * Generates responses with reasoning tokens in &lt;think&gt; tags.
     */
    SONAR_REASONING("sonar-reasoning"),
    
    /**
     * Premier reasoning model with advanced logical capabilities.
     * Generates responses with reasoning tokens in &lt;think&gt; tags.
     */
    SONAR_REASONING_PRO("sonar-reasoning-pro");
    
    private final String value;
    
    PerplexityModel(String value) {
        this.value = value;
    }
    
    /**
     * Returns the string value used in API requests.
     * @return the model identifier string
     */
    public String getValue() {
        return value;
    }
    
    /**
     * Returns true if this model supports reasoning tokens (has &lt;think&gt; sections).
     * @return true for reasoning models
     */
    public boolean isReasoningModel() {
        return this == SONAR_REASONING || this == SONAR_REASONING_PRO;
    }
    
    /**
     * Returns true if this model supports the reasoning_effort parameter.
     * @return true for deep research models
     */
    public boolean supportsReasoningEffort() {
        return this == SONAR_DEEP_RESEARCH;
    }
    
    /**
     * Returns true if this model supports regex response format.
     * @return true for lightweight models
     */
    public boolean supportsRegexFormat() {
        return this == SONAR;
    }
    
    @Override
    public String toString() {
        return value;
    }
    
    /**
     * Parse a model string to enum value.
     * @param value the model string
     * @return the corresponding enum value
     * @throws IllegalArgumentException if the model is not recognized
     */
    public static PerplexityModel fromString(String value) {
        for (PerplexityModel model : values()) {
            if (model.value.equals(value)) {
                return model;
            }
        }
        throw new IllegalArgumentException("Unknown model: " + value);
    }
}