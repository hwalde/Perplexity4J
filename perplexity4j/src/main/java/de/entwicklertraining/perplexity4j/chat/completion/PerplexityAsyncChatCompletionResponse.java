package de.entwicklertraining.perplexity4j.chat.completion;

import de.entwicklertraining.perplexity4j.PerplexityResponse;
import org.json.JSONObject;

/**
 * Represents a response from the Perplexity Async Chat Completion API.
 * This wraps the standard chat completion response with additional async status information.
 */
public final class PerplexityAsyncChatCompletionResponse extends PerplexityResponse<PerplexityAsyncChatCompletionRequest> 
        implements PerplexityAsyncStatusResponseMethods {

    /**
     * Constructs a PerplexityAsyncChatCompletionResponse.
     *
     * @param json    The raw JSON response object.
     * @param request The original async request that led to this response.
     */
    public PerplexityAsyncChatCompletionResponse(JSONObject json, PerplexityAsyncChatCompletionRequest request) {
        super(json, request);
    }

}