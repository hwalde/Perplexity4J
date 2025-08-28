package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.*;

/**
 * Example demonstrating reasoning models and deep research capabilities.
 * Shows how to use SONAR_REASONING, SONAR_REASONING_PRO, and SONAR_DEEP_RESEARCH models
 * to get detailed analysis with reasoning tokens.
 */
public class PerplexityReasoningModelExample {
    public static void main(String[] args) {
        PerplexityClient client = new PerplexityClient();

        // Example 1: Basic reasoning model
        System.out.println("=== BASIC REASONING MODEL EXAMPLE ===");
        
        PerplexityChatCompletionResponse reasoningResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_REASONING)
                .addSystemMessage("You are an analytical assistant. Show your reasoning process clearly.")
                .addUserMessage("Should I invest in renewable energy stocks right now? Consider market trends, policy changes, and technological developments.")
                .maxTokens(2000)
                .temperature(0.3)
                .execute();

        System.out.println("=== FULL RESPONSE (with <think> tags) ===");
        System.out.println(reasoningResponse.assistantMessage());
        
        // Extract reasoning and final answer separately
        if (reasoningResponse.isReasoningResponse()) {
            String reasoning = reasoningResponse.extractReasoningContent();
            String finalAnswer = reasoningResponse.extractStructuredContent();
            
            System.out.println("\n=== EXTRACTED REASONING PROCESS ===");
            System.out.println(reasoning);
            
            System.out.println("\n=== FINAL ANSWER ===");
            System.out.println(finalAnswer);
            
            System.out.println("\n=== REASONING TOKENS USED ===");
            System.out.println("Reasoning tokens: " + reasoningResponse.getReasoningTokens());
        }

        // Example 2: Deep research with different effort levels
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== DEEP RESEARCH MODEL WITH EFFORT LEVELS ===");
        
