package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONObject;

/**
 * Common async status response methods shared between async chat completion responses.
 * This interface provides default implementations for all async job status methods.
 */
public interface PerplexityAsyncStatusResponseMethods {

    /**
     * Abstract method to access the JSON data from the implementing response class.
     * @return JSONObject containing the response data
     */
    JSONObject getJson();

    // Default method implementations for async job status
    default String getId() {
        return getJson().optString("id", null);
    }

    default String getModel() {
        return getJson().optString("model", null);
    }

    default long getCreatedAt() {
        return getJson().optLong("created_at", -1);
    }

    default Long getStartedAt() {
        return getJson().has("started_at") && !getJson().isNull("started_at") ? 
               getJson().getLong("started_at") : null;
    }

    default Long getCompletedAt() {
        return getJson().has("completed_at") && !getJson().isNull("completed_at") ? 
               getJson().getLong("completed_at") : null;
    }

    default Long getFailedAt() {
        return getJson().has("failed_at") && !getJson().isNull("failed_at") ? 
               getJson().getLong("failed_at") : null;
    }

    default String getErrorMessage() {
        return getJson().has("error_message") && !getJson().isNull("error_message") ? 
               getJson().getString("error_message") : null;
    }

    default PerplexityAsyncStatus getStatus() {
        String statusString = getJson().optString("status", null);
        return statusString != null ? PerplexityAsyncStatus.fromString(statusString) : null;
    }

    default CompletedChatResponse getCompletedResponse() {
        if (getStatus() == PerplexityAsyncStatus.COMPLETED) {
            JSONObject responseJson = getJson().optJSONObject("response");
            if (responseJson != null) {
                return new CompletedChatResponse(responseJson);
            }
        }
        return null;
    }

    default boolean isPending() {
        PerplexityAsyncStatus status = getStatus();
        return status == PerplexityAsyncStatus.CREATED || status == PerplexityAsyncStatus.IN_PROGRESS;
    }

    default boolean isCompleted() {
        return getStatus() == PerplexityAsyncStatus.COMPLETED;
    }

    default boolean isFailed() {
        return getStatus() == PerplexityAsyncStatus.FAILED;
    }

    default boolean isFinished() {
        return isCompleted() || isFailed();
    }

    default String getAssistantMessage() {
        CompletedChatResponse completedResponse = getCompletedResponse();
        return completedResponse != null ? completedResponse.assistantMessage() : null;
    }

    default JSONObject getUsageInfo() {
        CompletedChatResponse completedResponse = getCompletedResponse();
        return completedResponse != null ? completedResponse.getUsageInfo() : null;
    }

    default String getStatusSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Async Job ").append(getId()).append(": ");
        summary.append(getStatus());
        
        if (isCompleted()) {
            summary.append(" (completed at ").append(getCompletedAt()).append(")");
        } else if (isFailed()) {
            summary.append(" (failed at ").append(getFailedAt()).append(")");
            if (getErrorMessage() != null) {
                summary.append(" - ").append(getErrorMessage());
            }
        } else if (getStartedAt() != null) {
            summary.append(" (started at ").append(getStartedAt()).append(")");
        }
        
        return summary.toString();
    }

    /**
     * Nested class that implements the shared chat completion response methods.
     * This allows us to reuse all the common response parsing logic.
     */
    final class CompletedChatResponse implements PerplexityChatCompletionResponseMethods {
        private final JSONObject responseJson;

        public CompletedChatResponse(JSONObject responseJson) {
            this.responseJson = responseJson;
        }

        @Override
        public JSONObject getResponseJson() {
            return responseJson;
        }
    }
}