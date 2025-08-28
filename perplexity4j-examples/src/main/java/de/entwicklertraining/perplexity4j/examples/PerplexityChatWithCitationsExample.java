package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityChatCompletionResponse;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityModel;
import java.util.List;

/**
 * Example showing how to handle citations in Perplexity responses.
 * Perplexity includes web search results and citations in its responses.
 */
public class PerplexityChatWithCitationsExample {
    public static void main(String[] args) {
        // Create a client - reads API key from environment variable PERPLEXITY_API_KEY
        PerplexityClient client = new PerplexityClient();
        
        // Build a request that will likely include citations
        PerplexityChatCompletionResponse response = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addUserMessage("What are the current stock prices of major tech companies like Apple, Microsoft, and Google?")
                .maxTokens(2048)
                .returnRelatedQuestions(true)
                .execute();

        // Print the response with citations
        System.out.println("Response with citations:");
        System.out.println(response.assistantMessage());
        
        // Print the response without citations
        System.out.println("\nResponse without citations:");
        System.out.println(response.assistantMessageWithoutCitations());
        
        // Print individual citations
        List<String> citations = response.getCitations();
        if (!citations.isEmpty()) {
            System.out.println("\nCitations:");
            for (int i = 0; i < citations.size(); i++) {
                System.out.println("[" + (i + 1) + "] " + citations.get(i));
            }
        }
        
        System.out.println("\nFinish reason: " + response.finishReason());
    }
}