        // Low effort - faster, simpler
        System.out.println("\n--- LOW EFFORT RESEARCH ---");
        PerplexityChatCompletionResponse lowEffortResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_DEEP_RESEARCH)
                .reasoningEffort(ReasoningEffort.LOW)
                .addSystemMessage("Provide a concise analysis based on recent data.")
                .addUserMessage("What are the main factors driving inflation in 2024?")
                .maxTokens(1000)
                .temperature(0.2)
                .execute();

        System.out.println("Low effort response:");
        System.out.println(lowEffortResponse.assistantMessage());
        System.out.println("Tokens used: " + lowEffortResponse.getTotalTokens());

        // High effort - comprehensive analysis
        System.out.println("\n--- HIGH EFFORT RESEARCH ---");
        PerplexityChatCompletionResponse highEffortResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_DEEP_RESEARCH)
                .reasoningEffort(ReasoningEffort.HIGH)
                .addSystemMessage("Provide a comprehensive, detailed analysis with multiple perspectives.")
                .addUserMessage("What are the main factors driving inflation in 2024?")
                .maxTokens(3000)
                .temperature(0.2)
                .execute();

        System.out.println("High effort response:");
        System.out.println(highEffortResponse.assistantMessage());
        System.out.println("Tokens used: " + highEffortResponse.getTotalTokens());

        // Example 3: Reasoning with structured output
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== REASONING + STRUCTURED JSON OUTPUT ===");
        
        // Define schema for investment analysis
        PerplexityJsonSchema analysisSchema = PerplexityJsonSchema.objectSchema()
            .property("investment_recommendation", PerplexityJsonSchema.enumSchema(
                "Investment recommendation", "BUY", "HOLD", "SELL"), true)
            .property("confidence_score", PerplexityJsonSchema.numberSchema(
                "Confidence level from 1-10"), true)
            .property("key_factors", PerplexityJsonSchema.arraySchema(
                PerplexityJsonSchema.stringSchema("A key factor in the analysis")), true)
            .property("risks", PerplexityJsonSchema.arraySchema(
                PerplexityJsonSchema.stringSchema("A potential risk")), true)
            .property("time_horizon", PerplexityJsonSchema.enumSchema(
                "Recommended time horizon", "SHORT_TERM", "MEDIUM_TERM", "LONG_TERM"), true)
            .additionalProperties(false);

        PerplexityChatCompletionResponse structuredReasoningResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_REASONING_PRO)
                .addSystemMessage("You are a professional financial analyst. Provide thorough reasoning and structured recommendations.")
                .addUserMessage("Analyze Tesla stock (TSLA) for investment. Consider recent earnings, market position, competition, and future prospects.")
                .jsonSchema(analysisSchema)
                .maxTokens(2500)
                .temperature(0.3)
                .execute();

        System.out.println("=== REASONING + STRUCTURED ANALYSIS ===");
        
        if (structuredReasoningResponse.isReasoningResponse()) {
            System.out.println("REASONING PROCESS:");
            System.out.println(structuredReasoningResponse.extractReasoningContent());
            
            System.out.println("\nSTRUCTURED RECOMMENDATION (JSON):");
            String structuredData = structuredReasoningResponse.extractStructuredContent();
            System.out.println(structuredData);
            
            // Parse and format the JSON
            try {
                org.json.JSONObject analysis = new org.json.JSONObject(structuredData);
                System.out.println("\n=== FORMATTED ANALYSIS ===");
                System.out.println("Recommendation: " + analysis.getString("investment_recommendation"));
                System.out.println("Confidence: " + analysis.getInt("confidence_score") + "/10");
                System.out.println("Time Horizon: " + analysis.getString("time_horizon"));
                
                System.out.println("\nKey Factors:");
                org.json.JSONArray factors = analysis.getJSONArray("key_factors");
                for (int i = 0; i < factors.length(); i++) {
                    System.out.println("- " + factors.getString(i));
                }
                
                System.out.println("\nRisks:");
                org.json.JSONArray risks = analysis.getJSONArray("risks");
                for (int i = 0; i < risks.length(); i++) {
                    System.out.println("- " + risks.getString(i));
                }
                
            } catch (Exception e) {
                System.err.println("Error parsing structured analysis: " + e.getMessage());
            }
        } else {
            System.out.println("Response without reasoning tags:");
            System.out.println(structuredReasoningResponse.assistantMessage());
        }

        // Example 4: Complex reasoning task
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== COMPLEX MULTI-STEP REASONING ===");
        
        PerplexityChatCompletionResponse complexResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_REASONING_PRO)
                .addSystemMessage("You are an expert consultant. Break down complex problems systematically.")
                .addUserMessage("A startup wants to expand from the US to Europe. They have $2M budget, 50 employees, and sell B2B SaaS. What should be their expansion strategy? Consider legal, financial, operational, and market factors.")
                .maxTokens(3000)
                .temperature(0.4)
                .execute();

        System.out.println("=== COMPLEX EXPANSION STRATEGY ANALYSIS ===");
        if (complexResponse.isReasoningResponse()) {
            System.out.println("DETAILED REASONING:");
            System.out.println(complexResponse.extractReasoningContent());
            
            System.out.println("\n" + "-".repeat(40));
            System.out.println("FINAL STRATEGY RECOMMENDATION:");
            System.out.println(complexResponse.extractStructuredContent());
        } else {
            System.out.println(complexResponse.assistantMessage());
        }

        // Token usage summary
        System.out.println("\n=== USAGE COMPARISON ===");
        System.out.println("Low effort tokens: " + lowEffortResponse.getTotalTokens() + 
                          " (reasoning: " + lowEffortResponse.getReasoningTokens() + ")");
        System.out.println("High effort tokens: " + highEffortResponse.getTotalTokens() + 
                          " (reasoning: " + highEffortResponse.getReasoningTokens() + ")");
        System.out.println("Complex reasoning tokens: " + complexResponse.getTotalTokens() + 
                          " (reasoning: " + complexResponse.getReasoningTokens() + ")");
        
        System.out.println("\n=== KEY TAKEAWAYS ===");
        System.out.println("1. Reasoning models show their 'thinking' process in <think> tags");
        System.out.println("2. Deep research models support LOW/MEDIUM/HIGH reasoning effort");
        System.out.println("3. Higher effort = more thorough analysis but more token usage");
        System.out.println("4. Reasoning models can be combined with structured outputs");
        System.out.println("5. Use extractReasoningContent() and extractStructuredContent() to separate parts");
    }
}