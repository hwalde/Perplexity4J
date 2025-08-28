package de.entwicklertraining.perplexity4j.chat.completion;

import de.entwicklertraining.perplexity4j.PerplexityResponse;
import org.json.JSONObject;

/**
 * Represents a response from getting the status of an async chat completion job.
 * Contains exactly the same data as PerplexityAsyncChatCompletionResponse but with proper typing.
 * Uses shared interfaces to avoid code duplication.
 */
public final class PerplexityGetAsyncChatCompletionResponse extends PerplexityResponse<PerplexityGetAsyncChatCompletionRequest> 
        implements PerplexityAsyncStatusResponseMethods {

    /**
     * Constructs a PerplexityGetAsyncChatCompletionResponse.
     *
     * @param json    The raw JSON response object.
     * @param request The original GET request that led to this response.
     */
    public PerplexityGetAsyncChatCompletionResponse(JSONObject json, PerplexityGetAsyncChatCompletionRequest request) {
        super(json, request);
    }

}