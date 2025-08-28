package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityChatCompletionResponse;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityModel;

/**
 * Example showing how to maintain a conversation context with Perplexity.
 * Demonstrates multi-turn conversations by including previous messages.
 */
public class PerplexityConversationExample {
    public static void main(String[] args) {
        // Create a client - reads API key from environment variable PERPLEXITY_API_KEY
        PerplexityClient client = new PerplexityClient();
        
        // First turn of conversation
        System.out.println("=== Turn 1 ===");
        PerplexityChatCompletionResponse response1 = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addSystemMessage("You are a helpful travel assistant with up-to-date information.")
                .addUserMessage("I'm planning a trip to Japan. What are the must-visit places in Tokyo?")
                .maxTokens(1024)
                .execute();
        
        System.out.println("User: I'm planning a trip to Japan. What are the must-visit places in Tokyo?");
        System.out.println("Assistant: " + response1.assistantMessage());
        
        // Second turn - include context from first turn
        System.out.println("\n=== Turn 2 ===");
        PerplexityChatCompletionResponse response2 = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addSystemMessage("You are a helpful travel assistant with up-to-date information.")
                .addUserMessage("I'm planning a trip to Japan. What are the must-visit places in Tokyo?")
                .addAssistantMessage(response1.assistantMessage())
                .addUserMessage("What about food? Where should I eat?")
                .maxTokens(1024)
                .execute();
        
        System.out.println("User: What about food? Where should I eat?");
        System.out.println("Assistant: " + response2.assistantMessage());
        
        // Third turn - include full context
        System.out.println("\n=== Turn 3 ===");
        PerplexityChatCompletionResponse response3 = client.chat().completion()
                .model(PerplexityModel.SONAR)
                .addSystemMessage("You are a helpful travel assistant with up-to-date information.")
                .addUserMessage("I'm planning a trip to Japan. What are the must-visit places in Tokyo?")
                .addAssistantMessage(response1.assistantMessage())
                .addUserMessage("What about food? Where should I eat?")
                .addAssistantMessage(response2.assistantMessage())
                .addUserMessage("How much should I budget for a week?")
                .searchRecencyFilter("month")  // Get recent budget information
                .maxTokens(1024)
                .execute();
        
        System.out.println("User: How much should I budget for a week?");
        System.out.println("Assistant: " + response3.assistantMessage());
    }
}