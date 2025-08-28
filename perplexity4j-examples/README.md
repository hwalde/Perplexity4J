# Perplexity4J Examples

This directory contains comprehensive examples demonstrating all features of the Perplexity4J library, updated for the latest Perplexity API.

## 📋 Example Overview

### Basic Examples
- **[PerplexityChatCompletionExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityChatCompletionExample.java)** - Updated basic usage with new models and enhanced response handling

### Existing Examples (Updated)
- **[PerplexityChatWithCitationsExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityChatWithCitationsExample.java)** - Citation and search result handling
- **[PerplexitySearchFilterExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexitySearchFilterExample.java)** - Domain filtering and search customization
- **[PerplexityConversationExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityConversationExample.java)** - Multi-turn conversations
- **[PerplexityCustomSettingsExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityCustomSettingsExample.java)** - Advanced parameter configuration

### New Advanced Examples

#### 🔧 Structured Outputs
- **[PerplexityJsonSchemaExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityJsonSchemaExample.java)**
  - Financial metrics extraction with JSON Schema
  - Product comparison with structured output
  - Demonstrates fluent schema building API

- **[PerplexityRegexFormatExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityRegexFormatExample.java)**
  - Email, phone, URL, and IP address extraction
  - Custom regex patterns for specific data formats
  - **Note: Only supported by SONAR model**

#### 🧠 Reasoning Models
- **[PerplexityReasoningModelExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityReasoningModelExample.java)**
  - SONAR_REASONING and SONAR_REASONING_PRO usage
  - Deep research with different effort levels (LOW/MEDIUM/HIGH)
  - Reasoning content extraction from `<think>` tags
  - Structured analysis with reasoning

#### 🌐 Advanced Search Features
- **[PerplexityWebSearchOptionsExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityWebSearchOptionsExample.java)**
  - Location-based search with UserLocation
  - Search context size optimization (LOW/MEDIUM/HIGH)
  - Cost vs. comprehensiveness analysis
  - Enhanced image search

- **[PerplexityDateFiltersExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityDateFiltersExample.java)**
  - Recent news filtering (last 30 days)
  - Historical analysis with date ranges
  - Quarterly financial analysis
  - Flexible date format handling

- **[PerplexityDomainFilterExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityDomainFilterExample.java)**
  - Domain-specific search filtering
  - Include/exclude website patterns
  - News source filtering

- **[PerplexitySearchControlExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexitySearchControlExample.java)**
  - Fine-grained search control options
  - Search result count optimization
  - Context window management

#### 🎓 Academic Research
- **[PerplexityAcademicSearchExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityAcademicSearchExample.java)**
  - Peer-reviewed source prioritization
  - Academic vs. web search comparison
  - Structured literature reviews with JSON Schema
  - Multi-disciplinary research

#### 📈 Financial Data
- **[PerplexitySECFilingsExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexitySECFilingsExample.java)**
  - SEC filing analysis
  - Financial document search
  - Regulatory data extraction

#### 📡 Streaming & Async Examples
- **[PerplexityStreamingExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityStreamingExample.java)**
  - Real-time response streaming
  - Server-sent events handling
  - Progressive content display

- **[PerplexityAsyncChatCompletionBasicExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityAsyncChatCompletionBasicExample.java)**
  - Basic async chat completion
  - Non-blocking request handling

- **[PerplexityAsyncChatCompletionAdvancedExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityAsyncChatCompletionAdvancedExample.java)**
  - Advanced async patterns
  - Status monitoring and callbacks

- **[PerplexityAsyncListExample](src/main/java/de/entwicklertraining/perplexity4j/examples/PerplexityAsyncListExample.java)**
  - List async requests
  - Batch operation monitoring

## 🚀 Getting Started

### Prerequisites
- Java 11 or higher
- Perplexity API key (set as `PERPLEXITY_API_KEY` environment variable)

### Running Examples

1. Set your API key:
```bash
export PERPLEXITY_API_KEY="your-api-key-here"
```

2. Run any example:
```bash
java -cp target/classes de.entwicklertraining.perplexity4j.examples.PerplexityJsonSchemaExample
```

