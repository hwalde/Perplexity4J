package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONObject;

/**
 * Configuration options for web search functionality in Perplexity models.
 * 
 * WebSearchOptions provides fine-grained control over how the model performs web searches,
 * allowing you to optimize for cost, performance, geographic relevance, and result quality.
 * Used within the web_search_options parameter to control search behavior and context.
 * 
 * <b>Key Features:</b>
 * • <b>Search Context Size</b>: Control how much search context is retrieved (cost vs. comprehensiveness)
 * • <b>User Location</b>: Geographic filtering for location-relevant results
 * • <b>Image Enhancement</b>: Improved image search relevance and quality
 * 
 * <b>Cost Optimization:</b>
 * • Use SearchContextSize.LOW for cost-sensitive applications
 * • Use SearchContextSize.HIGH for comprehensive research requiring detailed context
 * • Higher context sizes increase costs due to more extensive web retrieval
 * 
 * <b>Geographic Relevance:</b>
 * • Specify user location to get geographically relevant results
 * • Particularly useful for local businesses, regional news, or location-specific queries
 * • Supports coordinates, country codes, cities, and regions for flexible targeting
 * 
 * <b>Performance Considerations:</b>
 * • Higher context sizes may increase response latency
 * • Location filtering is processed alongside other search parameters
 * • Enhanced image search may add processing time but improves visual result relevance
 * 
 * <b>Usage Examples:</b>
 * <pre>
 * // Comprehensive research configuration
 * WebSearchOptions research = WebSearchOptions.builder()
 *     .searchContextSize(SearchContextSize.HIGH)
 *     .userLocation(UserLocation.cityCountry("San Francisco", "US"))
 *     .imageSearchRelevanceEnhanced(true)
 *     .build();
 * 
 * // Cost-optimized configuration
 * WebSearchOptions budget = WebSearchOptions.builder()
 *     .searchContextSize(SearchContextSize.LOW)
 *     .build();
 * 
 * // Location-aware configuration
 * WebSearchOptions local = WebSearchOptions.builder()
 *     .userLocation(location -> location
 *         .country("US")
 *         .region("California")
 *         .city("San Francisco")
 *         .coordinates(37.7749, -122.4194))
 *     .build();
 * 
 * // Use predefined presets
 * WebSearchOptions preset = WebSearchOptions.Presets.RESEARCH;
 * </pre>
 * 
 * <b>Best Practices:</b>
 * • Start with Presets.BALANCED for most use cases
 * • Use Presets.LOW_COST for high-volume applications
 * • Use Presets.COMPREHENSIVE for detailed research queries
 * • Provide location data when geographic context matters
 * • Monitor token usage patterns to optimize cost vs. quality balance
 */
public final class WebSearchOptions {

    private final SearchContextSize searchContextSize;
    private final UserLocation userLocation;
    private final Boolean imageSearchRelevanceEnhanced;

    private WebSearchOptions(Builder builder) {
        this.searchContextSize = builder.searchContextSize;
        this.userLocation = builder.userLocation;
        this.imageSearchRelevanceEnhanced = builder.imageSearchRelevanceEnhanced;
    }

    /**
     * Returns the search context size setting.
     * @return the search context size, or null if not set
     */
    public SearchContextSize getSearchContextSize() {
        return searchContextSize;
    }

    /**
     * Returns the user location setting.
     * @return the user location, or null if not set
     */
    public UserLocation getUserLocation() {
        return userLocation;
    }

    /**
     * Returns the image search relevance enhancement setting.
     * @return true if enhanced, false if not, null if not set
     */
    public Boolean getImageSearchRelevanceEnhanced() {
        return imageSearchRelevanceEnhanced;
    }

    /**
     * Converts this WebSearchOptions to a JSON object for API requests.
     * Only includes non-null fields in the JSON output.
     * 
     * @return JSON representation of these options
     */
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        
        if (searchContextSize != null) {
            json.put("search_context_size", searchContextSize.getValue());
        }
        
        if (userLocation != null && userLocation.hasLocationInfo()) {
            json.put("user_location", userLocation.toJson());
        }
        
        if (imageSearchRelevanceEnhanced != null) {
            json.put("image_search_relevance_enhanced", imageSearchRelevanceEnhanced);
        }
        
