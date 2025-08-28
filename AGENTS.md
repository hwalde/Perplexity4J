Wichtig: Aktualisiere AGENTS_NEU.md nach jedem Task.
Wichtig: Aktualisiere die README.md nach jedem Task nur wenn die Informationen darin veraltet sind

# AGENTS_NEU.md

This file provides comprehensive guidance to Coding Agents when working with code in this repository.

## Project Overview

Perplexity4J is a modern Java library that provides a comprehensive, type-safe API wrapper for the latest Perplexity API (2025). It's built on top of the `api-base` library and offers extensive support for all new Perplexity features including structured outputs, reasoning models, academic search, and advanced web search options.

## Build System

This is a Maven multi-module project with Java 21 as the target version.

### Common Commands

```bash
# Build the entire project
mvn package

# Compile only
mvn compile

# Clean build
mvn clean package

# Run tests (when available)
mvn test

# Skip deployment for examples module (already configured)
mvn deploy  # examples module will be automatically skipped
```

### Module Structure

- **Root project**: `perplexity4j-project` - Parent POM with shared configuration
- **Core library**: `perplexity4j` - Main library implementation with all new API features
- **Examples**: `perplexity4j-examples` - Comprehensive examples showcasing all features (not deployed to Maven Central)

## Architecture

### Core Components

**PerplexityClient** (`perplexity4j/src/main/java/de/entwicklertraining/perplexity4j/PerplexityClient.java`)
- Main entry point extending `ApiClient` from api-base
- Handles HTTP communication, authentication, and error handling
- Provides fluent access via `chat()`, `models()`, and `user()` methods
- Automatically reads API key from `PERPLEXITY_API_KEY` environment variable
- Registers specific HTTP error handlers with exponential backoff for 429/503

**Request/Response Pattern**
- `PerplexityRequest` - Abstract base for all API requests
- `PerplexityResponse` - Abstract base for all API responses with JSON parsing
- Each endpoint has its own Request/Response pair in dedicated packages:
  - `chat.completion` - Chat completion API with full 2025 feature support
  - **Synchronous API Classes**:
    - `PerplexityChatCompletionRequest` - Sync chat completion requests
    - `PerplexityChatCompletionResponse` - Sync response handling
  - **Asynchronous API Classes**:
    - `PerplexityAsyncChatCompletionRequest` - Create async jobs
    - `PerplexityAsyncChatCompletionResponse` - Initial async job response
    - `PerplexityGetAsyncChatCompletionRequest` - Get async job status/results
    - `PerplexityGetAsyncChatCompletionResponse` - Async job result response
    - `PerplexityAsyncChatCompletionsListResponse` - List all async jobs
    - `PerplexityAsyncChatCompletionSummary` - Summary info for job listings
    - `PerplexityAsyncStatus` - Job status enumeration (PENDING, COMPLETED, FAILED)

### New 2025 API Features Implementation

**Model System**
- `PerplexityModel` enum with all current models:
  - `SONAR` - Lightweight search, supports regex format
  - `SONAR_PRO` - Advanced search with enhanced capabilities
  - `SONAR_DEEP_RESEARCH` - Exhaustive research with reasoning effort control
  - `SONAR_REASONING` - Fast reasoning with `<think>` tags
  - `SONAR_REASONING_PRO` - Premier reasoning model
- Type-safe model selection prevents API errors

**Structured Output System**
- `PerplexityResponseFormat` - Sealed interface for response formatting
- `PerplexityJsonSchema` - Fluent API for JSON schema creation (similar to OpenAI4J implementation)
- `PerplexityJsonSchemaImpl` - Implementation with validation
- `PerplexityJsonSchemaFormat` - JSON schema wrapper
- `PerplexityRegexFormat` - Regex-based extraction (SONAR model only)
- Supports complex nested schemas with validation

**Search Enhancement System**
- `SearchMode` enum - ACADEMIC vs WEB search prioritization
- `WebSearchOptions` - Advanced search configuration with builder pattern
- `SearchContextSize` enum - LOW/MEDIUM/HIGH context control for cost optimization
- `UserLocation` record - Geography-aware search with coordinates and city data
- `SearchResult` record - Structured search result representation