## 🔑 Key Features Demonstrated

### New Model Types
- **SONAR** - Lightweight search, supports regex format
- **SONAR_PRO** - Advanced search with enhanced capabilities  
- **SONAR_DEEP_RESEARCH** - Exhaustive research with reasoning effort control
- **SONAR_REASONING** - Fast reasoning with `<think>` tags
- **SONAR_REASONING_PRO** - Premier reasoning model

### Structured Outputs
```java
// JSON Schema example
PerplexityJsonSchema schema = PerplexityJsonSchema.objectSchema()
    .property("company", PerplexityJsonSchema.stringSchema("Company name"), true)
    .property("revenue", PerplexityJsonSchema.numberSchema("Revenue in billions"), true)
    .additionalProperties(false);

request.jsonSchema(schema);
```

```java
// Regex format example (SONAR only)
request.regexFormat("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}"); // Email pattern
```

### Advanced Search Options
```java
// Location-based search
request.webSearchOptions(opts -> opts
    .highContext()
    .enhancedImages()
    .userLocation(loc -> loc
        .city("Berlin")
        .country("DE")
        .coordinates(52.5200, 13.4050)));
```

### Date Filtering
```java
// Recent content only
request.searchAfterDate("01/01/2024")
       .searchBeforeDate("12/31/2024")
       .lastUpdatedAfter(PerplexityDateValidator.CommonDates.weeksAgo(2));
```

### Academic Research
```java
// Prioritize scholarly sources
request.searchMode(SearchMode.ACADEMIC)
       .reasoningEffort(ReasoningEffort.HIGH);
```

## 📊 Response Handling

### New Response Methods
```java
// Enhanced response access
List<SearchResult> sources = response.getSearchResults();
int reasoningTokens = response.getReasoningTokens();
boolean isReasoning = response.isReasoningResponse();

// For reasoning models
String reasoning = response.extractReasoningContent();
String finalAnswer = response.extractStructuredContent();
```

## 💡 Best Practices

### Model Selection
- **SONAR**: Quick queries, regex extraction
- **SONAR_PRO**: Comprehensive search, JSON schema
- **SONAR_DEEP_RESEARCH**: Research projects, use reasoning effort
- **SONAR_REASONING**: Analysis requiring visible reasoning
- **SONAR_REASONING_PRO**: Complex analytical tasks

### Cost Optimization
- Use `SearchContextSize.LOW` for simple queries
- Use `SearchContextSize.HIGH` for comprehensive research
- Filter by recent dates to reduce context size
- Choose appropriate reasoning effort level

### Accuracy Optimization  
- Use low temperature (0.1-0.3) for factual queries
- Enable academic search for research tasks
- Use structured outputs to ensure consistent formatting
- Validate extracted data with appropriate schemas


## 📈 Performance Notes

- **Token Usage**: Deep research and high reasoning effort consume more tokens
- **Response Time**: First request with new JSON Schema may take 10-30 seconds
- **Rate Limits**: Academic search may have different rate limits
- **Caching**: Repeated schemas and patterns are cached for faster responses

## 🔍 Troubleshooting

### Common Issues
1. **Regex format not working**: Ensure you're using `PerplexityModel.SONAR`
2. **Date format errors**: Use `PerplexityDateValidator.validateAndFormat()`
3. **Schema validation errors**: Check for unsupported recursive patterns
4. **Location search not working**: Provide both coordinates and city/country
5. **Empty reasoning content**: Not all models support `<think>` tags

### Debug Tips
- Check `response.getSearchResults()` to see what sources were used
- Monitor token usage with `response.getTotalTokens()`
- Use lower temperature for more deterministic results
- Enable academic mode for research-quality sources

## 📚 Further Reading

- [Perplexity API Documentation](https://docs.perplexity.ai/)
- [JSON Schema Specification](https://json-schema.org/)
- [Regular Expression Reference](https://developer.mozilla.org/en-US/docs/Web/JavaScript/Guide/Regular_Expressions)

## 🤝 Contributing

When adding new examples:
1. Follow existing naming conventions
2. Include comprehensive JavaDoc comments
3. Demonstrate error handling where appropriate
4. Add usage examples to this README
5. Test with different API scenarios