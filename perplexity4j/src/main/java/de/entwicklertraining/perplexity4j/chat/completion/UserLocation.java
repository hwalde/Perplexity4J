package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONObject;

/**
 * Represents a user's geographical location for refining search results based on geographic context.
 * 
 * The user location filter helps tailor search results by incorporating geographic context,
 * making it particularly useful for queries where location significantly impacts relevance.
 * 
 * <b>Key Benefits:</b>
 * • Finding local businesses, services, or events
 * • Getting region-specific news and information
 * • Understanding location-specific regulations or customs
 * • Receiving culturally and geographically relevant results
 * 
 * <b>Accuracy Recommendations:</b>
 * For maximum accuracy, provide as many location fields as possible:
 * 1. <b>All Fields (Recommended)</b>: country + region + city + coordinates
 * 2. <b>City and Region</b>: Significantly improves accuracy without exact coordinates
 * 3. <b>Coordinates Only</b>: High precision when exact location is known
 * 4. <b>Country Only</b>: Broader geographic context
 * 
 * <b>Supported Country Codes:</b>
 * Use standard two-letter ISO 3166-1 alpha-2 codes (e.g., "US", "GB", "DE", "FR", "JP", "CA")
 * 
 * <b>Usage Examples:</b>
 * <pre>
 * // All fields for maximum accuracy (recommended)
 * UserLocation comprehensive = new UserLocation(
 *     37.7749,           // latitude
 *     -122.4194,         // longitude
 *     "US",              // country (2-letter ISO code)
 *     "California",      // region/state/province
 *     "San Francisco"    // city
 * );
 * 
 * // City and region (good accuracy)
 * UserLocation cityRegion = UserLocation.cityRegion("Paris", "Île-de-France", "FR");
 * 
 * // Coordinates only (high precision)
 * UserLocation coords = UserLocation.coordinates(48.8566, 2.3522);
 * 
 * // Country only (broad context)
 * UserLocation country = new UserLocation(null, null, "US", null, null);
 * </pre>
 * 
 * <b>Best Practices:</b>
 * • Each additional field improves search accuracy and relevance
 * • Use commonly recognized city names ("New York City" or "NYC")
 * • Match standard administrative divisions for regions (states, provinces, etc.)
 * • Validate coordinates: latitude (-90 to 90), longitude (-180 to 180)
 * • Consider user privacy when collecting location data
 * 
 * <b>Performance Considerations:</b>
 * • More specific location data generally improves result relevance
 * • Location filtering works alongside other search parameters
 * • Incorrect data may lead to irrelevant results
 * 
 * @param latitude The latitude coordinate (-90.0 to 90.0, can be null)
 * @param longitude The longitude coordinate (-180.0 to 180.0, can be null) 
 * @param country The two-letter ISO country code (e.g., "US", "DE", "FR", can be null)
 * @param region The region/state/province name (e.g., "California", "Ontario", "Île-de-France", can be null)
 * @param city The city name (e.g., "San Francisco", "New York City", "Paris", can be null)
 */
