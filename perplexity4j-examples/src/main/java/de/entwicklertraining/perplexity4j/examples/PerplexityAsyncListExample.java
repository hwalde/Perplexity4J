package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.api.base.ApiClientSettings;
import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityAsyncChatCompletionSummary;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityAsyncChatCompletionsListResponse;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityAsyncStatus;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Example demonstrating how to list and manage async chat completion requests.
 * Shows pagination, filtering by status, and monitoring multiple jobs.
 */
public class PerplexityAsyncListExample {

    public static void main(String[] args) {
        PerplexityClient client = new PerplexityClient();

        try {
            // List async requests with different approaches
            System.out.println("=".repeat(60));
            System.out.println("PERPLEXITY ASYNC JOB MANAGER");
            System.out.println("=".repeat(60));

            // 1. Get all requests (first page)
            listAllRequests(client);

            // 2. Show status summary
            showStatusSummary(client);

            // 3. Monitor pending jobs
            monitorPendingJobs(client);

            // 4. Show completed jobs
            showCompletedJobs(client);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Lists all async requests with pagination.
     */
    private static void listAllRequests(PerplexityClient client) {
        System.out.println("\n📋 ALL ASYNC REQUESTS");
        System.out.println("-".repeat(40));

        try {
            PerplexityAsyncChatCompletionsListResponse response = client
                .async()
                .chat()
                .completion()
                .list()
                .limit(20)
                .execute();

            List<PerplexityAsyncChatCompletionSummary> requests = response.getRequests();
            
            if (requests.isEmpty()) {
                System.out.println("No async requests found.");
                return;
            }

            // Display table header
            System.out.printf("%-20s %-15s %-12s %-20s %-10s%n", 
                            "Job ID", "Model", "Status", "Created", "Duration");
            System.out.println("-".repeat(85));

            for (PerplexityAsyncChatCompletionSummary request : requests) {
                String jobId = request.getId().length() > 18 ? 
                              request.getId().substring(0, 15) + "..." : request.getId();
                String created = formatTimestamp(request.getCreatedAt());
                String duration = formatDuration(request);

                System.out.printf("%-20s %-15s %-12s %-20s %-10s%n",
                                jobId,
                                request.getModel(),
                                request.getStatus(),
                                created,
                                duration);
            }

            // Show pagination info
            if (response.hasNextPage()) {
                System.out.println("\n(More pages available - use next_token for pagination)");
            }

            System.out.println("\nTotal on this page: " + requests.size());

        } catch (Exception e) {
            System.out.println("Error listing requests: " + e.getMessage());
        }
    }

    /**
     * Shows a summary of request statuses.
     */
    private static void showStatusSummary(PerplexityClient client) {
        System.out.println("\n📊 STATUS SUMMARY");
        System.out.println("-".repeat(40));

        try {
            PerplexityAsyncChatCompletionsListResponse response = client
                .async()
                .chat()
                .completion()
                .list()
                .limit(100) // Get more to have better statistics
                .execute();

            System.out.println(response.getStatusSummary());

            // Show breakdown by status
            List<PerplexityAsyncChatCompletionSummary> pending = response.getPendingRequests();
            List<PerplexityAsyncChatCompletionSummary> completed = response.getCompletedRequests();
            List<PerplexityAsyncChatCompletionSummary> failed = response.getFailedRequests();

            if (!pending.isEmpty()) {
                System.out.println("\n🟡 Pending jobs (" + pending.size() + "):");
                for (PerplexityAsyncChatCompletionSummary job : pending.subList(0, Math.min(3, pending.size()))) {
                    System.out.println("  - " + job.getId() + " (" + job.getStatus() + ")");
                }
                if (pending.size() > 3) {
                    System.out.println("  ... and " + (pending.size() - 3) + " more");
                }
            }

            if (!completed.isEmpty()) {
                System.out.println("\n✅ Recently completed jobs (" + completed.size() + "):");
                for (PerplexityAsyncChatCompletionSummary job : completed.subList(0, Math.min(3, completed.size()))) {
                    System.out.println("  - " + job.getId() + " (" + formatDuration(job) + ")");
                }
            }

            if (!failed.isEmpty()) {
                System.out.println("\n❌ Failed jobs (" + failed.size() + "):");
                for (PerplexityAsyncChatCompletionSummary job : failed) {
                    System.out.println("  - " + job.getId());
                }
            }

        } catch (Exception e) {
            System.out.println("Error getting status summary: " + e.getMessage());
        }
    }

    /**
     * Monitors pending jobs and shows their progress.
     */
    private static void monitorPendingJobs(PerplexityClient client) {
        System.out.println("\n⏳ MONITORING PENDING JOBS");
        System.out.println("-".repeat(40));

        try {
            PerplexityAsyncChatCompletionsListResponse response = client
                .async()
                .chat()
                .completion()
                .list()
                .execute();

            List<PerplexityAsyncChatCompletionSummary> pending = response.getPendingRequests();

            if (pending.isEmpty()) {
                System.out.println("No pending jobs to monitor.");
                return;
            }

            System.out.println("Found " + pending.size() + " pending job(s):");
            
            for (PerplexityAsyncChatCompletionSummary job : pending) {
                System.out.println("\n📋 Job: " + job.getId());
                System.out.println("   Model: " + job.getModel());
                System.out.println("   Status: " + job.getStatus());
                System.out.println("   Created: " + formatTimestamp(job.getCreatedAt()));
                
                if (job.getStartedAt() != null) {
                    System.out.println("   Started: " + formatTimestamp(job.getStartedAt()));
                    long runtimeSeconds = (System.currentTimeMillis() / 1000) - job.getStartedAt();
                    System.out.println("   Running for: " + runtimeSeconds + " seconds");
                }
                
                // Estimate based on job age
                long ageSeconds = (System.currentTimeMillis() / 1000) - job.getCreatedAt();
                if (ageSeconds > 300) { // 5 minutes
                    System.out.println("   ⚠️  Job is taking longer than usual");
                }
            }

        } catch (Exception e) {
            System.out.println("Error monitoring pending jobs: " + e.getMessage());
        }
    }

    /**
     * Shows details of recently completed jobs.
     */
    private static void showCompletedJobs(PerplexityClient client) {
        System.out.println("\n✅ RECENTLY COMPLETED JOBS");
        System.out.println("-".repeat(40));

        try {
            PerplexityAsyncChatCompletionsListResponse response = client
                .async()
                .chat()
                .completion()
                .list()
                .limit(50)
                .execute();

            List<PerplexityAsyncChatCompletionSummary> completed = response.getCompletedRequests();

            if (completed.isEmpty()) {
                System.out.println("No completed jobs found.");
                return;
            }

            // Show top 5 most recent completed jobs
            int showCount = Math.min(5, completed.size());
            System.out.println("Showing " + showCount + " most recent completed jobs:");

            for (int i = 0; i < showCount; i++) {
                PerplexityAsyncChatCompletionSummary job = completed.get(i);
                System.out.println("\n" + (i + 1) + ". Job: " + job.getId());
                System.out.println("   Model: " + job.getModel());
                System.out.println("   Completed: " + formatTimestamp(job.getCompletedAt()));
                System.out.println("   Duration: " + formatDuration(job));
                
                // Performance indicator
                long durationMs = job.getDurationMs();
                if (durationMs > 0) {
                    if (durationMs < 30000) { // 30 seconds
                        System.out.println("   🚀 Fast completion");
                    } else if (durationMs < 120000) { // 2 minutes
                        System.out.println("   ⏱️  Normal completion time");
                    } else {
                        System.out.println("   🐌 Slow completion");
                    }
                }
            }

            if (completed.size() > showCount) {
                System.out.println("\n... and " + (completed.size() - showCount) + " more completed jobs");
            }

        } catch (Exception e) {
            System.out.println("Error showing completed jobs: " + e.getMessage());
        }
    }

    /**
     * Formats a Unix timestamp to readable date.
     */
    private static String formatTimestamp(Long timestamp) {
        if (timestamp == null || timestamp <= 0) {
            return "N/A";
        }
        
        return Instant.ofEpochSecond(timestamp)
                      .atZone(ZoneId.systemDefault())
                      .format(DateTimeFormatter.ofPattern("MM/dd HH:mm:ss"));
    }

    /**
     * Formats job duration in a human-readable way.
     */
    private static String formatDuration(PerplexityAsyncChatCompletionSummary job) {
        long durationMs = job.getDurationMs();
        if (durationMs <= 0) {
            if (job.isPending()) {
                return "Running...";
            } else {
                return "N/A";
            }
        }
        
        long seconds = durationMs / 1000;
        if (seconds < 60) {
            return seconds + "s";
        } else {
            long minutes = seconds / 60;
            long remainingSeconds = seconds % 60;
            return minutes + "m " + remainingSeconds + "s";
        }
    }
}