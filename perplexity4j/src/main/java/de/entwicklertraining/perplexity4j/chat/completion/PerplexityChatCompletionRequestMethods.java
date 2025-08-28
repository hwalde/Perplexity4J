package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.List;
import java.util.Map;

/**
 * Common request methods shared between normal and async chat completion requests.
 * This interface provides default implementations for all getter methods and body generation.
 */
public interface PerplexityChatCompletionRequestMethods {

    /**
     * Abstract method to access the builder data from the implementing request class.
     * @return Map containing all builder data
     */
    Map<String, Object> getBuilderData();

    // Default method implementations that access builder data
    @SuppressWarnings("unchecked")
    default PerplexityModel getModel() { 
        return (PerplexityModel) getBuilderData().get("model"); 
    }
    
    @SuppressWarnings("unchecked")
    default List<JSONObject> getMessages() { 
        return (List<JSONObject>) getBuilderData().get("messages"); 
    }
    
    default Integer getMaxTokens() { 
        return (Integer) getBuilderData().get("maxTokens"); 
    }
    
    default Double getTemperature() { 
        return (Double) getBuilderData().get("temperature"); 
    }
    
    default Double getTopP() { 
        return (Double) getBuilderData().get("topP"); 
    }
    
    @SuppressWarnings("unchecked")
    default List<String> getSearchDomainFilter() { 
        return (List<String>) getBuilderData().get("searchDomainFilter"); 
    }
    
    default Boolean getReturnImages() { 
        return (Boolean) getBuilderData().get("returnImages"); 
    }
    
    default Boolean getReturnRelatedQuestions() { 
        return (Boolean) getBuilderData().get("returnRelatedQuestions"); 
    }
    
    default String getSearchRecencyFilter() { 
        return (String) getBuilderData().get("searchRecencyFilter"); 
    }
    
    default Integer getTopK() { 
        return (Integer) getBuilderData().get("topK"); 
    }
    
    default Boolean getStream() { 
        return (Boolean) getBuilderData().get("stream"); 
    }
    
    default Double getPresencePenalty() { 
        return (Double) getBuilderData().get("presencePenalty"); 
    }
    
    default Double getFrequencyPenalty() { 
        return (Double) getBuilderData().get("frequencyPenalty"); 
    }
    
    default SearchMode getSearchMode() { 
        return (SearchMode) getBuilderData().get("searchMode"); 
    }
    
    default ReasoningEffort getReasoningEffort() { 
        return (ReasoningEffort) getBuilderData().get("reasoningEffort"); 
    }
    
    default PerplexityResponseFormat getResponseFormat() { 
        return (PerplexityResponseFormat) getBuilderData().get("responseFormat"); 
    }
    
    default Boolean getDisableSearch() { 
        return (Boolean) getBuilderData().get("disableSearch"); 
    }
    
    default Boolean getEnableSearchClassifier() { 
        return (Boolean) getBuilderData().get("enableSearchClassifier"); 
    }
    
    default String getSearchAfterDateFilter() { 
        return (String) getBuilderData().get("searchAfterDateFilter"); 
    }
    
    default String getSearchBeforeDateFilter() { 
        return (String) getBuilderData().get("searchBeforeDateFilter"); 
    }
    
    default String getLastUpdatedAfterFilter() { 
        return (String) getBuilderData().get("lastUpdatedAfterFilter"); 
    }
    
    default String getLastUpdatedBeforeFilter() { 
        return (String) getBuilderData().get("lastUpdatedBeforeFilter"); 
    }
    
    default WebSearchOptions getWebSearchOptions() { 
        return (WebSearchOptions) getBuilderData().get("webSearchOptions"); 
    }

    // Default method implementations
    default String getHttpMethod() {
        return "POST";
    }

    default String generateRequestBody() {
        JSONObject body = new JSONObject();
        body.put("model", getModel().getValue());
        body.put("messages", new JSONArray(getMessages()));

        if (getMaxTokens() != null) {
            body.put("max_tokens", getMaxTokens());
        }
        if (getTemperature() != null) {
            body.put("temperature", getTemperature());
        }
        if (getTopP() != null) {
            body.put("top_p", getTopP());
        }
        if (getSearchDomainFilter() != null && !getSearchDomainFilter().isEmpty()) {
            body.put("search_domain_filter", new JSONArray(getSearchDomainFilter()));
        }
        if (getReturnImages() != null) {
            body.put("return_images", getReturnImages());
        }
        if (getReturnRelatedQuestions() != null) {
            body.put("return_related_questions", getReturnRelatedQuestions());
        }
        if (getSearchRecencyFilter() != null) {
            body.put("search_recency_filter", getSearchRecencyFilter());
        }
        if (getTopK() != null) {
            body.put("top_k", getTopK());
        }
        if (getStream() != null) {
            body.put("stream", getStream());
        }
        if (getPresencePenalty() != null) {
            body.put("presence_penalty", getPresencePenalty());
        }
        if (getFrequencyPenalty() != null) {
            body.put("frequency_penalty", getFrequencyPenalty());
        }
        if (getSearchMode() != null) {
            body.put("search_mode", getSearchMode().getValue());
        }
        if (getReasoningEffort() != null) {
            body.put("reasoning_effort", getReasoningEffort().getValue());
        }
        if (getResponseFormat() != null) {
            body.put("response_format", getResponseFormat().toJson());
        }
        if (getDisableSearch() != null) {
            body.put("disable_search", getDisableSearch());
        }
        if (getEnableSearchClassifier() != null) {
            body.put("enable_search_classifier", getEnableSearchClassifier());
        }
        if (getSearchAfterDateFilter() != null) {
            body.put("search_after_date_filter", getSearchAfterDateFilter());
        }
        if (getSearchBeforeDateFilter() != null) {
            body.put("search_before_date_filter", getSearchBeforeDateFilter());
        }
        if (getLastUpdatedAfterFilter() != null) {
            body.put("last_updated_after_filter", getLastUpdatedAfterFilter());
        }
        if (getLastUpdatedBeforeFilter() != null) {
            body.put("last_updated_before_filter", getLastUpdatedBeforeFilter());
        }
        if (getWebSearchOptions() != null && getWebSearchOptions().hasOptions()) {
            body.put("web_search_options", getWebSearchOptions().toJson());
        }

        return body.toString();
    }
}