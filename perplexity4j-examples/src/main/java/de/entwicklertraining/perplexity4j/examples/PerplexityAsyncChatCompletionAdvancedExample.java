package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.*;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Example demonstrating advanced async polling with timeout and detailed result handling.
 * Shows how to implement robust polling logic with proper error handling and timeouts.
 */
public class PerplexityAsyncChatCompletionAdvancedExample {

    private static final long POLL_INTERVAL_MS = 3000; // 3 seconds
    private static final long TIMEOUT_MS = 300000; // 5 minutes

    public static void main(String[] args) {
        PerplexityClient client = new PerplexityClient();

        try {
            // Create a complex async request
            System.out.println("Creating async research request...");
            PerplexityAsyncChatCompletionResponse asyncResponse = client
                .async()
                .chat()
                .completion()
                .create()
                .model(PerplexityModel.SONAR_DEEP_RESEARCH)
                .addSystemMessage("You are a research assistant. Provide comprehensive, well-sourced answers.")
                .addUserMessage("Analyze the current state of renewable energy adoption globally, including recent policy changes and technological breakthroughs.")
                .temperature(0.1)
                .maxTokens(1000)
                .returnImages(false)
                .returnRelatedQuestions(true)
                .searchAfterDate("01/01/2024")
                .webSearchOptions(options -> options
                    .searchContextSize(de.entwicklertraining.perplexity4j.chat.completion.SearchContextSize.HIGH))
                .execute();

            String jobId = asyncResponse.getId();
            System.out.println("Async job created:");
            System.out.println("- Job ID: " + jobId);
            System.out.println("- Model: " + asyncResponse.getModel());
            System.out.println("- Created at: " + asyncResponse.getCreatedAt());
            System.out.println("- Initial status: " + asyncResponse.getStatus());

            // Implement robust polling with timeout
            PerplexityGetAsyncChatCompletionResponse finalResponse = pollForCompletion(client, jobId, TIMEOUT_MS);

            // Process the results
            if (finalResponse.isCompleted()) {
                handleCompletedJob(finalResponse);
            } else if (finalResponse.isFailed()) {
                handleFailedJob(finalResponse);
            } else {
                System.out.println("Job timed out after " + TimeUnit.MILLISECONDS.toMinutes(TIMEOUT_MS) + " minutes");
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Polls for job completion with timeout.
     */
    private static PerplexityGetAsyncChatCompletionResponse pollForCompletion(
            PerplexityClient client, String jobId, long timeoutMs) {
        
        long startTime = System.currentTimeMillis();
        long endTime = startTime + timeoutMs;
        
        PerplexityGetAsyncChatCompletionResponse response = null;
        
        System.out.println("\nPolling for completion (timeout: " + 
                           TimeUnit.MILLISECONDS.toMinutes(timeoutMs) + " minutes)...");
        
        while (System.currentTimeMillis() < endTime) {
            try {
                response = client.async().chat().completion().get(jobId).execute();
                
                System.out.print(".");
                if (response.getStartedAt() != null && response.getCompletedAt() == null) {
                    long elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000;
                    if (elapsedSeconds % 15 == 0) { // Every 15 seconds show status
                        System.out.println();
                        System.out.println("Status: " + response.getStatus() + 
                                         " (elapsed: " + elapsedSeconds + "s)");
                    }
                }
                
                if (response.isFinished()) {
                    System.out.println(); // New line after dots
                    break;
                }
                
                Thread.sleep(POLL_INTERVAL_MS);
                
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("\nPolling interrupted");
                break;
            } catch (Exception e) {
                System.out.println("\nError during polling: " + e.getMessage());
                break;
            }
        }
        
        return response;
    }

    /**
     * Handles a successfully completed job.
     */
    private static void handleCompletedJob(PerplexityGetAsyncChatCompletionResponse asyncResponse) {
        System.out.println("\n✓ Job completed successfully!");
        
        // Get timing information
        long duration = 0;
        if (asyncResponse.getCompletedAt() != null && asyncResponse.getCreatedAt() > 0) {
            duration = asyncResponse.getCompletedAt() - asyncResponse.getCreatedAt();
            System.out.println("Total processing time: " + duration + " seconds");
        }
        
        // Get the completed response

        PerplexityGetAsyncChatCompletionResponse.CompletedChatResponse completedResponse = asyncResponse.getCompletedResponse();
        if (completedResponse != null) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("RESPONSE");
            System.out.println("=".repeat(60));
            System.out.println(completedResponse.assistantMessage());
            
            // Show search results if available
            List<SearchResult> searchResults = completedResponse.getSearchResults();
            if (!searchResults.isEmpty()) {
                System.out.println("\n" + "-".repeat(40));
                System.out.println("SOURCES (" + searchResults.size() + " found):");
                System.out.println("-".repeat(40));
                
                for (int i = 0; i < Math.min(searchResults.size(), 5); i++) {
                    SearchResult result = searchResults.get(i);
                    System.out.println((i + 1) + ". " + result.title());
                    System.out.println("   " + result.url());
                    if (result.date() != null) {
                        System.out.println("   Date: " + result.date());
                    }
                }
                
                if (searchResults.size() > 5) {
                    System.out.println("   ... and " + (searchResults.size() - 5) + " more sources");
                }
            }
            
            // Show usage information
            System.out.println("\n" + "-".repeat(40));
            System.out.println("USAGE STATISTICS:");
            System.out.println("-".repeat(40));
            System.out.println(completedResponse.getUsageSummary());
        }
    }

    /**
     * Handles a failed job.
     */
    private static void handleFailedJob(PerplexityGetAsyncChatCompletionResponse asyncResponse) {
        System.out.println("\n✗ Job failed!");
        System.out.println("Error message: " + 
                          (asyncResponse.getErrorMessage() != null ? 
                           asyncResponse.getErrorMessage() : "No error message provided"));
        
        if (asyncResponse.getFailedAt() != null && asyncResponse.getCreatedAt() > 0) {
            long duration = asyncResponse.getFailedAt() - asyncResponse.getCreatedAt();
            System.out.println("Failed after: " + duration + " seconds");
        }
    }
}