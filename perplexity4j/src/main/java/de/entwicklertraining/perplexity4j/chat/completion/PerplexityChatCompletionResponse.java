package de.entwicklertraining.perplexity4j.chat.completion;

import de.entwicklertraining.perplexity4j.PerplexityResponse;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * Represents a response from the Perplexity Chat Completion API.
 * Provides methods to access completion results, citations, and metadata.
 */
public class PerplexityChatCompletionResponse extends PerplexityResponse<PerplexityChatCompletionRequest> {

    /**
     * Constructs a PerplexityChatCompletionResponse.
     *
     * @param json    The raw JSON response object.
     * @param request The original request that led to this response.
     */
    public PerplexityChatCompletionResponse(JSONObject json, PerplexityChatCompletionRequest request) {
        super(json, request);
    }

    /**
     * Extract the first choice's message content, if present.
     */
    public String assistantMessage() {
        try {
            JSONArray choices = getJson().getJSONArray("choices");
            JSONObject firstChoice = choices.getJSONObject(0);
            JSONObject message = firstChoice.getJSONObject("message");
            return message.optString("content", null);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Return the "finish_reason" of the first choice, if available.
     */
    public String finishReason() {
        try {
            JSONArray choices = getJson().getJSONArray("choices");
            JSONObject firstChoice = choices.getJSONObject(0);
            return firstChoice.optString("finish_reason", null);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Returns the assistantMessage() content without citation markers like [0], [1], etc.
     * The number of citations is taken from the top-level "citations" array in the JSON.
     */
    public String assistantMessageWithoutCitations() {
        String originalMessage = assistantMessage();
        if (originalMessage == null) {
            return null;
        }

        try {
            JSONArray citations = getJson().optJSONArray("citations");
            if (citations != null) {
                int citationCount = citations.length();
                // Remove each citation reference [0] to [citationCount - 1]
                for (int i = 0; i < citationCount; i++) {
                    originalMessage = originalMessage.replace("[" + (i+1) + "]", "");
                }
            }
            return originalMessage;
        } catch (Exception e) {
            // In case of any unexpected parsing error, just return the original message.
            return originalMessage;
        }
    }

    /**
     * Returns a list of citations from the top-level "citations" array, if present.
     */
    public List<String> getCitations() {
        List<String> citationList = new ArrayList<>();
        JSONArray citations = getJson().optJSONArray("citations");
        if (citations != null) {
            for (int i = 0; i < citations.length(); i++) {
                citationList.add(citations.optString(i, ""));
            }
        }
        return citationList;
    }

    /**
     * Returns the unique identifier for this chat completion.
     * @return completion ID string
     */
    public String getId() {
        return getJson().optString("id", null);
    }

    /**
     * Returns the model that generated this response.
     * @return model name string
     */
    public String getModel() {
        return getJson().optString("model", null);
    }

    /**
     * Returns the Unix timestamp of when this completion was created.
     * @return creation timestamp as long, or -1 if not available
     */
    public long getCreated() {
        return getJson().optLong("created", -1);
    }

    /**
     * Returns the object type, which should always be "chat.completion".
     * @return object type string
     */
    public String getObjectType() {
        return getJson().optString("object", null);
    }

    /**
     * Returns usage information from the response, including token counts.
     * @return JSONObject with usage details, or null if not available
     */
    public JSONObject getUsageInfo() {
        return getJson().optJSONObject("usage");
    }

    /**
     * Returns the prompt token count from usage info.
     * @return prompt token count, or -1 if not available
     */
    public int getPromptTokens() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("prompt_tokens", -1) : -1;
    }

    /**
     * Returns the completion token count from usage info.
     * @return completion token count, or -1 if not available
     */
    public int getCompletionTokens() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("completion_tokens", -1) : -1;
    }

    /**
     * Returns the total token count from usage info.
     * @return total token count, or -1 if not available
     */
    public int getTotalTokens() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("total_tokens", -1) : -1;
    }

    /**
     * Returns the search context size used for this request.
     * @return search context size string ("low", "medium", "high"), or null if not available
     */
    public String getSearchContextSize() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optString("search_context_size", null) : null;
    }