**Date Filtering System**
- `PerplexityDateValidator` - Flexible date format handling (MM/DD/YYYY, ISO, European)
- Multiple date filter types:
  - `searchAfterDateFilter` - Content published after date
  - `searchBeforeDateFilter` - Content published before date
  - `lastUpdatedAfterFilter` - Content updated after date
  - `lastUpdatedBeforeFilter` - Content updated before date
- `CommonDates` utility class for relative dates (daysAgo, weeksAgo, etc.)

**Reasoning Model Support**
- `ReasoningEffort` enum - LOW/MEDIUM/HIGH effort control for deep research
- Response parsing for `<think>` tags
- Separate extraction methods for reasoning vs. final content
- Reasoning token counting and cost tracking

### Enhanced Response Processing

**PerplexityChatCompletionResponse** - Comprehensive response handling:
- Complete token usage information (prompt, completion, reasoning, citation tokens)
- Search result extraction with `SearchResult` objects
- Related questions support
- Reasoning content extraction from `<think>` tags
- Multiple choice handling
- Structured content extraction for JSON/regex formats
- Usage summaries and validation methods

### Key Dependencies

- `api-base` (1.0.4) - HTTP client foundation with retry logic
- Jackson (2.19.0) - JSON processing
- JSON-java (20240303) - Additional JSON utilities
- DJL (0.34.0) - Deep Java Library for tokenization
- JUnit 5 + Mockito + AssertJ + WireMock - Testing stack

### API Authentication

The client uses Bearer token authentication. API key resolution:
1. Explicit key via `ApiClientSettings.setBearerAuthenticationKey()`
2. Falls back to `PERPLEXITY_API_KEY` environment variable

### Error Handling

Comprehensive HTTP error mapping with specific exceptions:
- 400 → `HTTP_400_RequestRejectedException`
- 401 → `HTTP_401_AuthorizationException` 
- 402 → `HTTP_402_PaymentRequiredException`
- 422 → `HTTP_422_UnprocessableEntityException`
- 429 → `HTTP_429_RateLimitOrQuotaException` (with retry)
- 500 → `HTTP_500_ServerErrorException`
- 503 → `HTTP_503_ServerUnavailableException` (with retry)

## Examples System

The examples system has been completely overhauled with comprehensive demonstrations:

### Updated Basic Examples
- `PerplexityChatCompletionExample` - Modern usage with new models and response handling

### New Advanced Examples

**Synchronous Examples:**
- `PerplexityJsonSchemaExample` - Financial analysis and product comparisons with structured output
- `PerplexityRegexFormatExample` - Data extraction patterns (email, URLs, etc.)
- `PerplexityReasoningModelExample` - Reasoning models with different effort levels
- `PerplexityWebSearchOptionsExample` - Location-based search and context optimization  
- `PerplexityDateFiltersExample` - Temporal filtering and historical analysis
- `PerplexityAcademicSearchExample` - Scholarly research and literature reviews
- `PerplexitySECFilingsExample` - Financial analysis using SEC filings
- `PerplexitySearchControlExample` - Control when web search is triggered
- `PerplexityDomainFilterExample` - Advanced domain filtering capabilities
- `PerplexityStreamingExample` - Real-time streaming responses

**Asynchronous Examples:**
- `PerplexityAsyncChatCompletionBasicExample` - Basic async job creation and polling
- `PerplexityAsyncChatCompletionAdvancedExample` - Advanced polling with timeout and error handling  
- `PerplexityAsyncListExample` - List and manage multiple async jobs

Each example includes:
- Comprehensive error handling
- Token usage monitoring
- Best practice demonstrations
- Real-world use case scenarios

## Development Guidelines

### When Working with the Library

1. **Model Selection**: Always use `PerplexityModel` enum, never string literals
2. **Structured Outputs**: Prefer JSON Schema over regex for complex data
3. **Cost Optimization**: Choose appropriate search context size and reasoning effort
4. **Date Handling**: Use `PerplexityDateValidator` for flexible date input
5. **Location Search**: Provide both coordinates and city/country for best results
6. **Academic Research**: Use `SearchMode.ACADEMIC` for scholarly sources

### Common Patterns

