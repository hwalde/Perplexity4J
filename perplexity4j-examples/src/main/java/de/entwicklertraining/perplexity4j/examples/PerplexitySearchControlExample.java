package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.*;

/**
 * Comprehensive example demonstrating search control features.
 * 
 * This example showcases how to control when and how Perplexity searches the web using:
 * • Search Classifier: Let AI intelligently decide when to search based on query context
 * • Disable Search: Turn off web search completely for specific requests
 * 
 * Search control provides powerful optimization capabilities for:
 * • Performance optimization by only searching when beneficial
 * • Consistent responses for creative and computational tasks
 * • Automatic intelligence for mixed query workloads
 * • Deterministic behavior when needed
 */
public class PerplexitySearchControlExample {
    public static void main(String[] args) {
        PerplexityClient client = new PerplexityClient();

        // Example 1: Search Classifier - Let AI decide when to search
        System.out.println("=== SEARCH CLASSIFIER: INTELLIGENT SEARCH DECISIONS ===");
        
        // Query that will likely trigger search (current information needed)
        System.out.println("--- Query likely to TRIGGER search ---");
        PerplexityChatCompletionResponse currentEventResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addUserMessage("What are the latest developments in quantum computing this week?")
                .enableSearchClassifier()
                .maxTokens(1000)
                .temperature(0.3)
                .execute();
        
        System.out.println("Query: Latest quantum computing developments");
        System.out.println("Response: " + currentEventResponse.assistantMessage());
        System.out.println("Sources found: " + currentEventResponse.getSearchResults().size());
        
        // Query that will likely skip search (general knowledge)
        System.out.println("\n--- Query likely to SKIP search ---");
        PerplexityChatCompletionResponse generalKnowledgeResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addUserMessage("Explain the concept of recursion in programming with a simple example")
                .enableSearchClassifier()
                .maxTokens(800)
                .temperature(0.3)
                .execute();
        
        System.out.println("Query: Explain recursion concept");
        System.out.println("Response: " + generalKnowledgeResponse.assistantMessage());
        System.out.println("Sources found: " + generalKnowledgeResponse.getSearchResults().size());

        // Example 2: Creative Tasks with Disabled Search
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== DISABLED SEARCH: CREATIVE CONTENT GENERATION ===");
        
        PerplexityChatCompletionResponse creativeResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("You are a creative writer with vivid imagination.")
                .addUserMessage("Write a short science fiction story about time travel paradoxes. Make it engaging and original.")
                .disableSearch() // Force offline-like mode
                .maxTokens(1500)
                .temperature(0.8) // Higher creativity
                .execute();
        
        System.out.println("Creative Story (no web search):");
        System.out.println(creativeResponse.assistantMessage());
        System.out.println("Sources used: " + creativeResponse.getSearchResults().size() + " (should be 0)");

        // Example 3: Mathematical Computation without Search
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== DISABLED SEARCH: MATHEMATICAL COMPUTATIONS ===");
        
        PerplexityChatCompletionResponse mathResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addSystemMessage("You are a mathematics expert. Provide clear explanations and step-by-step solutions.")
                .addUserMessage("Solve this system of equations: 2x + 3y = 7 and x - y = 1. Show all steps and verify the solution.")
                .disableSearch(true) // Explicit disable
                .maxTokens(800)
                .temperature(0.2) // Low temperature for accuracy
                .execute();
        
        System.out.println("Mathematical Solution (no web search):");
        System.out.println(mathResponse.assistantMessage());

        // Example 4: Search Classifier vs Normal Search Comparison
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== COMPARISON: SEARCH CLASSIFIER vs NORMAL SEARCH ===");
        
        String ambiguousQuery = "Tell me about Python";
        
        // With search classifier
        System.out.println("--- With Search Classifier ---");
        PerplexityChatCompletionResponse classifierResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addUserMessage(ambiguousQuery)
                .enableSearchClassifier()
                .maxTokens(1000)
                .temperature(0.3)
                .execute();
        
        System.out.println("Response: " + classifierResponse.assistantMessage().substring(0, Math.min(200, classifierResponse.assistantMessage().length())) + "...");
        System.out.println("Sources: " + classifierResponse.getSearchResults().size());
        
        // Normal search behavior
        System.out.println("\n--- Normal Search Behavior ---");
        PerplexityChatCompletionResponse normalResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addUserMessage(ambiguousQuery)
                .maxTokens(1000)
                .temperature(0.3)
                .execute();
        
        System.out.println("Response: " + normalResponse.assistantMessage().substring(0, Math.min(200, normalResponse.assistantMessage().length())) + "...");
        System.out.println("Sources: " + normalResponse.getSearchResults().size());

        // Example 5: Business Logic with Mixed Query Types
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== BUSINESS APPLICATION: MIXED QUERY WORKLOAD ===");
        
        String[] mixedQueries = {
            "What is 15% of 2500?", // Mathematical - likely no search
            "What are today's Tesla stock prices?", // Current data - likely search
            "Write a professional email template for following up with clients", // Creative - likely no search
            "What are the latest FDA approvals this month?" // Current events - likely search
        };
        
        System.out.println("Testing mixed query types with search classifier:");
        for (int i = 0; i < mixedQueries.length; i++) {
            PerplexityChatCompletionResponse response = client.chat().completion()
                    .model(PerplexityModel.SONAR)
                    .addUserMessage(mixedQueries[i])
                    .enableSearchClassifier()
                    .maxTokens(500)
                    .temperature(0.4)
                    .execute();
            
            System.out.println((i + 1) + ". Query: " + mixedQueries[i]);
            System.out.println("   Search triggered: " + (response.getSearchResults().size() > 0 ? "YES" : "NO"));
            System.out.println("   Sources: " + response.getSearchResults().size());
            System.out.println();
        }

        // Example 6: Deterministic Responses for Testing
        System.out.println("=== DETERMINISTIC RESPONSES FOR TESTING ===");
        
        String testQuery = "Generate 5 creative business names for a coffee shop";
        System.out.println("Query: " + testQuery);
        System.out.println("Running same query multiple times with disabled search for consistency:\n");
        
        for (int i = 1; i <= 3; i++) {
            PerplexityChatCompletionResponse deterministicResponse = client.chat().completion()
                    .model(PerplexityModel.SONAR)
                    .addUserMessage(testQuery)
                    .disableSearch()
                    .maxTokens(300)
                    .temperature(0.1) // Very low for consistency
                    .execute();
            
            System.out.println("Run " + i + ":");
            System.out.println(deterministicResponse.assistantMessage());
            System.out.println("Tokens used: " + deterministicResponse.getTotalTokens());
            System.out.println();
        }

        // Performance and Usage Analysis
        System.out.println("=== PERFORMANCE & USAGE ANALYSIS ===");
        System.out.println("Search Classifier Examples:");
        System.out.println("• Current events query tokens: " + currentEventResponse.getTotalTokens());
        System.out.println("• General knowledge query tokens: " + generalKnowledgeResponse.getTotalTokens());
        
        System.out.println("\nDisabled Search Examples:");
        System.out.println("• Creative story tokens: " + creativeResponse.getTotalTokens());
        System.out.println("• Mathematical solution tokens: " + mathResponse.getTotalTokens());
        
        System.out.println("\n=== SEARCH CONTROL BEST PRACTICES ===");
        System.out.println("1. Use Search Classifier for mixed workloads with varying query types");
        System.out.println("2. Use Disabled Search for creative content, math, and offline-like experiences");
        System.out.println("3. Search Classifier provides automatic optimization without manual intervention");
        System.out.println("4. Disabled Search ensures consistent responses based on training data");
        System.out.println("5. Both features optimize performance, not cost (pricing remains the same)");
        System.out.println("6. Consider user experience - search classifier provides appropriate information sources");
        System.out.println("7. Use disabled search when web access should be avoided for security/privacy");
        System.out.println("8. Search classifier ideal for general-purpose applications with unknown query patterns");
    }
}