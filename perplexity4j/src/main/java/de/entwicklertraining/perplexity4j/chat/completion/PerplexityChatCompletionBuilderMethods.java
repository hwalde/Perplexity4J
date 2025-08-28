package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Common builder methods shared between normal and async chat completion request builders.
 * This interface provides default implementations using a Map-based storage strategy to eliminate
 * code duplication between different builder implementations.
 * 
 * <p>The interface uses a Map&lt;String, Object&gt; strategy where implementing classes provide
 * a getBuilderData() method that returns the map for storing builder state. All builder methods
 * are implemented as default methods that store values in this map.</p>
 * 
 * @param <T> The concrete builder type for method chaining
 */
public interface PerplexityChatCompletionBuilderMethods<T> {

    /**
     * Abstract method that concrete builders must implement to provide access to the builder data map.
     * This map is used to store all builder state and configuration.
     * 
     * @return The map containing builder data
     */
    Map<String, Object> getBuilderData();

    /**
     * Sets the model to be used for the chat completion.
     * Different models have different capabilities and performance characteristics.
     * 
     * @param model The Perplexity model to use (e.g., PerplexityModel.LLAMA_3_1_SONAR_LARGE_ONLINE)
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T model(PerplexityModel model) {
        getBuilderData().put("model", model);
        return (T) this;
    }

    /**
     * Adds a system message to the conversation.
     * System messages help set the behavior and context for the assistant.
     * 
     * @param content The content of the system message
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T addSystemMessage(String content) {
        @SuppressWarnings("unchecked")
        List<JSONObject> messages = (List<JSONObject>) getBuilderData().computeIfAbsent("messages", k -> new ArrayList<JSONObject>());
        messages.add(new JSONObject().put("role", "system").put("content", content));
        return (T) this;
    }

    /**
     * Adds a user message to the conversation.
     * User messages represent the input from the user that the assistant should respond to.
     * 
     * @param content The content of the user message
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T addUserMessage(String content) {
        @SuppressWarnings("unchecked")
        List<JSONObject> messages = (List<JSONObject>) getBuilderData().computeIfAbsent("messages", k -> new ArrayList<JSONObject>());
        messages.add(new JSONObject().put("role", "user").put("content", content));
        return (T) this;
    }

    /**
     * Adds an assistant message to the conversation.
     * Assistant messages represent previous responses from the AI, useful for multi-turn conversations.
     * 
     * @param content The content of the assistant message
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T addAssistantMessage(String content) {
        @SuppressWarnings("unchecked")
        List<JSONObject> messages = (List<JSONObject>) getBuilderData().computeIfAbsent("messages", k -> new ArrayList<JSONObject>());
        messages.add(new JSONObject().put("role", "assistant").put("content", content));
        return (T) this;
    }

    /**
     * Sets the maximum number of tokens to generate in the response.
     * Controls the length of the generated response. Note that this includes both
     * the prompt and the response tokens.
     * 
     * @param maxTokens The maximum number of tokens (must be positive)
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T maxTokens(Integer maxTokens) {
        getBuilderData().put("maxTokens", maxTokens);
        return (T) this;
    }

    /**
     * Sets the temperature for response generation.
     * Higher values (closer to 1.0) make responses more creative and varied,
     * while lower values (closer to 0.0) make responses more deterministic and focused.
     * 
     * @param temperature The temperature value (typically between 0.0 and 1.0)
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T temperature(Double temperature) {
        getBuilderData().put("temperature", temperature);
        return (T) this;
    }

    /**
     * Sets the top-p (nucleus sampling) parameter.
     * Controls diversity via nucleus sampling: 0.5 means half of all likelihood-weighted
     * options are considered. Lower values make responses more focused.
     * 
     * @param topP The top-p value (between 0.0 and 1.0)
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T topP(Double topP) {
        getBuilderData().put("topP", topP);
        return (T) this;
    }

    /**
     * Sets domains to restrict web search results to.
     * Only search results from the specified domains will be considered.
     * 
     * @param domains List of domain names (e.g., ["arxiv.org", "nature.com"])
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T searchDomainFilter(List<String> domains) {
        getBuilderData().put("searchDomainFilter", domains);
        return (T) this;
    }

    /**
     * Controls whether images should be included in the response.
     * When enabled, relevant images may be included with search results.
     * 
     * @param returnImages Whether to return images in the response
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T returnImages(Boolean returnImages) {
        getBuilderData().put("returnImages", returnImages);
        return (T) this;
    }

    /**
     * Controls whether related questions should be included in the response.
     * When enabled, the API may suggest follow-up questions related to the topic.
     * 
     * @param returnRelatedQuestions Whether to return related questions
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T returnRelatedQuestions(Boolean returnRelatedQuestions) {
        getBuilderData().put("returnRelatedQuestions", returnRelatedQuestions);
        return (T) this;
    }

    /**
     * Sets the recency filter for search results.
     * Controls how recent the search results should be.
     * 
     * @param filter The recency filter (e.g., "month", "week", "day")
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T searchRecencyFilter(String filter) {
        getBuilderData().put("searchRecencyFilter", filter);
        return (T) this;
    }

    /**
     * Sets the top-k parameter for response generation.
     * Limits the number of tokens considered for each step of generation.
     * 
     * @param topK The top-k value (positive integer)
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T topK(Integer topK) {
        getBuilderData().put("topK", topK);
        return (T) this;
    }

    /**
     * Controls whether the response should be streamed.
     * When enabled, the response is returned as a stream of tokens rather than all at once.
     * Note: Async requests do not support streaming.
     * 
     * @param stream Whether to stream the response
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T stream(Boolean stream) {
        getBuilderData().put("stream", stream);
        return (T) this;
    }

    /**
     * Sets the presence penalty for response generation.
     * Positive values penalize new tokens based on whether they appear in the text so far,
     * increasing the model's likelihood to talk about new topics.
     * 
     * @param presencePenalty The presence penalty value (typically between -2.0 and 2.0)
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T presencePenalty(Double presencePenalty) {
        getBuilderData().put("presencePenalty", presencePenalty);
        return (T) this;
    }

    /**
     * Sets the frequency penalty for response generation.
     * Positive values penalize new tokens based on their existing frequency in the text,
     * decreasing the model's likelihood to repeat the same line verbatim.
     * 
     * @param frequencyPenalty The frequency penalty value (typically between -2.0 and 2.0)
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T frequencyPenalty(Double frequencyPenalty) {
        getBuilderData().put("frequencyPenalty", frequencyPenalty);
        return (T) this;
    }

    /**
     * Sets the search mode for web search results.
     * Controls the type of search performed when gathering information.
     * 
     * @param searchMode The search mode (e.g., SearchMode.ACADEMIC for academic sources)
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T searchMode(SearchMode searchMode) {
        getBuilderData().put("searchMode", searchMode);
        return (T) this;
    }

    /**
     * Sets the reasoning effort level for the model.
     * Controls how much computational effort the model should expend on reasoning.
     * 
     * @param reasoningEffort The reasoning effort level
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T reasoningEffort(ReasoningEffort reasoningEffort) {
        getBuilderData().put("reasoningEffort", reasoningEffort);
        return (T) this;
    }

    /**
     * Sets the response format for structured output.
     * Controls how the model formats its response (JSON schema, regex, etc.).
     * 
     * @param responseFormat The response format specification
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T responseFormat(PerplexityResponseFormat responseFormat) {
        getBuilderData().put("responseFormat", responseFormat);
        return (T) this;
    }

    /**
     * Controls whether web search is disabled for this request.
     * When disabled, the model will rely only on its training data.
     * 
     * @param disableSearch Whether to disable web search
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T disableSearch(boolean disableSearch) {
        getBuilderData().put("disableSearch", disableSearch);
        return (T) this;
    }

    /**
     * Controls whether the search classifier is enabled.
     * The search classifier determines whether a search is needed for a given query.
     * 
     * @param enableSearchClassifier Whether to enable the search classifier
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T enableSearchClassifier(boolean enableSearchClassifier) {
        getBuilderData().put("enableSearchClassifier", enableSearchClassifier);
        return (T) this;
    }

    /**
     * Sets the earliest date for search results.
     * Only search results published on or after this date will be considered.
     * 
     * @param date The date in ISO format (YYYY-MM-DD) or relative format
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T searchAfterDate(String date) {
        getBuilderData().put("searchAfterDateFilter", PerplexityDateValidator.validateAndFormat(date));
        return (T) this;
    }

    /**
     * Sets the latest date for search results.
     * Only search results published on or before this date will be considered.
     * 
     * @param date The date in ISO format (YYYY-MM-DD) or relative format
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T searchBeforeDate(String date) {
        getBuilderData().put("searchBeforeDateFilter", PerplexityDateValidator.validateAndFormat(date));
        return (T) this;
    }

    /**
     * Sets the earliest last-updated date for search results.
     * Only search results last updated on or after this date will be considered.
     * 
     * @param date The date in ISO format (YYYY-MM-DD) or relative format
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T lastUpdatedAfter(String date) {
        getBuilderData().put("lastUpdatedAfterFilter", PerplexityDateValidator.validateAndFormat(date));
        return (T) this;
    }

    /**
     * Sets the latest last-updated date for search results.
     * Only search results last updated on or before this date will be considered.
     * 
     * @param date The date in ISO format (YYYY-MM-DD) or relative format
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T lastUpdatedBefore(String date) {
        getBuilderData().put("lastUpdatedBeforeFilter", PerplexityDateValidator.validateAndFormat(date));
        return (T) this;
    }

    /**
     * Sets advanced web search options.
     * Provides fine-grained control over search behavior and parameters.
     * 
     * @param webSearchOptions The web search options configuration
     * @return This builder instance for method chaining
     */
    @SuppressWarnings("unchecked")
    default T webSearchOptions(WebSearchOptions webSearchOptions) {
        getBuilderData().put("webSearchOptions", webSearchOptions);
        return (T) this;
    }

