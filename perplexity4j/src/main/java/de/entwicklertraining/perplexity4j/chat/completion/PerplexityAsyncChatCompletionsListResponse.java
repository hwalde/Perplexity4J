package de.entwicklertraining.perplexity4j.chat.completion;

import de.entwicklertraining.perplexity4j.PerplexityResponse;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a response from the list async chat completions API endpoint.
 * Contains a list of async chat completion summaries and pagination information.
 */
public final class PerplexityAsyncChatCompletionsListResponse extends PerplexityResponse<PerplexityListAsyncChatCompletionsRequest> {

    /**
     * Constructs a PerplexityAsyncChatCompletionsListResponse.
     *
     * @param json    The raw JSON response object.
     * @param request The original list request that led to this response.
     */
    public PerplexityAsyncChatCompletionsListResponse(JSONObject json, PerplexityListAsyncChatCompletionsRequest request) {
        super(json, request);
    }

    /**
     * Returns the list of async chat completion summaries.
     * @return List of PerplexityAsyncChatCompletionSummary objects
     */
    public List<PerplexityAsyncChatCompletionSummary> getRequests() {
        List<PerplexityAsyncChatCompletionSummary> requests = new ArrayList<>();
        JSONArray requestsArray = getJson().optJSONArray("requests");
        
        if (requestsArray != null) {
            for (int i = 0; i < requestsArray.length(); i++) {
                try {
                    JSONObject requestJson = requestsArray.getJSONObject(i);
                    requests.add(new PerplexityAsyncChatCompletionSummary(requestJson));
                } catch (Exception e) {
                    // Skip malformed request summary
                }
            }
        }
        
        return requests;
    }

    /**
     * Returns the token for fetching the next page of results.
     * @return next token string, or null if no more pages available
     */
    public String getNextToken() {
        return getJson().has("next_token") && !getJson().isNull("next_token") ? 
               getJson().getString("next_token") : null;
    }

    /**
     * Returns true if there are more pages of results available.
     * @return true if next_token is present and not null
     */
    public boolean hasNextPage() {
        return getNextToken() != null;
    }

    /**
     * Returns the number of requests in this page.
     * @return number of request summaries in this response
     */
    public int getRequestCount() {
        return getRequests().size();
    }

    /**
     * Returns the list of requests filtered by status.
     * @param status the status to filter by
     * @return List of summaries with the specified status
     */
    public List<PerplexityAsyncChatCompletionSummary> getRequestsByStatus(PerplexityAsyncStatus status) {
        List<PerplexityAsyncChatCompletionSummary> filtered = new ArrayList<>();
        for (PerplexityAsyncChatCompletionSummary request : getRequests()) {
            if (request.getStatus() == status) {
                filtered.add(request);
            }
        }
        return filtered;
    }

    /**
     * Returns the list of pending requests (CREATED or IN_PROGRESS).
     * @return List of pending request summaries
     */
    public List<PerplexityAsyncChatCompletionSummary> getPendingRequests() {
        List<PerplexityAsyncChatCompletionSummary> pending = new ArrayList<>();
        for (PerplexityAsyncChatCompletionSummary request : getRequests()) {
            if (request.isPending()) {
                pending.add(request);
            }
        }
        return pending;
    }

    /**
     * Returns the list of completed requests.
     * @return List of completed request summaries
     */
    public List<PerplexityAsyncChatCompletionSummary> getCompletedRequests() {
        return getRequestsByStatus(PerplexityAsyncStatus.COMPLETED);
    }

    /**
     * Returns the list of failed requests.
     * @return List of failed request summaries
     */
    public List<PerplexityAsyncChatCompletionSummary> getFailedRequests() {
        return getRequestsByStatus(PerplexityAsyncStatus.FAILED);
    }

    /**
     * Returns a summary of the status distribution in this page.
     * @return formatted string with status counts
     */
    public String getStatusSummary() {
        List<PerplexityAsyncChatCompletionSummary> requests = getRequests();
        int created = 0, inProgress = 0, completed = 0, failed = 0;
        
        for (PerplexityAsyncChatCompletionSummary request : requests) {
            switch (request.getStatus()) {
                case CREATED:
                    created++;
                    break;
                case IN_PROGRESS:
                    inProgress++;
                    break;
                case COMPLETED:
                    completed++;
                    break;
                case FAILED:
                    failed++;
                    break;
            }
        }
        
        StringBuilder summary = new StringBuilder();
        summary.append("Total: ").append(requests.size());
        summary.append(" (Created: ").append(created);
        summary.append(", In Progress: ").append(inProgress);
        summary.append(", Completed: ").append(completed);
        summary.append(", Failed: ").append(failed).append(")");
        
        if (hasNextPage()) {
            summary.append(" - More pages available");
        }
        
        return summary.toString();
    }
}