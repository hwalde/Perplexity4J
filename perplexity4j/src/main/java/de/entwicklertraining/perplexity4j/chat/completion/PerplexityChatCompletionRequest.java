package de.entwicklertraining.perplexity4j.chat.completion;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.PerplexityRequest;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a request to the Perplexity Chat Completion API.
 * This endpoint generates chat completions based on provided messages and model parameters.
 */
public final class PerplexityChatCompletionRequest extends PerplexityRequest<PerplexityChatCompletionResponse> {

    private final PerplexityModel model;
    private final List<JSONObject> messages;
    private final Integer maxTokens;
    private final Double temperature;
    private final Double topP;
    private final List<String> searchDomainFilter;
    private final Boolean returnImages;
    private final Boolean returnRelatedQuestions;
    private final String searchRecencyFilter;
    private final Integer topK;
    private final Boolean stream;
    private final Double presencePenalty;
    private final Double frequencyPenalty;
    private final SearchMode searchMode;
    private final ReasoningEffort reasoningEffort;
    private final PerplexityResponseFormat responseFormat;
    private final Boolean disableSearch;
    private final Boolean enableSearchClassifier;
    private final String searchAfterDateFilter;
    private final String searchBeforeDateFilter;
    private final String lastUpdatedAfterFilter;
    private final String lastUpdatedBeforeFilter;
    private final WebSearchOptions webSearchOptions;

    PerplexityChatCompletionRequest(Builder builder) {
        super(builder);
        this.model = builder.model;
        this.messages = new ArrayList<>(builder.messages);
        this.maxTokens = builder.maxTokens;
        this.temperature = builder.temperature;
        this.topP = builder.topP;
        this.searchDomainFilter = builder.searchDomainFilter;
        this.returnImages = builder.returnImages;
        this.returnRelatedQuestions = builder.returnRelatedQuestions;
        this.searchRecencyFilter = builder.searchRecencyFilter;
        this.topK = builder.topK;
        this.stream = builder.stream;
        this.presencePenalty = builder.presencePenalty;
        this.frequencyPenalty = builder.frequencyPenalty;
        this.searchMode = builder.searchMode;
        this.reasoningEffort = builder.reasoningEffort;
        this.responseFormat = builder.responseFormat;
        this.disableSearch = builder.disableSearch;
        this.enableSearchClassifier = builder.enableSearchClassifier;
        this.searchAfterDateFilter = builder.searchAfterDateFilter;
        this.searchBeforeDateFilter = builder.searchBeforeDateFilter;
        this.lastUpdatedAfterFilter = builder.lastUpdatedAfterFilter;
        this.lastUpdatedBeforeFilter = builder.lastUpdatedBeforeFilter;
        this.webSearchOptions = builder.webSearchOptions;
    }

