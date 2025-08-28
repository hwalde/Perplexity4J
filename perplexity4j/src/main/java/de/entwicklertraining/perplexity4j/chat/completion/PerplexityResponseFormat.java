package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONObject;

/**
 * Represents the "response_format" parameter for Perplexity Chat Completions.
 * Enables structured response formatting to ensure consistent, machine-readable outputs.
 * <p>
 * <b>Supports two types of structured outputs:</b>
 * <ul>
 *   <li><b>JSON Schema:</b> {@code { "type": "json_schema", "json_schema": { "schema": { ... } } }}</li>
 *   <li><b>Regex:</b> {@code { "type": "regex", "regex": { "regex": "pattern" } }} (only for "sonar" model)</li>
 * </ul>
 * <p>
 * <b>Key differences from OpenAI:</b>
 * <ul>
 *   <li>No "name" or "strict" parameters required for JSON Schema</li>
 *   <li>Regex format available (only for sonar model)</li>
 *   <li>Simplified schema definition structure</li>
 * </ul>
 * <p>
 * <b>Example usage:</b>
 * <pre>
 *   // JSON Schema format
 *   PerplexityResponseFormat.forJsonSchema(mySchema)
 *   
 *   // Regex format (only for sonar model)
 *   PerplexityResponseFormat.forRegex("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")
 * </pre>
 * <p>
 * <b>Important Notes:</b>
 * <ul>
 *   <li>Recursive schemas are not supported</li>
 *   <li>Unconstrained objects (dict[str, Any]) are not supported</li>
 *   <li>First request with new schema may incur 10-30 second delay</li>
 *   <li>Links in JSON responses may be unreliable - use search_results field instead</li>
 * </ul>
 */
public sealed interface PerplexityResponseFormat permits PerplexityJsonSchemaFormat, PerplexityRegexFormat {

    /**
     * Returns the JSON object that can be attached to the request body under "response_format".
     * @return JSON object representing this response format
     */
    JSONObject toJson();

    /**
     * Returns the format type ("json_schema" or "regex").
     * @return the format type string
     */
    String getType();

    /**
     * Create a response format using JSON Schema for structured output.
     * Supported by all models except specific limitations.
     * 
     * @param schema The JSON schema definition
     * @return PerplexityResponseFormat instance for JSON Schema
     */
    static PerplexityResponseFormat forJsonSchema(PerplexityJsonSchema schema) {
        return new PerplexityJsonSchemaFormat(schema);
    }

    /**
     * Create a response format using regular expression pattern.
     * <p>
     * <b>WARNING:</b> Regex format is only supported by the "sonar" model.
     * Using with other models will result in an error.
     * 
     * @param regex The regular expression pattern string
     * @return PerplexityResponseFormat instance for Regex
     * @throws IllegalArgumentException if regex pattern is null or empty
     */
    static PerplexityResponseFormat forRegex(String regex) {
        if (regex == null || regex.trim().isEmpty()) {
            throw new IllegalArgumentException("Regex pattern cannot be null or empty");
        }
        return new PerplexityRegexFormat(regex);
    }

    /**
     * Validates if this response format is compatible with the given model.
     * 
     * @param model The model to check compatibility with
     * @return true if compatible, false otherwise
     */
    default boolean isCompatibleWith(PerplexityModel model) {
        if (this instanceof PerplexityRegexFormat) {
            return model.supportsRegexFormat();
        }
        return true; // JSON Schema supported by all models
    }
}