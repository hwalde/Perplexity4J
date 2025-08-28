package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityModel;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * Example demonstrating streaming responses from the Perplexity API.
 * This example shows how to process real-time responses as they are generated.
 * 
 * WARNING: This is a demonstration example only and NOT production-ready.
 * The base API library does not currently support streaming natively, so this
 * example uses raw HTTP connections to demonstrate the streaming concept.
 * 
 * Production considerations:
 * - Lacks comprehensive error handling and connection management
 * - No retry logic or exponential backoff
 * - Missing proper resource cleanup in error scenarios
 * - No connection pooling or timeout configuration
 * - Does not handle all edge cases of Server-Sent Events parsing
 * 
 * For production use, consider implementing proper streaming support in the
 * base API library or using a dedicated HTTP streaming client.
 */
public class PerplexityStreamingExample {

    public static void main(String[] args) {
        // Initialize the Perplexity client
        PerplexityClient client = new PerplexityClient();

        try {
            // Example 1: Basic streaming
            System.out.println("=== Basic Streaming Example ===");
            streamBasicExample(client);

            System.out.println("\n\n=== Streaming with Metadata Collection ===");
            // Example 2: Streaming with metadata collection
            streamWithMetadata(client);

        } catch (Exception e) {
            System.err.println("Error during streaming: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Basic streaming example that prints content as it arrives.
     */
    private static void streamBasicExample(PerplexityClient client) throws IOException {
        // Build the streaming request
        var request = client.chat()
                .completion()
                .model(PerplexityModel.SONAR)
                .addUserMessage("What are the latest developments in AI research?")
                .stream(true)
                .build();

        // Create HTTP connection for streaming
        URL url = new URL(client.getBaseUrl() + request.getRelativeUrl());
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod(request.getHttpMethod());
        client.getSettings().getBearerAuthenticationKey().ifPresent(key -> connection.setRequestProperty("Authorization", "Bearer " + key));
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("Accept", "text/event-stream");
        connection.setDoOutput(true);

        // Send the request body
        try (var outputStream = connection.getOutputStream()) {
            outputStream.write(request.getBody().getBytes());
        }

        // Process streaming response
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("data: ")) {
                    String data = line.substring(6).trim();
                    if ("[DONE]".equals(data)) {
                        break;
                    }
                    try {
                        JSONObject chunk = new JSONObject(data);
                        if (chunk.has("choices")) {
                            JSONObject choice = chunk.getJSONArray("choices").getJSONObject(0);
                            if (choice.has("delta")) {
                                JSONObject delta = choice.getJSONObject("delta");
                                if (delta.has("content")) {
                                    String content = delta.getString("content");
                                    System.out.print(content);
                                }
                            }
                        }
                    } catch (Exception e) {
                        // Skip malformed JSON chunks
                        continue;
                    }
                }
            }
        }
    }

