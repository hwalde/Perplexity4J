package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.*;

import java.util.List;

/**
 * Example demonstrating advanced web search options and location-based search.
 * Shows how to customize search behavior, context size, and location settings.
 */
public class PerplexityWebSearchOptionsExample {
    public static void main(String[] args) {
        PerplexityClient client = new PerplexityClient();

        // Example 1: Basic web search options
        System.out.println("=== BASIC WEB SEARCH OPTIONS ===");
        
        PerplexityChatCompletionResponse basicResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("You are a local travel guide.")
                .addUserMessage("What are the best restaurants in San Francisco for tech workers?")
                .webSearchOptions(WebSearchOptions.builder()
                    .highContext() // Maximum search context for comprehensive results
                    .enhancedImages() // Include relevant images
                    .build())
                .maxTokens(1500)
                .temperature(0.7)
                .execute();

        System.out.println("Response with high context search:");
        System.out.println(basicResponse.assistantMessage());
        
        List<SearchResult> sources = basicResponse.getSearchResults();
        System.out.println("\nSources used (" + sources.size() + "):");
        sources.forEach(source -> System.out.println("- " + source.toDisplayString()));

        // Example 2: Location-based search
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== LOCATION-BASED SEARCH ===");
        
        PerplexityChatCompletionResponse locationResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("Provide location-specific information and recommendations.")
                .addUserMessage("What are the current weather conditions and weekend events happening nearby?")
                .webSearchOptions(WebSearchOptions.builder()
                    .mediumContext()
                    .userLocation(UserLocation.builder()
                        .city("Berlin")
                        .region("Berlin")
                        .country("DE")
                        .coordinates(52.5200, 13.4050) // Berlin coordinates
                        .build())
                    .build())
                .maxTokens(1200)
                .temperature(0.5)
                .execute();

        System.out.println("Location-aware response (Berlin, Germany):");
        System.out.println(locationResponse.assistantMessage());

        // Example 3: Cost-optimized vs comprehensive search
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== COST OPTIMIZATION COMPARISON ===");
        
        String question = "What are the latest developments in quantum computing research?";
        
        // Low-cost search
        System.out.println("--- LOW COST SEARCH ---");
        PerplexityChatCompletionResponse lowCostResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addSystemMessage("Provide a concise summary of recent developments.")
                .addUserMessage(question)
                .webSearchOptions(WebSearchOptions.Presets.LOW_COST)
                .maxTokens(800)
                .temperature(0.3)
                .execute();

        System.out.println("Low-cost response (" + lowCostResponse.getTotalTokens() + " tokens):");
        System.out.println(lowCostResponse.assistantMessage());

        // Comprehensive search
        System.out.println("\n--- COMPREHENSIVE SEARCH ---");
        PerplexityChatCompletionResponse comprehensiveResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("Provide detailed analysis with multiple perspectives.")
                .addUserMessage(question)
                .webSearchOptions(WebSearchOptions.Presets.COMPREHENSIVE)
                .maxTokens(1500)
                .temperature(0.3)
                .execute();

        System.out.println("Comprehensive response (" + comprehensiveResponse.getTotalTokens() + " tokens):");
        System.out.println(comprehensiveResponse.assistantMessage());

        // Example 4: Location-specific business search
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== LOCATION-SPECIFIC BUSINESS SEARCH ===");
        
        PerplexityChatCompletionResponse businessResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("You are a local business consultant.")
                .addUserMessage("I need to find coworking spaces and startup accelerators in my area. Include prices, amenities, and contact information.")
                .webSearchOptions(opts -> opts
                    .highContext()
                    .enhancedImages()
                    .userLocation(loc -> loc
                        .city("Austin")
                        .region("Texas")
                        .country("US")))
                .maxTokens(2000)
                .temperature(0.4)
                .execute();

        System.out.println("Austin, TX business search results:");
        System.out.println(businessResponse.assistantMessage());

        // Example 5: Research-focused search
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== RESEARCH-FOCUSED SEARCH ===");
        
        PerplexityChatCompletionResponse researchResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("You are a research assistant focused on providing detailed, accurate information with sources.")
                .addUserMessage("What are the environmental impacts of cryptocurrency mining? Include recent studies and statistics.")
                .webSearchOptions(WebSearchOptions.Presets.RESEARCH)
                .maxTokens(2500)
                .temperature(0.2)
                .execute();

        System.out.println("Research-focused response:");
        System.out.println(researchResponse.assistantMessage());
        
        System.out.println("\nResearch sources:");
        List<SearchResult> researchSources = researchResponse.getSearchResults();
        researchSources.forEach(source -> {
            System.out.println("- " + source.title());
            System.out.println("  " + source.getDomain() + 
                             (source.hasDate() ? " (" + source.date() + ")" : ""));
        });

        // Example 6: Multiple location comparison
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== MULTI-LOCATION COMPARISON ===");
        
        // First location: New York
        PerplexityChatCompletionResponse nyResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("Provide location-specific cost of living information.")
                .addUserMessage("What is the average rent for a 2-bedroom apartment and typical software engineer salary?")
                .webSearchOptions(WebSearchOptions.builder()
                    .mediumContext()
                    .userLocation(UserLocation.cityCountry("New York City", "US"))
                    .build())
                .maxTokens(800)
                .temperature(0.3)
                .execute();

        // Second location: Berlin
        PerplexityChatCompletionResponse berlinResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("Provide location-specific cost of living information.")
                .addUserMessage("What is the average rent for a 2-bedroom apartment and typical software engineer salary?")
                .webSearchOptions(WebSearchOptions.builder()
                    .mediumContext()
                    .userLocation(UserLocation.cityCountry("Berlin", "DE"))
                    .build())
                .maxTokens(800)
                .temperature(0.3)
                .execute();

        System.out.println("NEW YORK CITY:");
        System.out.println(nyResponse.assistantMessage());
        
        System.out.println("\nBERLIN:");
        System.out.println(berlinResponse.assistantMessage());

        // Token usage summary
        System.out.println("\n=== SEARCH CONTEXT IMPACT ON TOKEN USAGE ===");
        System.out.println("Low context search: " + lowCostResponse.getTotalTokens() + " tokens");
        System.out.println("Medium context search: " + locationResponse.getTotalTokens() + " tokens");
        System.out.println("High context search: " + comprehensiveResponse.getTotalTokens() + " tokens");
        
        System.out.println("\n=== WEB SEARCH OPTIONS BEST PRACTICES ===");
        System.out.println("1. Use LOW context for simple queries to save costs");
        System.out.println("2. Use HIGH context for comprehensive research needs");
        System.out.println("3. Enable enhanced images for visual content needs");
        System.out.println("4. Provide specific location data for local queries");
        System.out.println("5. Use coordinates + city/region for best location accuracy");
        System.out.println("6. Consider preset configurations for common use cases");
    }
}