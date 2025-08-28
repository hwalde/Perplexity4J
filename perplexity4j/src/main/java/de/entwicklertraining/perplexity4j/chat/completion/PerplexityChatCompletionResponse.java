package de.entwicklertraining.perplexity4j.chat.completion;

import de.entwicklertraining.perplexity4j.PerplexityResponse;
import org.json.JSONObject;

/**
 * Represents a response from the Perplexity Chat Completion API.
 * Provides methods to access completion results, citations, and metadata.
 */
public final class PerplexityChatCompletionResponse extends PerplexityResponse<PerplexityChatCompletionRequest> 
        implements PerplexityChatCompletionResponseMethods {

    /**
     * Constructs a PerplexityChatCompletionResponse.
     *
     * @param json    The raw JSON response object.
     * @param request The original request that led to this response.
     */
    public PerplexityChatCompletionResponse(JSONObject json, PerplexityChatCompletionRequest request) {
        super(json, request);
    }

    @Override
    public JSONObject getResponseJson() {
        return getJson();
    }

}