    @Override
    public String getRelativeUrl() {
        return "/chat/completions";
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        JSONObject body = new JSONObject();
        body.put("model", model.getValue());
        body.put("messages", new JSONArray(messages));

        if (maxTokens != null) {
            body.put("max_tokens", maxTokens);
        }
        if (temperature != null) {
            body.put("temperature", temperature);
        }
        if (topP != null) {
            body.put("top_p", topP);
        }
        if (searchDomainFilter != null && !searchDomainFilter.isEmpty()) {
            body.put("search_domain_filter", new JSONArray(searchDomainFilter));
        }
        if (returnImages != null) {
            body.put("return_images", returnImages);
        }
        if (returnRelatedQuestions != null) {
            body.put("return_related_questions", returnRelatedQuestions);
        }
        if (searchRecencyFilter != null) {
            body.put("search_recency_filter", searchRecencyFilter);
        }
        if (topK != null) {
            body.put("top_k", topK);
        }
        if (stream != null) {
            body.put("stream", stream);
        }
        if (presencePenalty != null) {
            body.put("presence_penalty", presencePenalty);
        }
        if (frequencyPenalty != null) {
            body.put("frequency_penalty", frequencyPenalty);
        }
        if (searchMode != null) {
            body.put("search_mode", searchMode.getValue());
        }
        if (reasoningEffort != null) {
            body.put("reasoning_effort", reasoningEffort.getValue());
        }
        if (responseFormat != null) {
            body.put("response_format", responseFormat.toJson());
        }
        if (disableSearch != null) {
            body.put("disable_search", disableSearch);
        }
        if (enableSearchClassifier != null) {
            body.put("enable_search_classifier", enableSearchClassifier);
        }
        if (searchAfterDateFilter != null) {
            body.put("search_after_date_filter", searchAfterDateFilter);
        }
        if (searchBeforeDateFilter != null) {
            body.put("search_before_date_filter", searchBeforeDateFilter);
        }
        if (lastUpdatedAfterFilter != null) {
            body.put("last_updated_after_filter", lastUpdatedAfterFilter);
        }
        if (lastUpdatedBeforeFilter != null) {
            body.put("last_updated_before_filter", lastUpdatedBeforeFilter);
        }
        if (webSearchOptions != null && webSearchOptions.hasOptions()) {
            body.put("web_search_options", webSearchOptions.toJson());
        }

        return body.toString();
    }

    @Override
    public PerplexityChatCompletionResponse createResponse(String responseBody) {
        return new PerplexityChatCompletionResponse(new JSONObject(responseBody), this);
    }

    public static Builder builder(PerplexityClient perplexityClient) {
        return new Builder(perplexityClient);
    }

    public static final class Builder extends ApiRequestBuilderBase<Builder, PerplexityChatCompletionRequest> {
        private final PerplexityClient perplexityClient;
        private PerplexityModel model;
        private final List<JSONObject> messages = new ArrayList<>();
        private Integer maxTokens;
        private Double temperature;
        private Double topP;
        private List<String> searchDomainFilter;
        private Boolean returnImages;
        private Boolean returnRelatedQuestions;
        private String searchRecencyFilter;
        private Integer topK;
        private Boolean stream;
        private Double presencePenalty;
        private Double frequencyPenalty;
        private SearchMode searchMode;
        private ReasoningEffort reasoningEffort;
        private PerplexityResponseFormat responseFormat;
        private Boolean disableSearch;
        private Boolean enableSearchClassifier;
        private String searchAfterDateFilter;
        private String searchBeforeDateFilter;
        private String lastUpdatedAfterFilter;
        private String lastUpdatedBeforeFilter;
        private WebSearchOptions webSearchOptions;

        public Builder(PerplexityClient perplexityClient) {
            this.perplexityClient = perplexityClient;
        }

        /**
         * Sets the model to use for chat completion.
         * @param model The model enum (e.g., PerplexityModel.SONAR, PerplexityModel.SONAR_PRO)
         * @return This builder for method chaining
         */
        public Builder model(PerplexityModel model) {
            this.model = model;
            return this;
        }

        /**
         * Adds a system message to the conversation.
         * @param content The content of the system message
         * @return This builder for method chaining
         */
        public Builder addSystemMessage(String content) {
            messages.add(new JSONObject()
                    .put("role", "system")
                    .put("content", content));
            return this;
        }

        /**
         * Adds a user message to the conversation.
         * @param content The content of the user message
         * @return This builder for method chaining
         */
        public Builder addUserMessage(String content) {
            messages.add(new JSONObject()
                    .put("role", "user")
                    .put("content", content));
            return this;
        }

        /**
         * Adds an assistant message to the conversation.
         * @param content The content of the assistant message
         * @return This builder for method chaining
         */
        public Builder addAssistantMessage(String content) {
            messages.add(new JSONObject()
                    .put("role", "assistant")
                    .put("content", content));
            return this;
        }

        /**
         * Sets the maximum number of tokens to generate.
         * @param maxTokens The maximum number of tokens
         * @return This builder for method chaining
         */
        public Builder maxTokens(Integer maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }

        /**
         * Sets the sampling temperature for generation.
         * @param temperature The temperature value (0.0 to 2.0)
         * @return This builder for method chaining
         */
        public Builder temperature(Double temperature) {
            this.temperature = temperature;
            return this;
        }

        /**
         * Sets the top-p sampling parameter.
         * @param topP The top-p value (0.0 to 1.0)
         * @return This builder for method chaining
         */
        public Builder topP(Double topP) {
            this.topP = topP;
            return this;
        }

        /**
         * Sets the search domain filter to control which domains are included or excluded from web search results.
         * 
         * The search domain filter supports two modes:
         * 1. Allowlist mode: Include only specified domains/URLs (no prefix)
         * 2. Denylist mode: Exclude specified domains/URLs (use "-" prefix)
         * 
         * Domain filtering examples:
         * - Include only: Arrays.asList("wikipedia.org", "github.com", "stackoverflow.com")
         * - Exclude: Arrays.asList("-reddit.com", "-pinterest.com", "-quora.com")
         * 
         * URL-level filtering examples (for granular control):
         * - Include specific pages: Arrays.asList("https://en.wikipedia.org/wiki/Chess", "https://docs.python.org/3/tutorial/")
         * - Exclude specific pages: Arrays.asList("-https://en.wikipedia.org/wiki/FIDE_rankings")
         * 
         * Limitations:
         * - Maximum of 10 domains or URLs can be specified
         * - Use either allowlist OR denylist mode, not both
         * - Domain filtering: Use simple domain names (e.g., "example.com") without protocol prefixes
         * - URL filtering: Use complete URLs including protocol (e.g., "https://example.com/page")
         * 
         * @param domains List of domain filters (maximum 10 entries)
         * @return This builder for method chaining
         */
        public Builder searchDomainFilter(List<String> domains) {
            this.searchDomainFilter = domains;
            return this;
        }

        /**
         * Sets whether to return images in the response.
         * @param returnImages True to include images
         * @return This builder for method chaining
         */
        public Builder returnImages(Boolean returnImages) {
            this.returnImages = returnImages;
            return this;
        }

        /**
         * Sets whether to return related questions.
         * @param returnRelatedQuestions True to include related questions
         * @return This builder for method chaining
         */
        public Builder returnRelatedQuestions(Boolean returnRelatedQuestions) {
            this.returnRelatedQuestions = returnRelatedQuestions;
            return this;
        }

        /**
         * Sets the search recency filter to limit results to a predefined time period relative to the current date.
         * 
         * This provides a convenient way to filter results by predefined time periods without 
         * specifying exact dates. The filter automatically calculates the date range from the current date.
         * 
         * Available recency values:
         * • "day" - Content from the past 24 hours
         * • "week" - Content from the past 7 days  
         * • "month" - Content from the past 30 days
         * • "year" - Content from the past 365 days
         * 
         * Use cases:
         * • Find recent content without calculating exact dates
         * • Get timely information for current events and trends
         * • Quick filtering for recent developments
         * • Dynamic date filtering that stays current over time
         * 
         * Usage examples:
         * • Latest news: .searchRecencyFilter("day")
         * • Weekly trends: .searchRecencyFilter("week")
         * • Monthly reports: .searchRecencyFilter("month")
         * • Annual analysis: .searchRecencyFilter("year")
         * 
         * Best practices:
         * • Use "day" for breaking news and real-time information
         * • Use "week" for recent developments and trending topics
         * • Use "month" for current analysis and recent studies
         * • Use "year" for comprehensive recent coverage
         * • Cannot be combined with specific date filters (searchAfterDate/searchBeforeDate)
         * • Ideal for queries where "freshness" is more important than specific dates
         * 
         * Note: This filter is applied in addition to other search parameters like domain filters.
         * 
         * @param filter The recency period: "day", "week", "month", or "year"
         * @return This builder for method chaining
         * @throws IllegalArgumentException if filter value is not supported
         */
        public Builder searchRecencyFilter(String filter) {
            this.searchRecencyFilter = filter;
            return this;
        }

