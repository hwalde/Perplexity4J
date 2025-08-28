package de.entwicklertraining.perplexity4j.chat.completion;

/**
 * Enumeration for search context size options that control how much search context is retrieved from the web.
 * 
 * The search_context_size parameter allows you to balance between cost efficiency and comprehensiveness
 * by controlling how much search information is retrieved during query resolution.
 * 
 * <b>Key Considerations:</b>
 * • <b>Cost Impact</b>: Higher context sizes increase search costs due to more extensive web retrieval
 * • <b>Response Quality</b>: More context generally leads to more comprehensive and detailed answers
 * • <b>Performance</b>: Larger context sizes may slightly increase response latency
 * • <b>Use Case Matching</b>: Choose the appropriate level based on query complexity and requirements
 * 
 * <b>Selection Guidelines:</b>
 * • Use LOW for simple factual queries or when operating under strict cost constraints
 * • Use MEDIUM (default) for general use cases requiring balanced cost and quality
 * • Use HIGH for deep research, exploratory questions, or when comprehensive coverage is critical
 * 
 * <b>Best Practices:</b>
 * • Start with MEDIUM for most applications and adjust based on results
 * • Consider defaulting to LOW for high-volume endpoints to control costs
 * • Upgrade to HIGH selectively for complex user queries requiring extensive research
 * • Combine with domain filters for more focused and cost-effective searches
 * • Monitor token usage patterns to optimize cost vs. quality balance
 * 
 * <b>Performance Impact:</b>
 * • LOW: Fastest responses, minimal search overhead
 * • MEDIUM: Balanced response time and search comprehensiveness
 * • HIGH: Slower responses due to extensive search and reranking processes
 * 
 * Used within the web_search_options parameter to fine-tune search behavior.
 */
public enum SearchContextSize {
    
    /**
     * Low context size - minimizes search context for cost optimization.
     * 
     * Characteristics:
     * • Lowest cost per request
     * • Fastest response times
     * • Limited search context retrieved
     * • Suitable for straightforward, factual queries
     * 
     * Best used for:
     * • Simple factual lookups ("What is the capital of France?")
     * • Basic definitions and explanations
     * • High-volume applications prioritizing cost control
     * • Quick answers where comprehensive context isn't needed
     * • Applications with strict token budget constraints
     * 
     * Trade-offs:
     * • May miss nuanced information or comprehensive coverage
     * • Less detailed answers compared to higher context sizes
     * • May not capture complex relationships between topics
     */
    LOW("low"),
    
    /**
     * Medium context size - balanced approach providing good cost-to-quality ratio.
     * 
     * Characteristics:
     * • Moderate cost per request
     * • Reasonable response times
     * • Adequate search context for most use cases
     * • Default recommendation for general applications
     * 
     * Best used for:
     * • General information queries and research
     * • Business applications requiring reliable answers
     * • Educational content and explanations
     * • Most production use cases
     * • Applications balancing cost and quality requirements
     * 
     * Benefits:
     * • Good balance between comprehensiveness and efficiency
     * • Suitable for most query types and complexity levels
     * • Predictable performance and cost characteristics
     * • Reliable quality for standard information needs
     */
    MEDIUM("medium"),
    
    /**
     * High context size - maximizes search context for comprehensive, detailed responses.
     * 
     * Characteristics:
     * • Highest cost per request
     * • Longer response times due to extensive search processing
     * • Maximum search context retrieval and analysis
     * • Superior depth and comprehensiveness
     * 
     * Best used for:
     * • Deep research and exploratory analysis
     * • Complex, multi-faceted questions requiring thorough coverage
     * • Academic research and literature reviews
     * • Professional analysis requiring extensive citations and evidence
     * • Critical decisions where comprehensive information is essential
     * 
     * Benefits:
     * • Most thorough and nuanced responses
     * • Comprehensive coverage of complex topics
     * • Better handling of multi-step reasoning
     * • Rich context for detailed analysis and comparisons
     * • Superior citation and evidence coverage
     * 
     * Trade-offs:
     * • Higher cost due to extensive web retrieval
     * • Increased response latency
     * • May include more information than needed for simple queries
     */
    HIGH("high");
    
    private final String value;
    
    SearchContextSize(String value) {
        this.value = value;
    }
    
    /**
     * Returns the string value used in API requests.
     * @return the search context size identifier string
     */
    public String getValue() {
        return value;
    }
    
    @Override
    public String toString() {
        return value;
    }
    
    /**
     * Parse a search context size string to enum value.
     * @param value the search context size string
     * @return the corresponding enum value
     * @throws IllegalArgumentException if the search context size is not recognized
     */
    public static SearchContextSize fromString(String value) {
        for (SearchContextSize size : values()) {
            if (size.value.equals(value)) {
                return size;
            }
        }
        throw new IllegalArgumentException("Unknown search context size: " + value);
    }
}