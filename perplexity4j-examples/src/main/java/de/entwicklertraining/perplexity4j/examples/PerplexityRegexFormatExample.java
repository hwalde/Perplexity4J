package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.*;

/**
 * Example demonstrating regex-based structured outputs.
 * IMPORTANT: Regex format is only supported by the SONAR model.
 * Shows how to extract specific data patterns using regular expressions.
 */
public class PerplexityRegexFormatExample {
    public static void main(String[] args) {
        PerplexityClient client = new PerplexityClient();

        // Example 1: Extract email addresses
        System.out.println("=== EMAIL EXTRACTION EXAMPLE ===");
        
        PerplexityChatCompletionResponse emailResponse = client.chat().completion()
                .model(PerplexityModel.SONAR) // Only SONAR supports regex format!
                .addSystemMessage("You are a data extraction assistant. Return only the requested data pattern, nothing else.")
                .addUserMessage("Find the official investor relations email address for Tesla Inc.")
                .regexFormat(PerplexityRegexFormat.CommonPatterns.EMAIL)
                .maxTokens(100)
                .temperature(0.1) // Low temperature for precise extraction
                .execute();

        System.out.println("Extracted email: " + emailResponse.assistantMessage().trim());

        // Example 2: Extract phone numbers
        System.out.println("\n=== PHONE NUMBER EXTRACTION ===");
        
        PerplexityChatCompletionResponse phoneResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addSystemMessage("Extract only the phone number in the requested format.")
                .addUserMessage("What is the customer service phone number for Apple Inc?")
                .regexFormat(PerplexityRegexFormat.CommonPatterns.PHONE_US)
                .maxTokens(50)
                .temperature(0.1)
                .execute();

        System.out.println("Extracted phone: " + phoneResponse.assistantMessage().trim());

        // Example 3: Extract URLs
        System.out.println("\n=== URL EXTRACTION ===");
        
        PerplexityChatCompletionResponse urlResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addSystemMessage("Return only the primary official website URL.")
                .addUserMessage("What is the official website for the Python programming language?")
                .regexFormat(PerplexityRegexFormat.CommonPatterns.URL)
                .maxTokens(100)
                .temperature(0.1)
                .execute();

        System.out.println("Extracted URL: " + urlResponse.assistantMessage().trim());

        // Example 4: Extract dates
        System.out.println("\n=== DATE EXTRACTION ===");
        
        PerplexityChatCompletionResponse dateResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addSystemMessage("Return only the date in YYYY-MM-DD format.")
                .addUserMessage("When was the first iPhone released? Provide the exact release date.")
                .regexFormat(PerplexityRegexFormat.CommonPatterns.DATE_ISO)
                .maxTokens(50)
                .temperature(0.1)
                .execute();

        System.out.println("Extracted date: " + dateResponse.assistantMessage().trim());

        // Example 5: Custom regex pattern for stock prices
        System.out.println("\n=== CUSTOM REGEX: STOCK PRICE EXTRACTION ===");
        
        String stockPriceRegex = "\\$[0-9]+(?:\\.[0-9]{2})?"; // Pattern like $123.45
        
        PerplexityChatCompletionResponse stockResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addSystemMessage("Return only the current stock price in the format $XXX.XX")
                .addUserMessage("What is the current stock price of Apple Inc (AAPL)?")
                .regexFormat(stockPriceRegex)
                .maxTokens(50)
                .temperature(0.1)
                .execute();

        System.out.println("Extracted stock price: " + stockResponse.assistantMessage().trim());

        // Example 6: Extract IPv4 addresses
        System.out.println("\n=== IP ADDRESS EXTRACTION ===");
        
        PerplexityChatCompletionResponse ipResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addSystemMessage("Return only the IP address in IPv4 format.")
                .addUserMessage("What is the primary public DNS server IP address provided by Google?")
                .regexFormat(PerplexityRegexFormat.CommonPatterns.IPV4)
                .maxTokens(50)
                .temperature(0.1)
                .execute();

        System.out.println("Extracted IP: " + ipResponse.assistantMessage().trim());

        // Example 7: Complex pattern - extracting version numbers
        System.out.println("\n=== VERSION NUMBER EXTRACTION ===");
        
        String versionRegex = "v?[0-9]+\\.[0-9]+(?:\\.[0-9]+)?"; // Pattern like v1.2.3 or 1.2.3
        
        PerplexityChatCompletionResponse versionResponse = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addSystemMessage("Return only the latest version number.")
                .addUserMessage("What is the latest stable version of Node.js?")
                .regexFormat(versionRegex)
                .maxTokens(50)
                .temperature(0.1)
                .execute();

        System.out.println("Extracted version: " + versionResponse.assistantMessage().trim());

        // Usage stats summary
        System.out.println("\n=== USAGE SUMMARY ===");
        System.out.println("Note: Regex format is only supported by the SONAR model");
        System.out.println("Total examples executed: 7");
        System.out.println("Last response tokens: " + versionResponse.getTotalTokens());
        
        // Show available common patterns
        System.out.println("\n=== AVAILABLE COMMON REGEX PATTERNS ===");
        System.out.println("EMAIL: " + PerplexityRegexFormat.CommonPatterns.EMAIL);
        System.out.println("PHONE_US: " + PerplexityRegexFormat.CommonPatterns.PHONE_US);
        System.out.println("URL: " + PerplexityRegexFormat.CommonPatterns.URL);
        System.out.println("DATE_ISO: " + PerplexityRegexFormat.CommonPatterns.DATE_ISO);
        System.out.println("IPV4: " + PerplexityRegexFormat.CommonPatterns.IPV4);
        System.out.println("HEX_COLOR: " + PerplexityRegexFormat.CommonPatterns.HEX_COLOR);
    }
}