    /**
     * Advanced streaming example that collects content and metadata.
     */
    private static void streamWithMetadata(PerplexityClient client) throws IOException {
        // Build the streaming request
        var request = client.chat()
                .completion()
                .model(PerplexityModel.SONAR_PRO)
                .addUserMessage("Compare renewable energy technologies")
                .stream(true)
                .build();

        // Create HTTP connection for streaming
        URL url = new URL(client.getBaseUrl() + request.getRelativeUrl());
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod(request.getHttpMethod());
        client.getSettings().getBearerAuthenticationKey().ifPresent(key -> connection.setRequestProperty("Authorization", "Bearer " + key));
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("Accept", "text/event-stream");
        connection.setDoOutput(true);

        // Send the request body
        try (var outputStream = connection.getOutputStream()) {
            outputStream.write(request.getBody().getBytes());
        }

        // Variables to collect response data
        StringBuilder fullContent = new StringBuilder();
        List<JSONObject> searchResults = new ArrayList<>();
        JSONObject usageInfo = null;

        // Process streaming response
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("data: ")) {
                    String data = line.substring(6).trim();
                    if ("[DONE]".equals(data)) {
                        break;
                    }
                    try {
                        JSONObject chunk = new JSONObject(data);
                        
                        // Process content chunks
                        if (chunk.has("choices")) {
                            JSONObject choice = chunk.getJSONArray("choices").getJSONObject(0);
                            if (choice.has("delta") && choice.getJSONObject("delta").has("content")) {
                                String content = choice.getJSONObject("delta").getString("content");
                                fullContent.append(content);
                                System.out.print(content);
                            }

                            // Check for completion
                            if (choice.has("finish_reason") && choice.get("finish_reason") != null) {
                                System.out.println("\n\nFinish reason: " + choice.getString("finish_reason"));
                            }
                        }

                        // Collect metadata (arrives in final chunks)
                        if (chunk.has("search_results")) {
                            var searchResultsArray = chunk.getJSONArray("search_results");
                            for (int i = 0; i < searchResultsArray.length(); i++) {
                                searchResults.add(searchResultsArray.getJSONObject(i));
                            }
                        }

                        if (chunk.has("usage")) {
                            usageInfo = chunk.getJSONObject("usage");
                        }

                    } catch (Exception e) {
                        // Skip malformed JSON chunks
                        continue;
                    }
                }
            }
        }

        // Display collected metadata
        System.out.println("\n=== Response Metadata ===");
        System.out.println("Full content length: " + fullContent.length() + " characters");
        
        if (!searchResults.isEmpty()) {
            System.out.println("Search Results (" + searchResults.size() + " results):");
            for (int i = 0; i < searchResults.size(); i++) {
                JSONObject result = searchResults.get(i);
                System.out.println("  " + (i + 1) + ". " + result.optString("title", "No title"));
                System.out.println("     URL: " + result.optString("url", "No URL"));
            }
        }

        if (usageInfo != null) {
            System.out.println("Usage Information:");
            System.out.println("  Prompt tokens: " + usageInfo.optInt("prompt_tokens", 0));
            System.out.println("  Completion tokens: " + usageInfo.optInt("completion_tokens", 0));
            System.out.println("  Total tokens: " + usageInfo.optInt("total_tokens", 0));
        }
    }

    /**
     * Error handling example with retry logic.
     */
    public static void streamWithErrorHandling(PerplexityClient client, String userMessage, int maxRetries) {
        for (int attempt = 0; attempt < maxRetries; attempt++) {
            try {
                var request = client.chat()
                        .completion()
                        .model(PerplexityModel.SONAR)
                        .addUserMessage(userMessage)
                        .stream(true)
                        .build();

                URL url = new URL(client.getBaseUrl() + request.getRelativeUrl());
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod(request.getHttpMethod());
                client.getSettings().getBearerAuthenticationKey().ifPresent(key -> connection.setRequestProperty("Authorization", "Bearer " + key));
                connection.setRequestProperty("Content-Type", "application/json");
                connection.setRequestProperty("Accept", "text/event-stream");
                connection.setDoOutput(true);
                connection.setConnectTimeout(30000);
                connection.setReadTimeout(300000);

                try (var outputStream = connection.getOutputStream()) {
                    outputStream.write(request.getBody().getBytes());
                }

                try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        if (line.startsWith("data: ")) {
                            String data = line.substring(6).trim();
                            if ("[DONE]".equals(data)) {
                                break;
                            }
                            try {
                                JSONObject chunk = new JSONObject(data);
                                if (chunk.has("choices")) {
                                    JSONObject choice = chunk.getJSONArray("choices").getJSONObject(0);
                                    if (choice.has("delta") && choice.getJSONObject("delta").has("content")) {
                                        String content = choice.getJSONObject("delta").getString("content");
                                        System.out.print(content);
                                    }
                                }
                            } catch (Exception e) {
                                continue;
                            }
                        }
                    }
                }
                return; // Success, exit retry loop

            } catch (Exception e) {
                System.err.println("Attempt " + (attempt + 1) + " failed: " + e.getMessage());
                if (attempt < maxRetries - 1) {
                    try {
                        Thread.sleep((long) Math.pow(2, attempt) * 1000); // Exponential backoff
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        }
        System.err.println("All retry attempts failed");
    }
}