        /**
         * Sets the top-k sampling parameter.
         * @param topK The top-k value
         * @return This builder for method chaining
         */
        public Builder topK(Integer topK) {
            this.topK = topK;
            return this;
        }

        /**
         * Sets whether to stream the response.
         * @param stream True to enable streaming
         * @return This builder for method chaining
         */
        public Builder stream(Boolean stream) {
            this.stream = stream;
            return this;
        }

        /**
         * Sets the presence penalty for generation.
         * @param presencePenalty The presence penalty value
         * @return This builder for method chaining
         */
        public Builder presencePenalty(Double presencePenalty) {
            this.presencePenalty = presencePenalty;
            return this;
        }

        /**
         * Sets the frequency penalty for generation.
         * @param frequencyPenalty The frequency penalty value
         * @return This builder for method chaining
         */
        public Builder frequencyPenalty(Double frequencyPenalty) {
            this.frequencyPenalty = frequencyPenalty;
            return this;
        }

        /**
         * Sets the search mode to control the type of sources prioritized during web search.
         * 
         * Search modes available:
         * • SearchMode.ACADEMIC - Prioritizes scholarly sources, peer-reviewed papers, and academic journals
         * • SearchMode.WEB - Uses general internet sources for broader information gathering (default)
         * 
         * Academic mode is recommended for:
         * • Research literature reviews and scholarly analysis
         * • Technical and scientific inquiries requiring peer-reviewed sources
         * • Academic writing assistance and citation requirements
         * • Educational support requiring academically rigorous information
         * 
         * Performance considerations for academic mode:
         * • May take slightly longer due to specialized database searches
         * • Coverage varies by field and topic area
         * • Some subscription-only content may not be fully accessible
         * 
         * Best practices:
         * • Use specific, focused questions with technical terminology
         * • Combine with date filters (searchAfterDate) for recent research
         * • Consider higher search context size with webSearchOptions for comprehensive results
         * • Use lower temperature values (0.1-0.3) for factual accuracy
         * 
         * @param searchMode The search mode (SearchMode.ACADEMIC or SearchMode.WEB)
         * @return This builder for method chaining
         */
        public Builder searchMode(SearchMode searchMode) {
            this.searchMode = searchMode;
            return this;
        }

        /**
         * Convenience method to set academic search mode for scholarly research.
         * 
         * Equivalent to calling {@code searchMode(SearchMode.ACADEMIC)}.
         * This prioritizes peer-reviewed papers, academic journals, and research publications
         * over general web sources.
         * 
         * Particularly valuable for:
         * • Research literature reviews requiring scholarly sources
         * • Scientific and technical inquiries needing peer-reviewed information
         * • Academic writing where citations from authoritative sources are required
         * • Educational contexts requiring academically rigorous content
         * 
         * Usage tip: Combine with date filters and lower temperature for best results:
         * <pre>
         * .academicSearch()
         * .searchAfterDate("01/01/2023")  // Recent research
         * .temperature(0.2)               // Higher accuracy
         * </pre>
         * 
         * @return This builder for method chaining
         */
        public Builder academicSearch() {
            this.searchMode = SearchMode.ACADEMIC;
            return this;
        }

        /**
         * Sets the reasoning effort level (only for deep research models).
         * @param reasoningEffort The reasoning effort level
         * @return This builder for method chaining
         */
        public Builder reasoningEffort(ReasoningEffort reasoningEffort) {
            this.reasoningEffort = reasoningEffort;
            return this;
        }

        /**
         * Sets the response format for structured outputs.
         * @param responseFormat The response format configuration
         * @return This builder for method chaining
         */
        public Builder responseFormat(PerplexityResponseFormat responseFormat) {
            this.responseFormat = responseFormat;
            return this;
        }

