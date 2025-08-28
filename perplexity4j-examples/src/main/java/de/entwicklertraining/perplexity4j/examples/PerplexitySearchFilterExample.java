package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityChatCompletionResponse;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityModel;
import java.util.Arrays;

/**
 * Example demonstrating search domain filters and recency filters.
 * Shows how to restrict Perplexity's web search to specific domains or time periods.
 */
public class PerplexitySearchFilterExample {
    public static void main(String[] args) {
        // Create a client - reads API key from environment variable PERPLEXITY_API_KEY
        PerplexityClient client = new PerplexityClient();
        
        // Build a request with search domain filter
        System.out.println("=== Search with domain filter (Wikipedia only) ===");
        PerplexityChatCompletionResponse domainFilteredResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addUserMessage("What is machine learning?")
                .searchDomainFilter(Arrays.asList("wikipedia.org"))
                .maxTokens(1024)
                .execute();
        
        System.out.println("Response (Wikipedia sources only):");
        System.out.println(domainFilteredResponse.assistantMessage());
        
        // Build a request with recency filter
        System.out.println("\n=== Search with recency filter (past week) ===");
        PerplexityChatCompletionResponse recencyFilteredResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addUserMessage("What are the latest AI developments?")
                .searchRecencyFilter("week")  // Options: "day", "week", "month", "year"
                .maxTokens(1024)
                .execute();
        
        System.out.println("Response (recent sources only):");
        System.out.println(recencyFilteredResponse.assistantMessage());
        
        // Combine both filters
        System.out.println("\n=== Search with both domain and recency filters ===");
        PerplexityChatCompletionResponse combinedFilterResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addUserMessage("Latest tech news")
                .searchDomainFilter(Arrays.asList("techcrunch.com", "theverge.com", "arstechnica.com"))
                .searchRecencyFilter("day")
                .returnRelatedQuestions(true)
                .maxTokens(1024)
                .execute();
        
        System.out.println("Response (tech sites, last 24 hours):");
        System.out.println(combinedFilterResponse.assistantMessage());
    }
}