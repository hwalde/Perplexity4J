package de.entwicklertraining.perplexity4j.chat.completion;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.PerplexityRequest;
import org.json.JSONObject;

/**
 * Represents a request to get the status and result of a specific asynchronous chat completion job.
 * This is a GET request to retrieve information about an async job by its ID.
 */
public final class PerplexityGetAsyncChatCompletionRequest extends PerplexityRequest<PerplexityGetAsyncChatCompletionResponse> {

    private final String requestId;

    PerplexityGetAsyncChatCompletionRequest(String requestId) {
        super(new DummyBuilder());
        this.requestId = requestId;
    }

    @Override
    public String getRelativeUrl() {
        return "/async/chat/completions/" + requestId;
    }

    @Override
    public String getHttpMethod() {
        return "GET";
    }

    @Override
    public String getBody() {
        return null; // GET requests don't have a body
    }

    @Override
    public PerplexityGetAsyncChatCompletionResponse createResponse(String responseBody) {
        return new PerplexityGetAsyncChatCompletionResponse(new JSONObject(responseBody), this);
    }

    /**
     * Returns the request ID being queried.
     * @return the async request ID
     */
    public String getRequestId() {
        return requestId;
    }

    public static Builder builder(PerplexityClient perplexityClient) {
        return new Builder(perplexityClient);
    }

    // Dummy builder for parent constructor - uses correct return types
    private static class DummyBuilder extends de.entwicklertraining.api.base.ApiRequestBuilderBase<DummyBuilder, PerplexityGetAsyncChatCompletionRequest> {
        @Override
        public PerplexityGetAsyncChatCompletionRequest build() { return null; }
        
        @Override 
        public PerplexityGetAsyncChatCompletionResponse execute() { return null; }
        
        @Override
        public PerplexityGetAsyncChatCompletionResponse executeWithExponentialBackoff() { return null; }
    }

    // Simple builder without inheritance  
    public static final class Builder {
        private final PerplexityClient perplexityClient;
        private String requestId;

        public Builder(PerplexityClient perplexityClient) {
            this.perplexityClient = perplexityClient;
        }

        /**
         * Sets the ID of the asynchronous chat completion request to retrieve.
         * @param requestId The ID of the async request
         * @return This builder for method chaining
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public PerplexityGetAsyncChatCompletionRequest build() {
            if (requestId == null || requestId.trim().isEmpty()) {
                throw new IllegalArgumentException("Request ID is required");
            }
            return new PerplexityGetAsyncChatCompletionRequest(requestId);
        }

        public PerplexityGetAsyncChatCompletionResponse execute() {
            return perplexityClient.sendRequest(build());
        }

        public PerplexityGetAsyncChatCompletionResponse executeWithExponentialBackoff() {
            return perplexityClient.sendRequestWithExponentialBackoff(build());
        }
    }
}