    // Convenience methods with extensive documentation

    /**
     * Convenience method to enable academic search mode.
     * This is equivalent to calling searchMode(SearchMode.ACADEMIC).
     * Academic search mode prioritizes scholarly and academic sources.
     * 
     * @return This builder instance for method chaining
     */
    default T academicSearch() {
        return searchMode(SearchMode.ACADEMIC);
    }

    /**
     * Sets the response format to use a JSON schema.
     * The model will format its response according to the specified schema structure.
     * 
     * <p>Example usage:</p>
     * <pre>
     * var schema = PerplexityJsonSchema.builder()
     *     .type("object")
     *     .addProperty("title", PerplexityJsonSchema.stringType())
     *     .addProperty("summary", PerplexityJsonSchema.stringType())
     *     .addRequired("title", "summary")
     *     .build();
     * 
     * builder.jsonSchema(schema);
     * </pre>
     * 
     * @param schema The JSON schema to enforce for the response
     * @return This builder instance for method chaining
     */
    default T jsonSchema(PerplexityJsonSchema schema) {
        return responseFormat(PerplexityResponseFormat.forJsonSchema(schema));
    }

    /**
     * Sets the response format to match a regular expression pattern.
     * The model will format its response to match the specified regex pattern.
     * 
     * @param regex The regular expression pattern to match
     * @return This builder instance for method chaining
     */
    default T regexFormat(String regex) {
        return responseFormat(PerplexityResponseFormat.forRegex(regex));
    }

