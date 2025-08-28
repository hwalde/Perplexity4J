package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.api.base.ApiClientSettings;
import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityChatCompletionResponse;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityModel;

/**
 * Example showing how to configure the PerplexityClient with custom settings.
 * Demonstrates different ways to provide API keys and configure the client.
 */
public class PerplexityCustomSettingsExample {
    public static void main(String[] args) {
        // Method 1: Default client - reads from PERPLEXITY_API_KEY environment variable
        System.out.println("=== Method 1: Environment Variable ===");
        PerplexityClient defaultClient = new PerplexityClient();
        
        // Method 2: Provide API key through settings
        System.out.println("\n=== Method 2: API Key in Settings ===");
        ApiClientSettings settings = ApiClientSettings.builder()
                .setBearerAuthenticationKey("your-api-key-here")  // Replace with actual API key
                .build();
        PerplexityClient customClient = new PerplexityClient(settings);
        
        // Method 3: Custom base URL (for testing or proxies)
        System.out.println("\n=== Method 3: Custom Base URL ===");
        PerplexityClient proxyClient = new PerplexityClient(
                ApiClientSettings.builder().build(), 
                "https://api.perplexity.ai"  // Could be a proxy URL
        );
        
        // Use the client (example with default client)
        try {
            PerplexityChatCompletionResponse response = defaultClient.chat().completion()
                    .model(PerplexityModel.SONAR)
                    .addUserMessage("Hello! Can you help me understand how API keys work?")
                    .maxTokens(512)
                    .temperature(0.5)
                    .execute();
            
            System.out.println("\nResponse: " + response.assistantMessage());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.err.println("Make sure PERPLEXITY_API_KEY environment variable is set.");
        }
        
        // Example with exponential backoff for rate limit handling
        System.out.println("\n=== With Exponential Backoff ===");
        try {
            PerplexityChatCompletionResponse response = defaultClient.chat().completion()
                    .model(PerplexityModel.SONAR)
                    .addUserMessage("What's the weather like today?")
                    .maxTokens(256)
                    .executeWithExponentialBackoff();  // Automatically retries on rate limits
            
            System.out.println("Response: " + response.assistantMessage());
        } catch (Exception e) {
            System.err.println("Error even after retries: " + e.getMessage());
        }
    }
}