    /**
     * Returns the citation token count from usage info.
     * @return citation token count, or -1 if not available
     */
    public int getCitationTokens() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("citation_tokens", -1) : -1;
    }

    /**
     * Returns the number of search queries made for this request.
     * @return number of search queries, or -1 if not available
     */
    public int getNumSearchQueries() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("num_search_queries", -1) : -1;
    }

    /**
     * Returns the reasoning token count for reasoning models.
     * Only available for sonar-reasoning and sonar-reasoning-pro models.
     * @return reasoning token count, or -1 if not available
     */
    public int getReasoningTokens() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("reasoning_tokens", -1) : -1;
    }

    /**
     * Returns a list of search results that were used to generate the response.
     * These provide transparency about the sources used by the model.
     * @return List of SearchResult objects, empty if no search results available
     */
    public List<SearchResult> getSearchResults() {
        List<SearchResult> results = new ArrayList<>();
        JSONArray searchResults = getJson().optJSONArray("search_results");
        if (searchResults != null) {
            for (int i = 0; i < searchResults.length(); i++) {
                try {
                    JSONObject result = searchResults.getJSONObject(i);
                    String title = result.optString("title", "");
                    String url = result.optString("url", "");
                    String date = result.optString("date", null);
                    
                    if (!title.isEmpty() && !url.isEmpty()) {
                        results.add(new SearchResult(title, url, date));
                    }
                } catch (Exception e) {
                    // Skip malformed search result
                }
            }
        }
        return results;
    }

    /**
     * Returns a list of related questions suggested by the model.
     * Only available if return_related_questions was set to true in the request.
     * @return List of related question strings, empty if not available
     */
    public List<String> getRelatedQuestions() {
        // Note: The exact field name for related questions may vary
        // This is a placeholder implementation as the API docs don't specify the exact structure
        List<String> questions = new ArrayList<>();
        JSONArray relatedQuestions = getJson().optJSONArray("related_questions");
        if (relatedQuestions != null) {
            for (int i = 0; i < relatedQuestions.length(); i++) {
                questions.add(relatedQuestions.optString(i, ""));
            }
        }
        return questions;
    }

    /**
     * Returns all choices from the response.
     * @return List of choice JSONObjects
     */
    public List<JSONObject> getChoices() {
        List<JSONObject> choices = new ArrayList<>();
        JSONArray choicesArray = getJson().optJSONArray("choices");
        if (choicesArray != null) {
            for (int i = 0; i < choicesArray.length(); i++) {
                try {
                    choices.add(choicesArray.getJSONObject(i));
                } catch (Exception e) {
                    // Skip malformed choice
                }
            }
        }
        return choices;
    }

    /**
     * Returns the message from a specific choice index.
     * @param choiceIndex the index of the choice (0-based)
     * @return message content string, or null if not available
     */
    public String getChoiceMessage(int choiceIndex) {
        try {
            JSONArray choices = getJson().getJSONArray("choices");
            if (choiceIndex < choices.length()) {
                JSONObject choice = choices.getJSONObject(choiceIndex);
                JSONObject message = choice.getJSONObject("message");
                return message.optString("content", null);
            }
        } catch (Exception e) {
            // Choice not available
        }
        return null;
    }

    /**
     * Returns the finish reason for a specific choice index.
     * @param choiceIndex the index of the choice (0-based)
     * @return finish reason ("stop" or "length"), or null if not available
     */
    public String getChoiceFinishReason(int choiceIndex) {
        try {
            JSONArray choices = getJson().getJSONArray("choices");
            if (choiceIndex < choices.length()) {
                JSONObject choice = choices.getJSONObject(choiceIndex);
                return choice.optString("finish_reason", null);
            }
        } catch (Exception e) {
            // Choice not available
        }
        return null;
    }

    /**
     * For reasoning models, extracts the JSON content from responses that contain &lt;think&gt; tags.
     * Reasoning models return content in the format: &lt;think&gt;...reasoning...&lt;/think&gt;{json}
     * This method extracts only the JSON part.
     * @return extracted JSON string, or original message if no think tags found
     */
    public String extractStructuredContent() {
        String message = assistantMessage();
        if (message == null) {
            return null;
        }
        
        // Look for pattern: <think>...</think>{...} or <think>...</think>content
        Pattern thinkPattern = Pattern.compile("<think>.*?</think>(.*)", Pattern.DOTALL);
        Matcher matcher = thinkPattern.matcher(message);
        
        if (matcher.find()) {
            return matcher.group(1).trim();
        }
        
        // No think tags found, return original message
        return message;
    }

    /**
     * For reasoning models, extracts only the reasoning content from &lt;think&gt; tags.
     * @return reasoning content, or null if no think tags found
     */
    public String extractReasoningContent() {
        String message = assistantMessage();
        if (message == null) {
            return null;
        }
        
        Pattern thinkPattern = Pattern.compile("<think>(.*?)</think>", Pattern.DOTALL);
        Matcher matcher = thinkPattern.matcher(message);
        
        if (matcher.find()) {
            return matcher.group(1).trim();
        }
        
        return null;
    }

    /**
     * Returns true if this response came from a reasoning model (contains think tags).
     * @return true if response contains reasoning tokens
     */
    public boolean isReasoningResponse() {
        String message = assistantMessage();
        return message != null && message.contains("<think>") && message.contains("</think>");
    }

    /**
     * Returns true if the response was truncated due to length limits.
     * @return true if finish reason is "length"
     */
    public boolean wasTruncated() {
        return "length".equals(finishReason());
    }

    /**
     * Returns true if the response completed normally.
     * @return true if finish reason is "stop"
     */
    public boolean isComplete() {
        return "stop".equals(finishReason());
    }

    /**
     * Returns true if search results are available.
     * @return true if search results were returned
     */
    public boolean hasSearchResults() {
        return !getSearchResults().isEmpty();
    }

    /**
     * Returns true if this response includes citations.
     * @return true if citations are available
     */
    public boolean hasCitations() {
        return !getCitations().isEmpty();
    }

    /**
     * Returns a summary of token usage for this response.
     * @return formatted string with token usage information
     */
    public String getUsageSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Tokens: ").append(getTotalTokens());
        summary.append(" (prompt: ").append(getPromptTokens());
        summary.append(", completion: ").append(getCompletionTokens()).append(")");
        
        if (getReasoningTokens() > 0) {
            summary.append(", reasoning: ").append(getReasoningTokens());
        }
        
        if (getCitationTokens() > 0) {
            summary.append(", citations: ").append(getCitationTokens());
        }
        
        if (getNumSearchQueries() > 0) {
            summary.append(", queries: ").append(getNumSearchQueries());
        }
        
        return summary.toString();
    }
}
