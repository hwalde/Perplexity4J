package de.entwicklertraining.perplexity4j;

import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;

/**
 * Base class for all Perplexity API requests.
 * All request classes in this library extend from this base class.
 */
public abstract class PerplexityRequest<T extends PerplexityResponse<?>> extends ApiRequest<T> {

    protected <Y extends ApiRequestBuilderBase<?, ?>> PerplexityRequest(Y builder) {
        super(builder);
    }

    /**
     * Returns the content type for this request.
     * @return always "application/json" for the Perplexity API
     */
    @Override
    public String getContentType() {
        return "application/json";
    }
}