        /**
         * Convenience method to set JSON schema response format.
         * @param schema The JSON schema definition
         * @return This builder for method chaining
         */
        public Builder jsonSchema(PerplexityJsonSchema schema) {
            this.responseFormat = PerplexityResponseFormat.forJsonSchema(schema);
            return this;
        }

        /**
         * Convenience method to set regex response format (sonar model only).
         * @param regex The regex pattern
         * @return This builder for method chaining
         */
        public Builder regexFormat(String regex) {
            this.responseFormat = PerplexityResponseFormat.forRegex(regex);
            return this;
        }

        public Builder regexFormat(PerplexityRegexFormat regex) {
            this.responseFormat = PerplexityResponseFormat.forRegex(regex.getRegex());
            return this;
        }

        /**
         * Disables web search completely, forcing the model to use only its training data for responses.
         * 
         * When search is disabled, the model operates in "offline-like" mode, providing responses
         * based solely on its training data without accessing current web information.
         * 
         * Use cases for disabled search:
         * • Creative content generation (stories, poems, fictional content)
         * • Mathematical computations and logical reasoning
         * • General knowledge questions that don't require current information
         * • Scenarios requiring consistent, deterministic responses
         * • Applications where web access should be avoided for security reasons
         * • Offline-like experiences for users
         * 
         * Benefits:
         * • Faster response times (no search operations)
         * • Consistent responses based on training data
         * • No dependency on external web sources
         * • Suitable for creative and computational tasks
         * 
         * Limitations:
         * • Responses limited to training data cutoff date
         * • Cannot access current events, recent developments, or real-time information
         * • May provide outdated information for rapidly changing topics
         * • No access to specific, current facts or statistics
         * 
         * Note: Pricing remains the same regardless of search usage. This feature is for
         * performance optimization and specific use case requirements, not cost reduction.
         * 
         * @return This builder for method chaining
         */
        public Builder disableSearch() {
            this.disableSearch = true;
            return this;
        }

        /**
         * Controls whether web search is disabled for this request.
         * 
         * When set to true, forces the model to operate in "offline-like" mode using only
         * its training data. When set to false (default), allows normal web search functionality.
         * 
         * @param disableSearch true to disable web search and use only training data,
         *                     false to allow normal web search behavior
         * @return This builder for method chaining
         */
        public Builder disableSearch(boolean disableSearch) {
            this.disableSearch = disableSearch;
            return this;
        }

        /**
         * Enables the search classifier to intelligently determine when web search is necessary.
         * 
         * The search classifier is a trained AI model that automatically analyzes your query
         * and decides whether web search would be beneficial for providing a better response.
         * This provides intelligent search optimization without manual intervention.
         * 
         * How the search classifier works:
         * • <b>Search triggered</b>: For queries requiring current information, facts, research,
         *   real-time data, or specific web content (e.g., "latest news", "current prices")
         * • <b>Search skipped</b>: For creative tasks, mathematical problems, general knowledge
         *   that doesn't require real-time data, or computational requests
         * 
         * Benefits:
         * • Automatic performance optimization by only searching when beneficial
         * • Improved response times for queries that don't need web search
         * • Intelligent decision-making based on query context and content
         * • Better user experience with appropriate information sources
         * • Reduces unnecessary search operations while maintaining quality
         * 
         * Typical search-triggering queries:
         * • "What are the latest developments in quantum computing?"
         * • "Current weather in San Francisco"
         * • "Recent news about renewable energy"
         * • "What happened in the stock market today?"
         * 
         * Typical non-search queries:
         * • "What is 2 + 2?"
         * • "Write a creative story about a dragon"
         * • "Explain the concept of recursion"
         * • "Generate a business name for a bakery"
         * 
         * Best practices:
         * • Use for mixed workloads with varying query types
         * • Ideal for general-purpose applications where query patterns are unknown
         * • Combines well with other search parameters when search is triggered
         * • Provides automatic optimization without manual query analysis
         * 
         * Note: Pricing remains the same regardless of whether search is triggered.
         * This feature optimizes performance and user experience, not cost.
         * 
         * @return This builder for method chaining
         */
        public Builder enableSearchClassifier() {
            this.enableSearchClassifier = true;
            return this;
        }

