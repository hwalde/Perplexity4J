package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.*;

import java.util.List;

/**
 * Example demonstrating date-based search filters for temporal queries.
 * Shows how to filter search results by publication dates and last updated dates.
 */
public class PerplexityDateFiltersExample {
    public static void main(String[] args) {
        PerplexityClient client = new PerplexityClient();

        // Example 1: Recent news filter
        System.out.println("=== RECENT NEWS (Last 30 Days) ===");
        
        PerplexityChatCompletionResponse recentNewsResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("You are a news analyst focused on recent developments.")
                .addUserMessage("What are the latest developments in artificial intelligence regulation?")
                .searchAfterDate(PerplexityDateValidator.CommonDates.daysAgo(30))
                .webSearchOptions(WebSearchOptions.Presets.RESEARCH)
                .maxTokens(1500)
                .temperature(0.3)
                .execute();

        System.out.println("Recent AI regulation news (last 30 days):");
        System.out.println(recentNewsResponse.assistantMessage());
        
        List<SearchResult> recentSources = recentNewsResponse.getSearchResults();
        System.out.println("\nRecent sources (" + recentSources.size() + "):");
        recentSources.forEach(source -> 
            System.out.println("- " + source.toDisplayString()));

        // Example 2: Historical analysis
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== HISTORICAL ANALYSIS (2020-2022) ===");
        
        PerplexityChatCompletionResponse historicalResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("Analyze historical trends and developments.")
                .addUserMessage("How did remote work policies evolve during the pandemic? Focus on corporate policy changes.")
                .searchAfterDate("01/01/2020")
                .searchBeforeDate("12/31/2022") 
                .maxTokens(2000)
                .temperature(0.2)
                .execute();

        System.out.println("Remote work evolution 2020-2022:");
        System.out.println(historicalResponse.assistantMessage());

        // Example 3: Quarterly financial analysis
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== Q4 2024 EARNINGS ANALYSIS ===");
        
        PerplexityChatCompletionResponse earningsResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("You are a financial analyst focused on recent earnings reports.")
                .addUserMessage("Analyze the Q4 2024 earnings reports from major tech companies (Apple, Google, Microsoft, Amazon). Compare performance and highlight key trends.")
                .searchAfterDate("10/01/2024") // Q4 2024 start
                .searchBeforeDate("02/15/2025") // Allow for late reports
                .maxTokens(2500)
                .temperature(0.2)
                .execute();

        System.out.println("Q4 2024 tech earnings analysis:");
        System.out.println(earningsResponse.assistantMessage());

        // Example 4: Technology evolution timeline
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== TECHNOLOGY EVOLUTION: PAST VS PRESENT ===");
        
        // Past developments (2020-2022)
        PerplexityChatCompletionResponse pastResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("Focus on historical developments and early implementations.")
                .addUserMessage("What were the key developments in electric vehicle technology and market adoption?")
                .searchAfterDate("01/01/2020")
                .searchBeforeDate("12/31/2022")
                .maxTokens(1200)
                .temperature(0.3)
                .execute();

        // Recent developments (2023-2024)
        PerplexityChatCompletionResponse currentResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("Focus on current trends and latest developments.")
                .addUserMessage("What were the key developments in electric vehicle technology and market adoption?")
                .searchAfterDate("01/01/2023")
                .maxTokens(1200)
                .temperature(0.3)
                .execute();

        System.out.println("EV DEVELOPMENTS 2020-2022:");
        System.out.println(pastResponse.assistantMessage());
        
        System.out.println("\nEV DEVELOPMENTS 2023-2024:");
        System.out.println(currentResponse.assistantMessage());

        // Example 5: Last updated filter for dynamic content
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== RECENTLY UPDATED CONTENT ONLY ===");
        
        PerplexityChatCompletionResponse updatedContentResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("Focus on the most current and recently updated information.")
                .addUserMessage("What are the current cryptocurrency prices and market trends? Include Bitcoin, Ethereum, and major altcoins.")
                .lastUpdatedAfter(PerplexityDateValidator.CommonDates.daysAgo(7)) // Only content updated in last week
                .maxTokens(1500)
                .temperature(0.2)
                .execute();

        System.out.println("Recently updated crypto market information:");
        System.out.println(updatedContentResponse.assistantMessage());

        // Example 6: Seasonal analysis with multiple date ranges
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== SEASONAL BUSINESS TRENDS ANALYSIS ===");
        
        // Q4 analysis (holiday season)
        PerplexityChatCompletionResponse holidayResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("Analyze seasonal business trends and consumer behavior.")
                .addUserMessage("What were the e-commerce trends and consumer spending patterns during the holiday shopping season?")
                .searchAfterDate("11/01/2024") // Start of holiday season
                .searchBeforeDate("01/15/2025") // Include post-holiday analysis
                .maxTokens(1800)
                .temperature(0.3)
                .execute();

        System.out.println("Holiday season e-commerce trends:");
        System.out.println(holidayResponse.assistantMessage());

        // Example 7: Date validation and formatting demonstration
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== DATE FORMAT FLEXIBILITY DEMO ===");
        
        try {
            // Show different input formats that get normalized
            String[] inputDates = {
                "2024-01-15",      // ISO format
                "01/15/2024",      // US format
                "15.01.2024",      // European format
                "01-15-2024"       // Alternative format
            };
            
            System.out.println("Date format conversion examples:");
            for (String inputDate : inputDates) {
                String normalized = PerplexityDateValidator.validateAndFormat(inputDate);
                System.out.println(inputDate + " → " + normalized);
            }
            
            // Use one of these for an actual query
            PerplexityChatCompletionResponse flexibleDateResponse = client.chat().completion()
                    .model(PerplexityModel.SONAR)
                    .addSystemMessage("Provide a brief summary of developments.")
                    .addUserMessage("What happened in the tech industry?")
                    .searchAfterDate("2024-01-01") // ISO format
                    .searchBeforeDate("15.01.2024") // European format - will be auto-converted
                    .maxTokens(800)
                    .temperature(0.3)
                    .execute();

            System.out.println("\nQuery with mixed date formats:");
            System.out.println(flexibleDateResponse.assistantMessage());
            
        } catch (Exception e) {
            System.err.println("Date validation error: " + e.getMessage());
        }

        // Usage summary
        System.out.println("\n=== TOKEN USAGE COMPARISON ===");
        System.out.println("Recent news (30 days): " + recentNewsResponse.getTotalTokens() + " tokens");
        System.out.println("Historical analysis (2 years): " + historicalResponse.getTotalTokens() + " tokens");
        System.out.println("Q4 earnings: " + earningsResponse.getTotalTokens() + " tokens");
        System.out.println("Updated content (7 days): " + updatedContentResponse.getTotalTokens() + " tokens");

        System.out.println("\n=== DATE FILTER BEST PRACTICES ===");
        System.out.println("1. Use searchAfterDate() for recent developments and trends");
        System.out.println("2. Use searchBeforeDate() for historical analysis");
        System.out.println("3. Combine both for specific time period analysis");
        System.out.println("4. Use lastUpdatedAfter() for dynamic content (prices, stats)");
        System.out.println("5. Support multiple date formats - library auto-converts to MM/DD/YYYY");
        System.out.println("6. Use CommonDates utility for relative dates (daysAgo, weeksAgo, etc.)");
        System.out.println("7. Consider seasonal patterns for business and market analysis");
    }
}