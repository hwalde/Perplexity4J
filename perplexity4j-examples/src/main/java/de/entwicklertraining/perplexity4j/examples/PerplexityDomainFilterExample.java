package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityChatCompletionResponse;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityModel;
import de.entwicklertraining.perplexity4j.chat.completion.SearchResult;

import java.util.Arrays;
import java.util.List;

/**
 * Comprehensive example demonstrating search domain filter capabilities.
 * Shows allowlist mode, denylist mode, and URL-level filtering for precise content control.
 */
public class PerplexityDomainFilterExample {
    public static void main(String[] args) {
        // Create a client - reads API key from environment variable PERPLEXITY_API_KEY
        PerplexityClient client = new PerplexityClient();
        
        // Example 1: Allowlist Mode - Include only specific domains
        System.out.println("=== ALLOWLIST MODE: Trusted Scientific Sources Only ===");
        PerplexityChatCompletionResponse allowlistResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addUserMessage("Tell me about the James Webb Space Telescope discoveries.")
                .searchDomainFilter(Arrays.asList(
                    "nasa.gov",
                    "wikipedia.org", 
                    "space.com"
                ))
                .maxTokens(1024)
                .returnRelatedQuestions(true)
                .execute();
        
        System.out.println("Response from trusted sources:");
        System.out.println(allowlistResponse.assistantMessage());
        printSources(allowlistResponse.getSearchResults());
        
        // Example 2: Denylist Mode - Exclude specific domains
        System.out.println("\n=== DENYLIST MODE: Exclude Social Media & Forums ===");
        PerplexityChatCompletionResponse denylistResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addUserMessage("What are the latest advancements in renewable energy?")
                .searchDomainFilter(Arrays.asList(
                    "-pinterest.com",
                    "-reddit.com",
                    "-quora.com",
                    "-twitter.com"
                ))
                .maxTokens(1024)
                .execute();
        
        System.out.println("Response excluding social media sources:");
        System.out.println(denylistResponse.assistantMessage());
        printSources(denylistResponse.getSearchResults());
        
        // Example 3: URL-Level Filtering - Granular control
        System.out.println("\n=== URL-LEVEL FILTERING: Specific Pages Only ===");
        PerplexityChatCompletionResponse urlFilterResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addUserMessage("Explain Python programming fundamentals.")
                .searchDomainFilter(Arrays.asList(
                    "https://docs.python.org/3/tutorial/",
                    "https://realpython.com",
                    "https://en.wikipedia.org/wiki/Python_(programming_language)"
                ))
                .maxTokens(1024)
                .execute();
        
        System.out.println("Response from specific Python resources:");
        System.out.println(urlFilterResponse.assistantMessage());
        printSources(urlFilterResponse.getSearchResults());
        
        // Example 4: Mixed Domain and URL Filtering
        System.out.println("\n=== MIXED FILTERING: Domains + Specific URL Exclusions ===");
        PerplexityChatCompletionResponse mixedFilterResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addUserMessage("Tell me about chess rankings and tournaments.")
                .searchDomainFilter(Arrays.asList(
                    "chess.com",
                    "lichess.org",
                    "wikipedia.org",
                    "-https://en.wikipedia.org/wiki/FIDE_rankings"  // Exclude specific page
                ))
                .maxTokens(1024)
                .returnRelatedQuestions(true)
                .execute();
        
        System.out.println("Response from chess sites (excluding FIDE rankings page):");
        System.out.println(mixedFilterResponse.assistantMessage());
        printSources(mixedFilterResponse.getSearchResults());
        
        // Print related questions if available
        List<String> relatedQuestions = mixedFilterResponse.getRelatedQuestions();
        if (!relatedQuestions.isEmpty()) {
            System.out.println("\n=== RELATED QUESTIONS ===");
            relatedQuestions.forEach(q -> System.out.println("- " + q));
        }
        
        // Example 5: Academic Research Focus
        System.out.println("\n=== ACADEMIC RESEARCH: Journal and Educational Sources ===");
        PerplexityChatCompletionResponse academicResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addUserMessage("What is the current state of artificial intelligence research?")
                .searchDomainFilter(Arrays.asList(
                    "arxiv.org",
                    "nature.com",
                    "science.org",
                    "ieee.org",
                    "acm.org",
                    "mit.edu",
                    "stanford.edu"
                ))
                .maxTokens(1024)
                .execute();
        
        System.out.println("Response from academic sources:");
        System.out.println(academicResponse.assistantMessage());
        printSources(academicResponse.getSearchResults());
    }
    
    private static void printSources(List<SearchResult> searchResults) {
        if (!searchResults.isEmpty()) {
            System.out.println("\nSources used:");
            for (int i = 0; i < searchResults.size(); i++) {
                SearchResult result = searchResults.get(i);
                System.out.println((i + 1) + ". " + result.toDisplayString());
            }
        }
        System.out.println(); // Add spacing
    }
}