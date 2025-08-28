package de.entwicklertraining.perplexity4j;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiClientSettings;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityChatCompletionRequest;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityAsyncChatCompletionRequest;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityGetAsyncChatCompletionRequest;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityListAsyncChatCompletionsRequest;

/**
 * Main client for interacting with the Perplexity API.
 * This client provides a fluent interface for accessing all Perplexity API endpoints.
 */
public final class PerplexityClient extends ApiClient {

    public PerplexityClient() {
        this(ApiClientSettings.builder().build());
    }

    public PerplexityClient(ApiClientSettings settings) {
        this(settings, "https://api.perplexity.ai");
    }

    public PerplexityClient(ApiClientSettings settings, String customBaseUrl) {
        super(settings);

        setBaseUrl(customBaseUrl);

        // if no API key is provided, try to read it from the environment variable
        if(settings.getBearerAuthenticationKey().isEmpty() && System.getenv("PERPLEXITY_API_KEY") != null) {
            this.settings = this.settings.toBuilder().setBearerAuthenticationKey(System.getenv("PERPLEXITY_API_KEY")).build();
        }

        registerStatusCodeException(400, HTTP_400_RequestRejectedException.class, "Invalid format (HTTP 400):", false);
        registerStatusCodeException(401, HTTP_401_AuthorizationException.class, "Authentication failed (HTTP 401):", false);
        registerStatusCodeException(403, HTTP_403_PermissionDeniedException.class, "Permission denied (HTTP 403):", false);
        registerStatusCodeException(429, HTTP_429_RateLimitOrQuotaException.class, "Rate limit or quota exceeded (HTTP 429):", true);
        registerStatusCodeException(500, HTTP_500_ServerErrorException.class, "Server encountered an issue (HTTP 500):", true);
        registerStatusCodeException(503, HTTP_503_ServerUnavailableException.class, "Server overloaded (HTTP 503):", true);
    }

    /**
     * Creates a new builder for chat completion requests.
     * @return A builder for creating chat completion requests
     */
    public PerplexityChat chat() {
        return new PerplexityChat(this);
    }

    /**
     * Creates access to asynchronous API endpoints.
     * @return A handler for async operations
     */
    public PerplexityAsync async() {
        return new PerplexityAsync(this);
    }

    public ApiClientSettings getSettings() {
        return settings;
    }

    /**
     * Provides access to chat-related API endpoints.
     */
    public static class PerplexityChat {
        private final PerplexityClient client;

        public PerplexityChat(PerplexityClient client) {
            this.client = client;
        }

        /**
         * Creates a builder for chat completion requests.
         * @return A new builder instance for constructing chat completion requests
         */
        public PerplexityChatCompletionRequest.Builder completion() {
            return PerplexityChatCompletionRequest.builder(client);
        }
    }

    /**
     * Provides access to asynchronous API endpoints.
     */
    public static class PerplexityAsync {
        private final PerplexityClient client;

        public PerplexityAsync(PerplexityClient client) {
            this.client = client;
        }

        /**
         * Creates access to asynchronous chat-related API endpoints.
         * @return A handler for async chat operations
         */
        public PerplexityAsyncChat chat() {
            return new PerplexityAsyncChat(this.client);
        }
    }

    /**
     * Provides access to asynchronous chat-related API endpoints.
     */
    public static class PerplexityAsyncChat {
        private final PerplexityClient client;

        public PerplexityAsyncChat(PerplexityClient client) {
            this.client = client;
        }

        /**
         * Creates access to chat completion endpoints.
         * @return A handler for chat completion operations
         */
        public PerplexityAsyncChatCompletion completion() {
            return new PerplexityAsyncChatCompletion(this.client);
        }
    }

    /**
     * Provides access to asynchronous chat completion endpoints.
     */
    public static class PerplexityAsyncChatCompletion {
        private final PerplexityClient client;

        public PerplexityAsyncChatCompletion(PerplexityClient client) {
            this.client = client;
        }

        /**
         * Creates a builder for async chat completion requests.
         * @return A new builder instance for constructing async chat completion requests
         */
        public PerplexityAsyncChatCompletionRequest.Builder create() {
            return PerplexityAsyncChatCompletionRequest.builder(client);
        }

        /**
         * Creates a request to get the status and result of a specific async job.
         * @param requestId The ID of the async request to retrieve
         * @return A builder for the get request
         */
        public PerplexityGetAsyncChatCompletionRequest.Builder get(String requestId) {
            return PerplexityGetAsyncChatCompletionRequest.builder(client).requestId(requestId);
        }

        /**
         * Creates a request to list all async chat completion requests.
         * @return A builder for the list request
         */
        public PerplexityListAsyncChatCompletionsRequest.Builder list() {
            return PerplexityListAsyncChatCompletionsRequest.builder(client);
        }
    }

    @Override
    public String getBaseUrl() {
        return super.getBaseUrl();
    }
}
