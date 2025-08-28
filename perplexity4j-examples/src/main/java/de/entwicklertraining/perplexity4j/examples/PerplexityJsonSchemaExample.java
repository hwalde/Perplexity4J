package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.*;

/**
 * Example demonstrating structured JSON outputs using JSON Schema.
 * Shows how to extract financial data in a structured format.
 */
public class PerplexityJsonSchemaExample {
    public static void main(String[] args) {
        PerplexityClient client = new PerplexityClient();

        // Define a JSON schema for financial metrics
        PerplexityJsonSchema financialSchema = PerplexityJsonSchema.objectSchema()
            .property("company", PerplexityJsonSchema.stringSchema("Company name"), true)
            .property("quarter", PerplexityJsonSchema.stringSchema("Reporting quarter"), true)
            .property("revenue", PerplexityJsonSchema.numberSchema("Revenue in billions USD"), true)
            .property("net_income", PerplexityJsonSchema.numberSchema("Net income in billions USD"), true)
            .property("eps", PerplexityJsonSchema.numberSchema("Earnings per share"), true)
            .property("revenue_growth_yoy", PerplexityJsonSchema.numberSchema("Year-over-year revenue growth percentage"), false)
            .property("key_highlights", PerplexityJsonSchema.arraySchema(
                PerplexityJsonSchema.stringSchema("A key highlight from the earnings report")
            ), false)
            .additionalProperties(false);

        System.out.println("=== JSON Schema Financial Analysis ===");
        System.out.println("Requesting structured financial data...\n");

        // Make request with JSON schema
        PerplexityChatCompletionResponse response = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("You are a financial analyst. Extract key financial metrics and format them according to the provided schema.")
                .addUserMessage("Analyze Apple Inc's latest quarterly earnings report. Extract revenue, net income, EPS, and key highlights.")
                .jsonSchema(financialSchema)
                .maxTokens(1000)
                .temperature(0.2) // Low temperature for factual accuracy
                .execute();

        // The response should be valid JSON matching our schema
        String structuredData = response.assistantMessage();
        System.out.println("=== STRUCTURED JSON RESPONSE ===");
        System.out.println(structuredData);

        // Parse and display formatted results
        try {
            org.json.JSONObject jsonData = new org.json.JSONObject(structuredData);
            System.out.println("\n=== FORMATTED RESULTS ===");
            System.out.println("Company: " + jsonData.optString("company"));
            System.out.println("Quarter: " + jsonData.optString("quarter"));
            System.out.println("Revenue: $" + jsonData.optDouble("revenue") + "B");
            System.out.println("Net Income: $" + jsonData.optDouble("net_income") + "B");
            System.out.println("EPS: $" + jsonData.optDouble("eps"));
            
            if (jsonData.has("revenue_growth_yoy")) {
                System.out.println("Revenue Growth YoY: " + jsonData.optDouble("revenue_growth_yoy") + "%");
            }
            
            if (jsonData.has("key_highlights")) {
                System.out.println("\nKey Highlights:");
                org.json.JSONArray highlights = jsonData.getJSONArray("key_highlights");
                for (int i = 0; i < highlights.length(); i++) {
                    System.out.println("- " + highlights.getString(i));
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error parsing JSON response: " + e.getMessage());
        }

        System.out.println("\n=== USAGE STATS ===");
        System.out.println("Total tokens: " + response.getTotalTokens());

        // Example 2: Product comparison schema
        System.out.println("\n" + "=".repeat(50));
        System.out.println("=== PRODUCT COMPARISON EXAMPLE ===");
        
        PerplexityJsonSchema comparisonSchema = PerplexityJsonSchema.objectSchema()
            .property("products", PerplexityJsonSchema.arraySchema(
                PerplexityJsonSchema.objectSchema()
                    .property("name", PerplexityJsonSchema.stringSchema("Product name"), true)
                    .property("price", PerplexityJsonSchema.numberSchema("Price in USD"), true)
                    .property("rating", PerplexityJsonSchema.numberSchema("Rating out of 5"), false)
                    .property("pros", PerplexityJsonSchema.arraySchema(
                        PerplexityJsonSchema.stringSchema("A positive aspect")
                    ), false)
                    .property("cons", PerplexityJsonSchema.arraySchema(
                        PerplexityJsonSchema.stringSchema("A negative aspect")
                    ), false)
                    .additionalProperties(false)
            ), true)
            .property("recommendation", PerplexityJsonSchema.stringSchema("Which product is recommended and why"), true)
            .additionalProperties(false);

        PerplexityChatCompletionResponse comparisonResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .addSystemMessage("You are a tech product reviewer. Compare products and provide structured analysis.")
                .addUserMessage("Compare the top 3 wireless earbuds under $200. Include prices, ratings, pros, cons, and your recommendation.")
                .jsonSchema(comparisonSchema)
                .maxTokens(1500)
                .temperature(0.3)
                .execute();

        System.out.println("=== PRODUCT COMPARISON JSON ===");
        System.out.println(comparisonResponse.assistantMessage());
    }
}