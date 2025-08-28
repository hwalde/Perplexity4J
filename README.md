# Perplexity4J

A fluent Java API library for Perplexity AI that provides easy integration with Perplexity's chat completion API with web search capabilities.

## Features

- **Complete API Coverage** - Full support for all Perplexity AI endpoints (Chat Completions, Async operations, Listing)
- **Fluent API design** - Builder pattern for easy, readable code
- **Synchronous & Asynchronous** - Support for both sync and async chat completions
- **Web search capabilities** - Domain and recency filters for enhanced search
- **Citation handling** - Extract and work with web search citations
- **Automatic retry** - Exponential backoff for rate limits and errors
- **Environment variable support** - Easy API key configuration
- **Type-safe** - Full type safety for requests and responses
- **Multi-turn conversations** - Context-aware conversation support

## Installation

Add the following dependency to your Maven project:

```xml
<dependency>
    <groupId>de.entwicklertraining</groupId>
    <artifactId>perplexity4j</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Quick Start

### Basic Chat Completion

```java
import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityChatCompletionResponse;
import de.entwicklertraining.perplexity4j.chat.completion.PerplexityModel;

// Create client - reads API key from PERPLEXITY_API_KEY environment variable
PerplexityClient client = new PerplexityClient();

// Send a chat completion request
PerplexityChatCompletionResponse response = client.chat().completion()
    .model(PerplexityModel.SONAR)
    .addSystemMessage("You are a helpful assistant.")
    .addUserMessage("What are the latest developments in quantum computing?")
    .maxTokens(1024)
    .temperature(0.7)
    .execute();

// Get the response
System.out.println(response.assistantMessage());
```

## API Endpoints

This library provides full support for all Perplexity API endpoints:

### 1. Chat Completions (`POST /chat/completions`)

The main endpoint for generating chat completions with web search capabilities.

#### Basic Usage

```java
PerplexityChatCompletionResponse response = client.chat().completion()
    .model(PerplexityModel.SONAR)
    .addUserMessage("Your question here")
    .execute();
```

#### With Search Filters

```java
// Filter by domain
PerplexityChatCompletionResponse response = client.chat().completion()
    .model(PerplexityModel.SONAR_PRO)
    .addUserMessage("Latest AI news")
    .searchDomainFilter(Arrays.asList("techcrunch.com", "theverge.com"))
    .searchRecencyFilter("week")  // day, week, month, year
    .execute();
```

#### With Citations

```java
PerplexityChatCompletionResponse response = client.chat().completion()
    .model(PerplexityModel.SONAR_PRO)
    .addUserMessage("What are current stock prices?")
    .returnRelatedQuestions(true)
    .execute();

// Access citations
String messageWithCitations = response.assistantMessage();
String messageWithoutCitations = response.assistantMessageWithoutCitations();
List<String> citations = response.getCitations();
```

### 2. Create Async Chat Completion (`POST /chat/completions`)

Create asynchronous chat completion requests for long-running tasks.

#### Basic Async Request

```java
// Create an async chat completion request
PerplexityAsyncChatCompletionResponse asyncResponse = client.async().chat().completion()
    .create()
    .model(PerplexityModel.SONAR_DEEP_RESEARCH)
    .addUserMessage("What are the latest developments in quantum computing?")
    .temperature(0.2)
    .maxTokens(500)
    .execute();

String jobId = asyncResponse.getId();
System.out.println("Async job created with ID: " + jobId);
```

### 3. Get Async Chat Completion Response (`GET /chat/completions/{id}`)

Retrieve the result of a specific asynchronous chat completion request.

#### Get Async Result

```java
// Get the result of an async request
PerplexityGetAsyncChatCompletionResponse asyncResult = client.async().chat().completion()
    .get(jobId)
    .execute();

if (asyncResult.isCompleted()) {
    System.out.println("Response: " + asyncResult.getAssistantMessage());
} else if (asyncResult.isFailed()) {
    System.out.println("Job failed: " + asyncResult.getErrorMessage());
}
```

### 4. List Async Chat Completions (`GET /chat/completions`)

List and monitor your asynchronous chat completion requests.

#### List Async Requests

```java
// List async requests with pagination
PerplexityAsyncChatCompletionsListResponse listResponse = client.async().chat().completion()
    .list()
    .limit(20)
    .execute();

List<PerplexityAsyncChatCompletionSummary> requests = listResponse.getRequests();
for (PerplexityAsyncChatCompletionSummary request : requests) {
    System.out.println("Job ID: " + request.getId() + ", Status: " + request.getStatus());
}
```

#### Multi-turn Conversations

```java
// First turn
PerplexityChatCompletionResponse response1 = client.chat().completion()
    .model(PerplexityModel.SONAR)
    .addSystemMessage("You are a helpful assistant.")
    .addUserMessage("Tell me about Paris")
    .execute();

// Second turn with context
PerplexityChatCompletionResponse response2 = client.chat().completion()
    .model(PerplexityModel.SONAR)
    .addSystemMessage("You are a helpful assistant.")
    .addUserMessage("Tell me about Paris")
    .addAssistantMessage(response1.assistantMessage())
    .addUserMessage("What are the best restaurants there?")
    .execute();
```

## Configuration

### API Key Configuration

There are two ways to provide your Perplexity API key:

#### 1. Environment Variable (Recommended)

Set the `PERPLEXITY_API_KEY` environment variable:

```bash
export PERPLEXITY_API_KEY=your-api-key-here
```

Then create a client without parameters:

```java
PerplexityClient client = new PerplexityClient();
```

#### 2. Programmatic Configuration

Provide the API key through settings:

```java
ApiClientSettings settings = ApiClientSettings.builder()
    .setBearerAuthenticationKey("your-api-key-here")
    .setMaxRetries(3)
    .setRetryDelayMs(1000)
    .build();

