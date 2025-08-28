package de.entwicklertraining.perplexity4j.chat.completion;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.PerplexityRequest;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a request to the Perplexity Async Chat Completion API.
 * This endpoint creates an asynchronous chat completion job that can be polled for results.
 */
public final class PerplexityAsyncChatCompletionRequest extends PerplexityRequest<PerplexityAsyncChatCompletionResponse> 
        implements PerplexityChatCompletionRequestMethods {

    private final Builder builder;

    PerplexityAsyncChatCompletionRequest(Builder builder) {
        super(builder);
        this.builder = builder;
    }

    @Override
    public Map<String, Object> getBuilderData() {
        return builder.getBuilderData();
    }

    @Override
    public String getRelativeUrl() {
        return "/async/chat/completions";
    }

    @Override
    public String getHttpMethod() {
        return PerplexityChatCompletionRequestMethods.super.getHttpMethod();
    }

    @Override
    public String getBody() {
        JSONObject asyncBody = new JSONObject();
        // Parse the request body and put it under "request" field
        JSONObject requestBody = new JSONObject(generateRequestBody());
        asyncBody.put("request", requestBody);
        return asyncBody.toString();
    }

    @Override
    public PerplexityAsyncChatCompletionResponse createResponse(String responseBody) {
        return new PerplexityAsyncChatCompletionResponse(new JSONObject(responseBody), this);
    }

    public static Builder builder(PerplexityClient perplexityClient) {
        return new Builder(perplexityClient);
    }

    public static final class Builder extends ApiRequestBuilderBase<Builder, PerplexityAsyncChatCompletionRequest> 
            implements PerplexityChatCompletionBuilderMethods<Builder> {
        private final PerplexityClient perplexityClient;
        private final Map<String, Object> builderData = new HashMap<>();

        public Builder(PerplexityClient perplexityClient) {
            this.perplexityClient = perplexityClient;
        }

        @Override
        public Map<String, Object> getBuilderData() {
            return builderData;
        }

        // Override model method to add async-specific validation
        @Override
        public Builder model(PerplexityModel model) {
            validateAsyncModel(model);
            getBuilderData().put("model", model);
            return this;
        }

        /**
         * Validates that the model supports async processing.
         * Currently only sonar-deep-research supports async processing.
         * @param model The model to validate
         * @throws IllegalArgumentException if model doesn't support async processing
         */
        private void validateAsyncModel(PerplexityModel model) {
            if (model != PerplexityModel.SONAR_DEEP_RESEARCH) {
                throw new IllegalArgumentException(
                    "Async processing is only available for sonar-deep-research model. " +
                    "Provided: " + model.getValue() + ". " +
                    "Please use PerplexityModel.SONAR_DEEP_RESEARCH for async requests."
                );
            }
        }

        // Override stream method to ignore streaming for async requests
        @Override
        public Builder stream(Boolean stream) {
            // Async requests don't support streaming, so we ignore this
            return this;
        }

        @Override
        public PerplexityAsyncChatCompletionRequest build() {
            return new PerplexityAsyncChatCompletionRequest(this);
        }

        @Override
        public PerplexityAsyncChatCompletionResponse execute() {
            return this.perplexityClient.sendRequest(build());
        }

        @Override
        public PerplexityAsyncChatCompletionResponse executeWithExponentialBackoff() {
            return this.perplexityClient.sendRequestWithExponentialBackoff(build());
        }
    }
}