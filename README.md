# Perplexity4J

A fluent Java API library for Perplexity AI that provides easy integration with Perplexity's chat completion API with web search capabilities.

## Features

- Fluent API design with builder pattern
- Full support for Perplexity chat completions with web search
- Web search with domain and recency filters
- Citation handling and extraction
- Automatic retry with exponential backoff
- Environment variable support for API keys
- Type-safe request and response handling
- Multi-turn conversation support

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

### Chat Completion (`/chat/completions`)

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

- `PerplexityChatCompletionExample` - Basic chat completion with web search
- `PerplexityChatWithCitationsExample` - Working with citations from web sources
- `PerplexitySearchFilterExample` - Using domain and recency filters
- `PerplexityConversationExample` - Multi-turn conversations with context
- `PerplexityCustomSettingsExample` - Custom client configuration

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