        return json;
    }

    /**
     * Returns true if any options are configured.
     * @return true if at least one option is set
     */
    public boolean hasOptions() {
        return searchContextSize != null || 
               (userLocation != null && userLocation.hasLocationInfo()) || 
               imageSearchRelevanceEnhanced != null;
    }

    @Override
    public String toString() {
        return "WebSearchOptions{" +
                "searchContextSize=" + searchContextSize +
                ", userLocation=" + userLocation +
                ", imageSearchRelevanceEnhanced=" + imageSearchRelevanceEnhanced +
                '}';
    }

    /**
     * Creates a new Builder instance.
     * @return new Builder for creating WebSearchOptions
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder class for creating WebSearchOptions instances with a fluent API.
     */
    public static final class Builder {
        private SearchContextSize searchContextSize;
        private UserLocation userLocation;
        private Boolean imageSearchRelevanceEnhanced;

        private Builder() {}

        /**
         * Sets the search context size.
         * Determines how much search context is retrieved for the model.
         * 
         * @param searchContextSize The context size setting
         * @return this builder for chaining
         */
        public Builder searchContextSize(SearchContextSize searchContextSize) {
            this.searchContextSize = searchContextSize;
            return this;
        }

        /**
         * Sets the user location for geography-based search refinement.
         * 
         * @param userLocation The user's location
         * @return this builder for chaining
         */
        public Builder userLocation(UserLocation userLocation) {
            this.userLocation = userLocation;
            return this;
        }

        /**
         * Configures the user location using a builder function.
         * This is a convenience method for inline location configuration.
         * 
         * @param locationConfigurer A function to configure the UserLocation builder
         * @return this builder for chaining
         */
        public Builder userLocation(java.util.function.Consumer<UserLocation.Builder> locationConfigurer) {
            UserLocation.Builder locationBuilder = UserLocation.builder();
            locationConfigurer.accept(locationBuilder);
            this.userLocation = locationBuilder.build();
            return this;
        }

        /**
         * Sets whether to enable enhanced image search relevance.
         * When enabled, improves the relevance of image search results to the user query.
         * Enhanced images will be streamed in later chunks of the response.
         * 
         * @param enhanced true to enable enhanced image search relevance
         * @return this builder for chaining
         */
        public Builder imageSearchRelevanceEnhanced(boolean enhanced) {
            this.imageSearchRelevanceEnhanced = enhanced;
            return this;
        }

        /**
         * Convenience method to set low context size for cost savings.
         * @return this builder for chaining
         */
        public Builder lowContext() {
            this.searchContextSize = SearchContextSize.LOW;
            return this;
        }

        /**
         * Convenience method to set medium context size (balanced approach).
         * @return this builder for chaining
         */
        public Builder mediumContext() {
            this.searchContextSize = SearchContextSize.MEDIUM;
            return this;
        }

        /**
         * Convenience method to set high context size for comprehensive answers.
         * @return this builder for chaining
         */
        public Builder highContext() {
            this.searchContextSize = SearchContextSize.HIGH;
            return this;
        }

        /**
         * Convenience method to enable enhanced image search.
         * @return this builder for chaining
         */
        public Builder enhancedImages() {
            this.imageSearchRelevanceEnhanced = true;
            return this;
        }

        /**
         * Builds the WebSearchOptions instance.
         * @return the configured WebSearchOptions
         */
        public WebSearchOptions build() {
            return new WebSearchOptions(this);
        }
    }

    /**
     * Pre-configured instances for common use cases.
     */
    public static final class Presets {
        
        /**
         * Low cost configuration - minimizes context for cost savings.
         */
        public static final WebSearchOptions LOW_COST = builder()
                .lowContext()
                .build();

        /**
         * Balanced configuration - good balance between cost and comprehensiveness.
         */
        public static final WebSearchOptions BALANCED = builder()
                .mediumContext()
                .build();

        /**
         * Comprehensive configuration - maximizes context for detailed answers.
         */
        public static final WebSearchOptions COMPREHENSIVE = builder()
                .highContext()
                .enhancedImages()
                .build();

        /**
         * Research configuration - optimized for research queries.
         */
        public static final WebSearchOptions RESEARCH = builder()
                .highContext()
                .enhancedImages()
                .build();

        private Presets() {
            // Utility class
        }
    }
}