        /**
         * Controls whether the search classifier is enabled for intelligent search decision-making.
         * 
         * When set to true, enables the AI-powered search classifier that automatically determines
         * whether web search would benefit the response. When false (default), uses standard
         * search behavior based on other parameters.
         * 
         * @param enableSearchClassifier true to enable intelligent search classification,
         *                              false to use standard search behavior
         * @return This builder for method chaining
         */
        public Builder enableSearchClassifier(boolean enableSearchClassifier) {
            this.enableSearchClassifier = enableSearchClassifier;
            return this;
        }

        /**
         * Sets the search after date filter to limit results to content published on or after the specified date.
         * 
         * This filter restricts search results based on when content was **originally created or published**.
         * Use this when you need to:
         * • Find content published within a specific timeframe
         * • Exclude outdated publications
         * • Focus on recent developments and trends
         * • Get current information for rapidly evolving topics
         * 
         * Supported date formats (automatically converted to MM/DD/YYYY):
         * • "03/15/2025" or "3/15/2025" (MM/DD/YYYY - preferred format)
         * • "2025-03-15" (ISO format)
         * • "15.03.2025" (European format)
         * • "03-15-2025" (alternative format)
         * 
         * Usage examples:
         * • Recent news: .searchAfterDate("01/01/2025") 
         * • Last 30 days: .searchAfterDate(PerplexityDateValidator.CommonDates.daysAgo(30))
         * • This year only: .searchAfterDate("01/01/2025")
         * 
         * Best practices:
         * • Combine with searchBeforeDate() for specific time ranges
         * • Use for current events, news, and trending topics
         * • Consider your query's time sensitivity when setting dates
         * • Narrower date ranges typically improve result relevance
         * 
         * @param date Date string in various formats (automatically validated and converted)
         * @return This builder for method chaining
         * @throws IllegalArgumentException if date format is invalid
         */
        public Builder searchAfterDate(String date) {
            this.searchAfterDateFilter = PerplexityDateValidator.validateAndFormat(date);
            return this;
        }

        /**
         * Sets the search before date filter to limit results to content published on or before the specified date.
         * 
         * This filter restricts search results based on when content was **originally created or published**.
         * Use this when you need to:
         * • Conduct historical analysis of specific time periods
         * • Exclude content published after a certain date
         * • Focus on content from a particular era or timeframe
         * • Avoid overly recent information that might not be relevant
         * 
         * Supported date formats (automatically converted to MM/DD/YYYY):
         * • "12/31/2024" or "12/31/2024" (MM/DD/YYYY - preferred format)
         * • "2024-12-31" (ISO format)
         * • "31.12.2024" (European format)
         * • "12-31-2024" (alternative format)
         * 
         * Usage examples:
         * • Historical analysis: .searchBeforeDate("12/31/2020")
         * • Pre-pandemic content: .searchBeforeDate("03/01/2020")
         * • Exclude recent changes: .searchBeforeDate("01/01/2024")
         * 
         * Best practices:
         * • Combine with searchAfterDate() to create specific date ranges
         * • Use for historical research and trend analysis
         * • Consider the context of your query when setting cutoff dates
         * • Useful for studying how topics evolved over time
         * 
         * @param date Date string in various formats (automatically validated and converted)
         * @return This builder for method chaining
         * @throws IllegalArgumentException if date format is invalid
         */
        public Builder searchBeforeDate(String date) {
            this.searchBeforeDateFilter = PerplexityDateValidator.validateAndFormat(date);
            return this;
        }

