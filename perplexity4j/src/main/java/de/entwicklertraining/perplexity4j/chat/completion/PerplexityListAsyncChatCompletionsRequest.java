package de.entwicklertraining.perplexity4j.chat.completion;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.PerplexityRequest;
import org.json.JSONObject;

/**
 * Represents a request to list all asynchronous chat completion requests for the authenticated user.
 * This is a GET request that supports pagination through limit and next_token parameters.
 */
public final class PerplexityListAsyncChatCompletionsRequest extends PerplexityRequest<PerplexityAsyncChatCompletionsListResponse> {

    private final Integer limit;
    private final String nextToken;

    PerplexityListAsyncChatCompletionsRequest(Builder builder) {
        super(builder);
        this.limit = builder.limit;
        this.nextToken = builder.nextToken;
    }

    @Override
    public String getRelativeUrl() {
        StringBuilder url = new StringBuilder("/async/chat/completions");
        boolean hasParams = false;
        
        if (limit != null) {
            url.append(hasParams ? "&" : "?").append("limit=").append(limit);
            hasParams = true;
        }
        
        if (nextToken != null && !nextToken.trim().isEmpty()) {
            url.append(hasParams ? "&" : "?").append("next_token=").append(java.net.URLEncoder.encode(nextToken, java.nio.charset.StandardCharsets.UTF_8));
            hasParams = true;
        }
        
        return url.toString();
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
    public PerplexityAsyncChatCompletionsListResponse createResponse(String responseBody) {
        return new PerplexityAsyncChatCompletionsListResponse(new JSONObject(responseBody), this);
    }

    /**
     * Returns the limit parameter for this request.
     * @return maximum number of requests to return, or null if not set
     */
    public Integer getLimit() {
        return limit;
    }

    /**
     * Returns the next token parameter for this request.
     * @return pagination token, or null if not set
     */
    public String getNextToken() {
        return nextToken;
    }

    public static Builder builder(PerplexityClient perplexityClient) {
        return new Builder(perplexityClient);
    }

    public static final class Builder extends ApiRequestBuilderBase<Builder, PerplexityListAsyncChatCompletionsRequest> {
        private final PerplexityClient perplexityClient;
        private Integer limit;
        private String nextToken;

        public Builder(PerplexityClient perplexityClient) {
            this.perplexityClient = perplexityClient;
        }

        /**
         * Sets the maximum number of requests to return.
         * @param limit Maximum number of requests (default: 20)
         * @return This builder for method chaining
         */
        public Builder limit(Integer limit) {
            if (limit != null && limit <= 0) {
                throw new IllegalArgumentException("Limit must be positive");
            }
            this.limit = limit;
            return this;
        }

        /**
         * Sets the token for fetching the next page of results.
         * Ensure this token is URL-encoded when passed as a query parameter.
         * @param nextToken Token for pagination
         * @return This builder for method chaining
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * Creates a builder for the next page using the next token from a previous response.
         * @param previousResponse The previous list response containing a next token
         * @return A new builder configured for the next page
         */
        public Builder nextPage(PerplexityAsyncChatCompletionsListResponse previousResponse) {
            if (previousResponse.hasNextPage()) {
                this.nextToken = previousResponse.getNextToken();
            }
            return this;
        }

        @Override
        public PerplexityListAsyncChatCompletionsRequest build() {
            return new PerplexityListAsyncChatCompletionsRequest(this);
        }

        @Override
        public PerplexityAsyncChatCompletionsListResponse execute() {
            return this.perplexityClient.sendRequest(build());
        }

        @Override
        public PerplexityAsyncChatCompletionsListResponse executeWithExponentialBackoff() {
            return this.perplexityClient.sendRequestWithExponentialBackoff(build());
        }
    }
}