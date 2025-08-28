package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONObject;

/**
 * Lightweight summary of an asynchronous chat completion request.
 * Used in list responses to provide overview information without full response details.
 */
public final class PerplexityAsyncChatCompletionSummary {
    private final String id;
    private final long createdAt;
    private final Long startedAt;
    private final Long completedAt;
    private final Long failedAt;
    private final String model;
    private final PerplexityAsyncStatus status;

    /**
     * Constructs a summary from JSON response data.
     * @param json The JSON object containing summary data
     */
    public PerplexityAsyncChatCompletionSummary(JSONObject json) {
        this.id = json.optString("id", null);
        this.createdAt = json.optLong("created_at", -1);
        this.startedAt = json.has("started_at") && !json.isNull("started_at") ? 
                         json.getLong("started_at") : null;
        this.completedAt = json.has("completed_at") && !json.isNull("completed_at") ? 
                           json.getLong("completed_at") : null;
        this.failedAt = json.has("failed_at") && !json.isNull("failed_at") ? 
                        json.getLong("failed_at") : null;
        this.model = json.optString("model", null);
        
        String statusString = json.optString("status", null);
        this.status = statusString != null ? PerplexityAsyncStatus.fromString(statusString) : null;
    }

    /**
     * Returns the unique identifier for the asynchronous job.
     * @return job ID string
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the Unix timestamp of when the request was created.
     * @return creation timestamp as long, or -1 if not available
     */
    public long getCreatedAt() {
        return createdAt;
    }

    /**
     * Returns the Unix timestamp of when processing started.
     * @return start timestamp as Long, or null if not started
     */
    public Long getStartedAt() {
        return startedAt;
    }

    /**
     * Returns the Unix timestamp of when processing completed.
     * @return completion timestamp as Long, or null if not completed
     */
    public Long getCompletedAt() {
        return completedAt;
    }

    /**
     * Returns the Unix timestamp of when processing failed.
     * @return failure timestamp as Long, or null if not failed
     */
    public Long getFailedAt() {
        return failedAt;
    }

    /**
     * Returns the model used for this request.
     * @return model name string
     */
    public String getModel() {
        return model;
    }

    /**
     * Returns the current status of the asynchronous job.
     * @return status enum value
     */
    public PerplexityAsyncStatus getStatus() {
        return status;
    }

    /**
     * Returns true if the job is still processing.
     * @return true if status is CREATED or IN_PROGRESS
     */
    public boolean isPending() {
        return status == PerplexityAsyncStatus.CREATED || status == PerplexityAsyncStatus.IN_PROGRESS;
    }

    /**
     * Returns true if the job has completed successfully.
     * @return true if status is COMPLETED
     */
    public boolean isCompleted() {
        return status == PerplexityAsyncStatus.COMPLETED;
    }

    /**
     * Returns true if the job has failed.
     * @return true if status is FAILED
     */
    public boolean isFailed() {
        return status == PerplexityAsyncStatus.FAILED;
    }

    /**
     * Returns true if the job has finished (either completed or failed).
     * @return true if the job is no longer processing
     */
    public boolean isFinished() {
        return isCompleted() || isFailed();
    }

    /**
     * Returns the duration in milliseconds between creation and completion/failure.
     * @return duration in milliseconds, or -1 if job hasn't finished
     */
    public long getDurationMs() {
        Long endTime = completedAt != null ? completedAt : failedAt;
        if (endTime != null && createdAt > 0) {
            return (endTime - createdAt) * 1000; // Convert from seconds to milliseconds
        }
        return -1;
    }

    /**
     * Returns a brief status description.
     * @return formatted string with basic status information
     */
    public String getStatusDescription() {
        StringBuilder desc = new StringBuilder();
        desc.append("Job ").append(id).append(" (").append(model).append("): ");
        desc.append(status);
        
        if (isFinished()) {
            long duration = getDurationMs();
            if (duration > 0) {
                desc.append(" in ").append(duration).append("ms");
            }
        }
        
        return desc.toString();
    }

    @Override
    public String toString() {
        return getStatusDescription();
    }
}