PerplexityClient client = new PerplexityClient(settings);
```

### Custom Base URL

For testing or proxy scenarios:

```java
PerplexityClient client = new PerplexityClient(
    ApiClientSettings.builder().build(),
    "https://your-proxy-url.com"
);
```

## Request Parameters

### Chat Completion Parameters

| Parameter | Type | Description |
|-----------|------|-------------|
| `model` | PerplexityModel | Model to use (e.g., PerplexityModel.SONAR, PerplexityModel.SONAR_PRO) |
| `messages` | List | Conversation messages (system, user, assistant) |
| `maxTokens` | Integer | Maximum tokens to generate |
| `temperature` | Double | Sampling temperature (0.0 to 2.0) |
| `topP` | Double | Top-p sampling parameter |
| `topK` | Integer | Top-k sampling parameter |
| `searchDomainFilter` | List<String> | Domains to include in web search |
| `searchRecencyFilter` | String | Time filter for search results (day, week, month, year) |
| `returnImages` | Boolean | Include images in response |
| `returnRelatedQuestions` | Boolean | Include related questions |
| `stream` | Boolean | Enable streaming response |
| `presencePenalty` | Double | Presence penalty for generation |
| `frequencyPenalty` | Double | Frequency penalty for generation |

## Error Handling

The library automatically handles various HTTP status codes:

- **400**: Invalid request format
- **401**: Authentication failed
- **403**: Permission denied
- **429**: Rate limit exceeded (automatic retry with exponential backoff)
- **500**: Server error (automatic retry)
- **503**: Service unavailable (automatic retry)

### With Exponential Backoff

```java
PerplexityChatCompletionResponse response = client.chat().completion()
    .model(PerplexityModel.SONAR)
    .addUserMessage("Your question")
    .executeWithExponentialBackoff();  // Automatically retries on rate limits
```

## Available Models

- `PerplexityModel.SONAR` - Lightweight search model optimized for fast responses with web search
- `PerplexityModel.SONAR_PRO` - Advanced search model with enhanced capabilities and web search
- `PerplexityModel.SONAR_DEEP_RESEARCH` - Exhaustive research model for comprehensive analysis
- `PerplexityModel.SONAR_REASONING` - Fast reasoning model for logical analysis
- `PerplexityModel.SONAR_REASONING_PRO` - Premier reasoning model with advanced logical capabilities

## Examples

See the `perplexity4j-examples` module for complete examples:

### Synchronous Examples

**Basic Usage:**
- [`PerplexityChatCompletionExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityChatCompletionExample.java) - Basic chat completion with web search
- [`PerplexityChatWithCitationsExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityChatWithCitationsExample.java) - Working with citations from web search results
- [`PerplexityConversationExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityConversationExample.java) - Multi-turn conversations with context preservation
- [`PerplexityCustomSettingsExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityCustomSettingsExample.java) - Custom client configuration and API key management
- [`PerplexityStreamingExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityStreamingExample.java) - Real-time streaming responses for interactive applications

**Search & Filtering:**
- [`PerplexitySearchFilterExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexitySearchFilterExample.java) - Basic domain and recency filters for web search
- [`PerplexityDomainFilterExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityDomainFilterExample.java) - Advanced domain filtering with allowlist and denylist modes
- [`PerplexityDateFiltersExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityDateFiltersExample.java) - Temporal search filtering by publication and update dates
- [`PerplexityWebSearchOptionsExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityWebSearchOptionsExample.java) - Advanced search options including location-based and context size settings
- [`PerplexitySearchControlExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexitySearchControlExample.java) - Control when web search is triggered using search classifiers

**Specialized Models & Use Cases:**
- [`PerplexityReasoningModelExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityReasoningModelExample.java) - Using reasoning models for deep analysis and detailed explanations
- [`PerplexityAcademicSearchExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityAcademicSearchExample.java) - Academic search mode for scholarly research and peer-reviewed sources
- [`PerplexitySECFilingsExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexitySECFilingsExample.java) - Financial analysis using SEC filings and regulatory documents

**Structured Output:**
- [`PerplexityJsonSchemaExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityJsonSchemaExample.java) - Structured JSON responses using JSON Schema for data extraction
- [`PerplexityRegexFormatExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityRegexFormatExample.java) - Pattern extraction using regex formatting (SONAR model only)

### Asynchronous Examples
- [`PerplexityAsyncChatCompletionBasicExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityAsyncChatCompletionBasicExample.java) - Basic async chat completion with polling
- [`PerplexityAsyncChatCompletionAdvancedExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityAsyncChatCompletionAdvancedExample.java) - Advanced async polling with timeout and detailed result handling
- [`PerplexityAsyncListExample`](perplexity4j-examples/src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityAsyncListExample.java) - List and manage async chat completion requests

## Project Structure

The library follows a clear structure:

- **`PerplexityClient`** – Entry point for all API calls. Extends `ApiClient` from api-base
- **Request/Response classes** – Located in `chat.completion` package
- **Base classes** – `PerplexityRequest` and `PerplexityResponse` provide common functionality
- **Examples** – Complete working examples in the `perplexity4j-examples` module

## Building

This project uses Maven. To build the library and run examples:

```bash
mvn clean package
```

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## Support

For issues and questions, please use the GitHub issue tracker.