**Synchronous API Usage:**
```java
// Modern API usage
PerplexityChatCompletionResponse response = client.chat().completion()
    .model(PerplexityModel.SONAR_PRO)
    .addUserMessage("Your query here")
    .jsonSchema(yourSchema)
    .searchMode(SearchMode.ACADEMIC)
    .webSearchOptions(opts -> opts.highContext().enhancedImages())
    .searchAfterDate("2024-01-01")
    .temperature(0.2)
    .execute();

// Extract structured data
List<SearchResult> sources = response.getSearchResults();
String reasoning = response.extractReasoningContent();
String data = response.extractStructuredContent();
```

**Asynchronous API Usage:**
```java
// Create async job
PerplexityAsyncChatCompletionResponse asyncJob = client.async().chat().completion()
    .create()
    .model(PerplexityModel.SONAR_DEEP_RESEARCH)
    .addUserMessage("Complex research query")
    .temperature(0.1)
    .execute();

String jobId = asyncJob.getId();

// Poll for completion
PerplexityGetAsyncChatCompletionResponse result = client.async().chat().completion()
    .get(jobId)
    .execute();

if (result.isCompleted()) {
    String response = result.getAssistantMessage();
    // Process completed result
} else if (result.isFailed()) {
    String error = result.getErrorMessage();
    // Handle failure
}

// List all async jobs
PerplexityAsyncChatCompletionsListResponse jobs = client.async().chat().completion()
    .list()
    .limit(50)
    .execute();
```

### Extending the Library

To add new endpoints:
1. Create a request class extending `PerplexityRequest`
2. Create a response class extending `PerplexityResponse`  
3. Add a builder method to `PerplexityClient`
4. Follow the existing package structure (`endpoint.subfeature`)
5. Include comprehensive examples

## API Compatibility

### Migration from Old API
- Old model strings (e.g., "sonar-small-online") have been completely replaced with enum values
- All string-based model references updated to `PerplexityModel` enum
- Backward compatibility maintained at the HTTP level

### Current API Support (2025)
- ✅ All 5 model types (SONAR, SONAR_PRO, SONAR_DEEP_RESEARCH, SONAR_REASONING, SONAR_REASONING_PRO)
- ✅ **Synchronous Chat Completions** (`POST /chat/completions`)
- ✅ **Asynchronous Chat Completions** (`POST /chat/completions` with async=true)
- ✅ **Async Job Management** (`GET /chat/completions/{id}` and `GET /chat/completions`)
- ✅ JSON Schema structured outputs
- ✅ Regex format extraction
- ✅ Academic vs Web search modes
- ✅ Advanced web search options with location support
- ✅ Date-based filtering (4 filter types)
- ✅ Reasoning effort control
- ✅ Complete token usage tracking
- ✅ Search result transparency
- ✅ Related questions support

## Development Notes

- Java 21 required for compilation
- Uses Maven Central for dependencies
- Examples module demonstrates ALL major features
- No test files currently present in the repository
- Project uses MIT license
- GPG signing enabled for releases

## Maintenance

- Run `mvn package` to ensure the project builds. There are no tests.
- Keep this AGENTS_NEU.md file in sync with repository changes.
- Only update README.md if the information becomes outdated.

## Recent Major Updates (2025)

### Complete API Modernization
* ✅ **Full Perplexity API Coverage**: All 4 endpoints (sync/async chat completions, job management, listing)
* ✅ Updated all models to new enum system
* ✅ Implemented full structured outputs support (JSON Schema + Regex)
* ✅ Added reasoning model support with `<think>` tag extraction
* ✅ **Asynchronous API Support**: Complete async job lifecycle management
* ✅ Implemented academic search mode
* ✅ Added comprehensive web search options with location support
* ✅ Implemented flexible date filtering system
* ✅ Enhanced response processing with all new API fields
* ✅ Created comprehensive examples system with 13+ new examples
* ✅ Updated all existing examples to use modern API
* ✅ Complete migration away from deprecated models

### File Structure Changes
* ✅ Added 15+ new classes for API feature support
* ✅ **New Async API Classes**: 7 new classes for complete async support
* ✅ Comprehensive examples directory overhaul with 18 total examples
* ✅ Enhanced response processing capabilities

### Breaking Changes
* ⚠️ Old model strings no longer supported - use PerplexityModel enum
* ⚠️ Enhanced response methods now available (.getSearchResults(), .getTotalTokens(), etc.)

Wichtig: Aktualisiere AGENTS_NEU.md nach jedem Task.
Wichtig: Aktualisiere die README.md nach jedem Task nur wenn die Informationen darin veraltet sind