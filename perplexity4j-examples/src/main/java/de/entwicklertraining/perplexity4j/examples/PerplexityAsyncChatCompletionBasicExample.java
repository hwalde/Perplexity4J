package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityAsyncChatCompletionResponse;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityGetAsyncChatCompletionResponse;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityModel;

/**
 * Example demonstrating basic async chat completion usage.
 * Shows how to create an async request, poll for completion, and get the result.
 */
public class PerplexityAsyncChatCompletionBasicExample {

    public static void main(String[] args) {
        // Initialize the client
        PerplexityClient client = new PerplexityClient();

        try {
            // Create an async chat completion request
            System.out.println("Creating async chat completion request...");
            PerplexityAsyncChatCompletionResponse asyncResponse = client
                .async()
                .chat()
                .completion()
                .create()
                .model(PerplexityModel.SONAR_DEEP_RESEARCH)
                .addUserMessage("What are the latest developments in quantum computing?")
                .temperature(0.2)
                .maxTokens(500)
                .execute();

            String jobId = asyncResponse.getId();
            System.out.println("Async job created with ID: " + jobId);
            System.out.println("Status: " + asyncResponse.getStatus());

            PerplexityGetAsyncChatCompletionResponse asyncUpdateResponse = null;

            // Poll for completion
            System.out.println("\nPolling for completion...");
            while (asyncUpdateResponse == null || asyncUpdateResponse.isPending()) {
                System.out.println("Status: " + asyncResponse.getStatus() + " - waiting...");
                
                // Wait before polling again
                try {
                    Thread.sleep(2000); // Wait 2 seconds
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
                
                // Get updated status
                asyncUpdateResponse = client
                    .async()
                    .chat()
                    .completion()
                    .get(jobId)
                    .execute();
            }

            // Check final status
            if (asyncUpdateResponse.isCompleted()) {
                System.out.println("\n✓ Job completed successfully!");
                System.out.println("Response: " + asyncUpdateResponse.getAssistantMessage());
                
                // Access usage information
                if (asyncUpdateResponse.getUsageInfo() != null) {
                    System.out.println("\nUsage Information:");
                    System.out.println("- Total tokens: " + asyncUpdateResponse.getUsageInfo().optInt("total_tokens"));
                    System.out.println("- Prompt tokens: " + asyncUpdateResponse.getUsageInfo().optInt("prompt_tokens"));
                    System.out.println("- Completion tokens: " + asyncUpdateResponse.getUsageInfo().optInt("completion_tokens"));
                }
            } else if (asyncUpdateResponse.isFailed()) {
                System.out.println("\n✗ Job failed!");
                System.out.println("Error: " + asyncUpdateResponse.getErrorMessage());
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}