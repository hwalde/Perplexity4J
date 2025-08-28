package de.entwicklertraining.perplexity4j.chat.completion;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.PerplexityRequest;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a request to the Perplexity Chat Completion API.
 * This endpoint generates chat completions based on provided messages and model parameters.
 */
public final class PerplexityChatCompletionRequest extends PerplexityRequest<PerplexityChatCompletionResponse> 
        implements PerplexityChatCompletionRequestMethods {

    private final Builder builder;

    PerplexityChatCompletionRequest(Builder builder) {
        super(builder);
        this.builder = builder;
    }

    @Override
    public Map<String, Object> getBuilderData() {
        return builder.getBuilderData();
    }

    @Override
    public String getRelativeUrl() {
        return "/chat/completions";
    }

    @Override
    public String getHttpMethod() {
        return PerplexityChatCompletionRequestMethods.super.getHttpMethod();
    }

    @Override
    public String getBody() {
        return generateRequestBody();
    }

    @Override
    public PerplexityChatCompletionResponse createResponse(String responseBody) {
        return new PerplexityChatCompletionResponse(new JSONObject(responseBody), this);
    }

    public static Builder builder(PerplexityClient perplexityClient) {
        return new Builder(perplexityClient);
    }

    public static final class Builder extends ApiRequestBuilderBase<Builder, PerplexityChatCompletionRequest> 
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


        @Override
        public PerplexityChatCompletionRequest build() {
            return new PerplexityChatCompletionRequest(this);
        }

        @Override
        public PerplexityChatCompletionResponse execute() {
            return this.perplexityClient.sendRequest(build());
        }

        @Override
        public PerplexityChatCompletionResponse executeWithExponentialBackoff() {
            return this.perplexityClient.sendRequestWithExponentialBackoff(build());
        }
    }
}