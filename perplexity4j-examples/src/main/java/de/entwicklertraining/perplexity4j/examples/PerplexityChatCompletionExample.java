package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityChatCompletionResponse;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityModel;
import de.entwicklertraining.perplexity4j.chat.completion.SearchResult;

import java.util.List;

/**
 * A simple example using the Perplexity Chat Completion API.
 * Shows how to send a basic chat request and process the response.
 */
public class PerplexityChatCompletionExample {
    public static void main(String[] args) {
        // Create a client - reads API key from environment variable PERPLEXITY_API_KEY
        PerplexityClient client = new PerplexityClient();
        
        // Build a simple chat completion request using the new API
        PerplexityChatCompletionResponse response = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO) // Use new model enum
                .addSystemMessage("You are a helpful research assistant.")
                .addUserMessage("What are the latest developments in quantum computing in 2024?")
                .maxTokens(1024)
                .temperature(0.7)
                .returnImages(true)
                .returnRelatedQuestions(true)
                .execute();

        // Print the assistant's response
        System.out.println("=== RESPONSE ===");
        System.out.println(response.assistantMessage());
        System.out.println("\nFinish reason: " + response.finishReason());

        // Print token usage information
        System.out.println("\n=== USAGE STATS ===");
        System.out.println("Prompt tokens: " + response.getPromptTokens());
        System.out.println("Completion tokens: " + response.getCompletionTokens());
        System.out.println("Total tokens: " + response.getTotalTokens());

        // Print search results (sources used)
        List<SearchResult> searchResults = response.getSearchResults();
        if (!searchResults.isEmpty()) {
            System.out.println("\n=== SOURCES USED ===");
            for (int i = 0; i < searchResults.size(); i++) {
                SearchResult result = searchResults.get(i);
                System.out.println((i + 1) + ". " + result.toDisplayString());
            }
        }

        // Print related questions if available
        List<String> relatedQuestions = response.getRelatedQuestions();
        if (!relatedQuestions.isEmpty()) {
            System.out.println("\n=== RELATED QUESTIONS ===");
            relatedQuestions.forEach(q -> System.out.println("- " + q));
        }

        // Print the raw JSON for debugging (optional)
        // System.out.println("\nRaw JSON response:");
        // System.out.println(response.getJson().toString(2));
    }
}