    /**
     * Sets the response format to match a predefined regex format.
     * Uses a PerplexityRegexFormat enum value for common patterns.
     * 
     * @param regex The predefined regex format to use
     * @return This builder instance for method chaining
     */
    default T regexFormat(PerplexityRegexFormat regex) {
        return responseFormat(PerplexityResponseFormat.forRegex(regex.getRegex()));
    }

    /**
     * Convenience method to disable web search.
     * This is equivalent to calling disableSearch(true).
     * When search is disabled, the model relies only on its training data.
     * 
     * @return This builder instance for method chaining
     */
    default T disableSearch() {
        return disableSearch(true);
    }

    /**
     * Convenience method to enable the search classifier.
     * This is equivalent to calling enableSearchClassifier(true).
     * The search classifier intelligently determines when web search is needed.
     * 
     * @return This builder instance for method chaining
     */
    default T enableSearchClassifier() {
        return enableSearchClassifier(true);
    }

    /**
     * Sets web search options using a builder pattern.
     * Provides a convenient way to configure web search options inline.
     * 
     * <p>Example usage:</p>
     * <pre>
     * builder.webSearchOptions(opts -> opts
     *     .maxResults(10)
     *     .includeSnippets(true)
     *     .searchDepth(SearchDepth.DEEP));
     * </pre>
     * 
     * @param configurer A consumer function that configures the web search options builder
     * @return This builder instance for method chaining
     */
    default T webSearchOptions(java.util.function.Consumer<WebSearchOptions.Builder> configurer) {
        WebSearchOptions.Builder builder = WebSearchOptions.builder();
        configurer.accept(builder);
        return webSearchOptions(builder.build());
    }
}