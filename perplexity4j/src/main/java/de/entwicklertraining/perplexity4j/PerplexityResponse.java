package de.entwicklertraining.perplexity4j;

import de.entwicklertraining.api.base.ApiResponse;
import org.json.JSONObject;

/**
 * Base class for all Perplexity API responses.
 * All response classes in this library extend from this base class.
 */
public abstract class PerplexityResponse<T extends PerplexityRequest<?>> extends ApiResponse<T> {

    protected final JSONObject json;
    private final T request;

    protected PerplexityResponse(JSONObject json, T request) {
        super(request);
        this.json = json;
        this.request = request;
    }

    /**
     * Returns the raw JSON response object.
     * @return The JSON object containing the complete API response
     */
    public JSONObject getJson() {
        return json;
    }

    /**
     * Returns the original request that led to this response.
     * @return The request object that generated this response
     */
    public T getRequest() {
        return request;
    }
}
