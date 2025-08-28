package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * Common response methods shared between normal and async chat completion responses.
 * This interface provides default implementations to avoid code duplication.
 */
public interface PerplexityChatCompletionResponseMethods {

    // Abstract method that concrete responses must implement
    JSONObject getResponseJson();

    // Default method implementations
    default String assistantMessage() {
        try {
            JSONArray choices = getResponseJson().getJSONArray("choices");
            JSONObject firstChoice = choices.getJSONObject(0);
            JSONObject message = firstChoice.getJSONObject("message");
            return message.optString("content", null);
        } catch (Exception e) {
            return null;
        }
    }

    default String finishReason() {
        try {
            JSONArray choices = getResponseJson().getJSONArray("choices");
            JSONObject firstChoice = choices.getJSONObject(0);
            return firstChoice.optString("finish_reason", null);
        } catch (Exception e) {
            return null;
        }
    }

    default String assistantMessageWithoutCitations() {
        String originalMessage = assistantMessage();
        if (originalMessage == null) {
            return null;
        }

        try {
            JSONArray citations = getResponseJson().optJSONArray("citations");
            if (citations != null) {
                int citationCount = citations.length();
                for (int i = 0; i < citationCount; i++) {
                    originalMessage = originalMessage.replace("[" + (i+1) + "]", "");
                }
            }
            return originalMessage;
        } catch (Exception e) {
            return originalMessage;
        }
    }

    default List<String> getCitations() {
        List<String> citationList = new ArrayList<>();
        JSONArray citations = getResponseJson().optJSONArray("citations");
        if (citations != null) {
            for (int i = 0; i < citations.length(); i++) {
                citationList.add(citations.optString(i, ""));
            }
        }
        return citationList;
    }

    default String getId() {
        return getResponseJson().optString("id", null);
    }

    default String getModel() {
        return getResponseJson().optString("model", null);
    }

    default long getCreated() {
        return getResponseJson().optLong("created", -1);
    }

    default String getObjectType() {
        return getResponseJson().optString("object", null);
    }

    default JSONObject getUsageInfo() {
        return getResponseJson().optJSONObject("usage");
    }

    default int getPromptTokens() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("prompt_tokens", -1) : -1;
    }

    default int getCompletionTokens() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("completion_tokens", -1) : -1;
    }

    default int getTotalTokens() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("total_tokens", -1) : -1;
    }

    default String getSearchContextSize() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optString("search_context_size", null) : null;
    }

    default int getCitationTokens() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("citation_tokens", -1) : -1;
    }

    default int getNumSearchQueries() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("num_search_queries", -1) : -1;
    }

    default int getReasoningTokens() {
        JSONObject usage = getUsageInfo();
        return usage != null ? usage.optInt("reasoning_tokens", -1) : -1;
    }

    default List<SearchResult> getSearchResults() {
        List<SearchResult> results = new ArrayList<>();
        JSONArray searchResults = getResponseJson().optJSONArray("search_results");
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

    default List<String> getRelatedQuestions() {
        List<String> questions = new ArrayList<>();
        JSONArray relatedQuestions = getResponseJson().optJSONArray("related_questions");
        if (relatedQuestions != null) {
            for (int i = 0; i < relatedQuestions.length(); i++) {
                questions.add(relatedQuestions.optString(i, ""));
            }
        }
        return questions;
    }

    default List<JSONObject> getChoices() {
        List<JSONObject> choices = new ArrayList<>();
        JSONArray choicesArray = getResponseJson().optJSONArray("choices");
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

    default String getChoiceMessage(int choiceIndex) {
        try {
            JSONArray choices = getResponseJson().getJSONArray("choices");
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

    default String getChoiceFinishReason(int choiceIndex) {
        try {
            JSONArray choices = getResponseJson().getJSONArray("choices");
            if (choiceIndex < choices.length()) {
                JSONObject choice = choices.getJSONObject(choiceIndex);
                return choice.optString("finish_reason", null);
            }
        } catch (Exception e) {
            // Choice not available
        }
        return null;
    }

    default String extractStructuredContent() {
        String message = assistantMessage();
        if (message == null) {
            return null;
        }
        
        Pattern thinkPattern = Pattern.compile("<think>.*?</think>(.*)", Pattern.DOTALL);
        Matcher matcher = thinkPattern.matcher(message);
        
        if (matcher.find()) {
            return matcher.group(1).trim();
        }
        
        return message;
    }

    default String extractReasoningContent() {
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

    default boolean isReasoningResponse() {
        String message = assistantMessage();
        return message != null && message.contains("<think>") && message.contains("</think>");
    }

    default boolean wasTruncated() {
        return "length".equals(finishReason());
    }

    default boolean isComplete() {
        return "stop".equals(finishReason());
    }

    default boolean hasSearchResults() {
        return !getSearchResults().isEmpty();
    }

    default boolean hasCitations() {
        return !getCitations().isEmpty();
    }

    default String getUsageSummary() {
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