public record UserLocation(
        Double latitude,
        Double longitude,
        String country,
        String region,
        String city
) {

    /**
     * Creates a UserLocation with all fields specified.
     * 
     * @param latitude The latitude coordinate
     * @param longitude The longitude coordinate
     * @param country The two-letter ISO country code
     * @param region The region/state/province name
     * @param city The city name
     */
    public UserLocation {
        // Validate latitude
        if (latitude != null && (latitude < -90.0 || latitude > 90.0)) {
            throw new IllegalArgumentException("Latitude must be between -90 and 90 degrees");
        }
        
        // Validate longitude
        if (longitude != null && (longitude < -180.0 || longitude > 180.0)) {
            throw new IllegalArgumentException("Longitude must be between -180 and 180 degrees");
        }
        
        // Validate country code format (basic check)
        if (country != null && (country.length() != 2 || !country.matches("[A-Z]{2}"))) {
            throw new IllegalArgumentException("Country must be a 2-letter ISO country code (e.g., 'US', 'DE')");
        }
        
        // Basic validation for non-empty strings
        if (region != null && region.trim().isEmpty()) {
            throw new IllegalArgumentException("Region cannot be empty");
        }
        if (city != null && city.trim().isEmpty()) {
            throw new IllegalArgumentException("City cannot be empty");
        }
    }

    /**
     * Creates a UserLocation with only coordinates.
     * 
     * @param latitude The latitude coordinate
     * @param longitude The longitude coordinate
     * @return UserLocation with coordinates only
     */
    public static UserLocation coordinates(double latitude, double longitude) {
        return new UserLocation(latitude, longitude, null, null, null);
    }

    /**
     * Creates a UserLocation with city and region.
     * 
     * @param city The city name
     * @param region The region/state name
     * @param country The two-letter country code
     * @return UserLocation with city and region information
     */
    public static UserLocation cityRegion(String city, String region, String country) {
        return new UserLocation(null, null, country, region, city);
    }

    /**
     * Creates a UserLocation with only city and country.
     * 
     * @param city The city name
     * @param country The two-letter country code
     * @return UserLocation with city and country information
     */
    public static UserLocation cityCountry(String city, String country) {
        return new UserLocation(null, null, country, null, city);
    }

    /**
     * Returns true if this location has coordinate information.
     * 
     * @return true if both latitude and longitude are specified
     */
    public boolean hasCoordinates() {
        return latitude != null && longitude != null;
    }

    /**
     * Returns true if this location has any geographical information.
     * 
     * @return true if at least one field is specified
     */
    public boolean hasLocationInfo() {
        return latitude != null || longitude != null || 
               country != null || region != null || city != null;
    }

    /**
     * Converts this UserLocation to a JSON object for API requests.
     * Only includes non-null fields in the JSON output.
     * 
     * @return JSON representation of this location
     */
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        
        if (latitude != null) {
            json.put("latitude", latitude);
        }
        if (longitude != null) {
            json.put("longitude", longitude);
        }
        if (country != null) {
            json.put("country", country);
        }
        if (region != null) {
            json.put("region", region);
        }
        if (city != null) {
            json.put("city", city);
        }
        
        return json;
    }

    /**
     * Builder class for creating UserLocation instances with a fluent API.
     */
    public static final class Builder {
        private Double latitude;
        private Double longitude;
        private String country;
        private String region;
        private String city;

        /**
         * Sets the latitude coordinate.
         * 
         * @param latitude The latitude (-90 to 90 degrees)
         * @return this builder for chaining
         */
        public Builder latitude(double latitude) {
            this.latitude = latitude;
            return this;
        }

        /**
         * Sets the longitude coordinate.
         * 
         * @param longitude The longitude (-180 to 180 degrees)
         * @return this builder for chaining
         */
        public Builder longitude(double longitude) {
            this.longitude = longitude;
            return this;
        }

        /**
         * Sets both coordinates at once.
         * 
         * @param latitude The latitude (-90 to 90 degrees)
         * @param longitude The longitude (-180 to 180 degrees)
         * @return this builder for chaining
         */
        public Builder coordinates(double latitude, double longitude) {
            this.latitude = latitude;
            this.longitude = longitude;
            return this;
        }

        /**
         * Sets the country code.
         * 
         * @param country Two-letter ISO country code (e.g., "US", "DE")
         * @return this builder for chaining
         */
        public Builder country(String country) {
            this.country = country;
            return this;
        }

        /**
         * Sets the region/state/province.
         * 
         * @param region The region name
         * @return this builder for chaining
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        /**
         * Sets the city name.
         * 
         * @param city The city name
         * @return this builder for chaining
         */
        public Builder city(String city) {
            this.city = city;
            return this;
        }

        /**
         * Builds the UserLocation instance.
         * 
         * @return the configured UserLocation
         */
        public UserLocation build() {
            return new UserLocation(latitude, longitude, country, region, city);
        }
    }

    /**
     * Creates a new Builder instance.
     * 
     * @return new Builder for creating UserLocation
     */
    public static Builder builder() {
        return new Builder();
    }
}