        /**
         * Sets the last updated after date filter to find content that was modified or updated on or after the specified date.
         * 
         * This filter restricts search results based on when content was **last modified or updated**, 
         * not when it was originally published. This is particularly useful for finding:
         * • Recently maintained or refreshed content
         * • Content that has been actively updated within a specific timeframe
         * • Documentation or articles that reflect current information
         * • Dynamic content like prices, statistics, or frequently changing data
         * 
         * Supported date formats (automatically converted to MM/DD/YYYY):
         * • "01/01/2025" or "1/1/2025" (MM/DD/YYYY - preferred format)
         * • "2025-01-01" (ISO format)
         * • "01.01.2025" (European format)
         * • "01-01-2025" (alternative format)
         * 
         * Usage examples:
         * • Recently updated docs: .lastUpdatedAfter("01/01/2025")
         * • Fresh content: .lastUpdatedAfter(PerplexityDateValidator.CommonDates.daysAgo(7))
         * • Maintained resources: .lastUpdatedAfter("06/01/2024")
         * 
         * Best practices:
         * • Use for finding current and accurate information
         * • Combine with publication date filters for comprehensive filtering
         * • Particularly useful for technical documentation and reference materials
         * • Consider using recent dates for rapidly changing topics (prices, news)
         * 
         * Quality indicator: Recently updated content often indicates:
         * • Active maintenance and higher reliability
         * • Current best practices and standards
         * • Accurate and up-to-date information
         * 
         * @param date Date string in various formats (automatically validated and converted)
         * @return This builder for method chaining
         * @throws IllegalArgumentException if date format is invalid
         */
        public Builder lastUpdatedAfter(String date) {
            this.lastUpdatedAfterFilter = PerplexityDateValidator.validateAndFormat(date);
            return this;
        }

        /**
         * Sets the last updated before date filter to find content that was last modified or updated on or before the specified date.
         * 
         * This filter restricts search results based on when content was **last modified or updated**, 
         * not when it was originally published. This is useful for:
         * • Finding potentially outdated content that hasn't been updated recently
         * • Identifying content that may need maintenance or review
         * • Historical analysis of content maintenance patterns
         * • Excluding recently updated content when studying past states
         * 
         * Supported date formats (automatically converted to MM/DD/YYYY):
         * • "12/31/2023" or "12/31/2023" (MM/DD/YYYY - preferred format)
         * • "2023-12-31" (ISO format)
         * • "31.12.2023" (European format)
         * • "12-31-2023" (alternative format)
         * 
         * Usage examples:
         * • Find stale content: .lastUpdatedBefore("01/01/2024")
         * • Pre-update analysis: .lastUpdatedBefore("06/01/2024")
         * • Historical maintenance tracking: .lastUpdatedBefore("01/01/2023")
         * 
         * Best practices:
         * • Use with lastUpdatedAfter() to create specific update date ranges
         * • Helpful for content audit and maintenance workflows
         * • Consider combining with publication date filters for comprehensive analysis
         * • Useful for identifying content that may need refreshing
         * 
         * Common use cases:
         * • Content auditing: Find articles not updated in the last year
         * • Quality assurance: Identify potentially outdated documentation
         * • Maintenance planning: Locate resources needing attention
         * 
         * @param date Date string in various formats (automatically validated and converted)
         * @return This builder for method chaining
         * @throws IllegalArgumentException if date format is invalid
         */
        public Builder lastUpdatedBefore(String date) {
            this.lastUpdatedBeforeFilter = PerplexityDateValidator.validateAndFormat(date);
            return this;
        }

        /**
         * Sets the web search options.
         * @param webSearchOptions The web search configuration
         * @return This builder for method chaining
         */
        public Builder webSearchOptions(WebSearchOptions webSearchOptions) {
            this.webSearchOptions = webSearchOptions;
            return this;
        }

        /**
         * Configures web search options using a builder function.
         * @param configurer Function to configure web search options
         * @return This builder for method chaining
         */
        public Builder webSearchOptions(java.util.function.Consumer<WebSearchOptions.Builder> configurer) {
            WebSearchOptions.Builder builder = WebSearchOptions.builder();
            configurer.accept(builder);
            this.webSearchOptions = builder.build();
            return this;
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