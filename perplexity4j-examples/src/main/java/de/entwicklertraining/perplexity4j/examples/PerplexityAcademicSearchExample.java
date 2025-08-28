package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.*;

import java.util.List;

/**
 * Comprehensive example demonstrating academic search mode for scholarly research.
 * 
 * This example showcases how to use the academic filter (search_mode: "academic") to:
 * • Target searches specifically to academic and scholarly sources
 * • Prioritize peer-reviewed papers, journal articles, and research publications
 * • Filter out non-academic or general web content for research-focused answers
 * • Combine academic mode with other parameters for refined searches
 * 
 * Academic mode is particularly valuable for:
 * • Students, researchers, and professionals requiring peer-reviewed sources
 * • Literature reviews and scholarly information gathering
 * • Technical and scientific queries requiring authoritative sources
 * • Academic writing assistance for papers, theses, and dissertations
 * • Educational support requiring academically rigorous information
 * 
 * The examples demonstrate various use cases including basic research, comparative analysis,
 * recent publications filtering, structured literature reviews, and multi-disciplinary research.
 */
public class PerplexityAcademicSearchExample {
    public static void main(String[] args) {
        PerplexityClient client = new PerplexityClient();

        // Example 1: Basic academic search
        System.out.println("=== BASIC ACADEMIC RESEARCH ===");
        
        PerplexityChatCompletionResponse basicAcademicResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.ACADEMIC) // Focus on scholarly sources
                .addSystemMessage("You are a research assistant focused on peer-reviewed academic sources. Cite studies and papers when possible.")
                .addUserMessage("What does recent research say about the effectiveness of CRISPR gene therapy for treating genetic disorders?")
                .webSearchOptions(WebSearchOptions.Presets.RESEARCH)
                .maxTokens(2000)
                .temperature(0.2) // Low temperature for factual accuracy
                .execute();

        System.out.println("Academic research on CRISPR gene therapy:");
        System.out.println(basicAcademicResponse.assistantMessage());
        
        List<SearchResult> academicSources = basicAcademicResponse.getSearchResults();
        System.out.println("\nAcademic sources (" + academicSources.size() + "):");
        academicSources.forEach(source -> {
            System.out.println("- " + source.title());
            System.out.println("  " + source.getDomain() + 
                             (source.hasDate() ? " (" + source.date() + ")" : ""));
        });

        // Example 2: Comparative academic analysis
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== COMPARATIVE ANALYSIS: ACADEMIC vs WEB SEARCH ===");
        
        String researchQuestion = "What are the environmental impacts of microplastics in marine ecosystems?";
        
        // Academic search
        System.out.println("--- ACADEMIC SEARCH RESULTS ---");
        PerplexityChatCompletionResponse academicSearchResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .academicSearch() // Convenience method for academic mode
                .addSystemMessage("Focus on peer-reviewed research, scientific studies, and academic publications.")
                .addUserMessage(researchQuestion)
                .maxTokens(1500)
                .temperature(0.2)
                .execute();

        System.out.println(academicSearchResponse.assistantMessage());
        
        // Regular web search for comparison
        System.out.println("\n--- REGULAR WEB SEARCH RESULTS ---");
        PerplexityChatCompletionResponse webSearchResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.WEB) // Regular web search
                .addSystemMessage("Provide comprehensive information from various sources.")
                .addUserMessage(researchQuestion)
                .maxTokens(1500)
                .temperature(0.2)
                .execute();

        System.out.println(webSearchResponse.assistantMessage());

        // Example 3: Recent academic publications filter
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== RECENT ACADEMIC PUBLICATIONS (2023-2024) ===");
        
        PerplexityChatCompletionResponse recentAcademicResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.ACADEMIC)
                .addSystemMessage("Focus on the most recent peer-reviewed research and publications.")
                .addUserMessage("What are the latest breakthroughs in quantum computing research? Focus on recent academic papers and their findings.")
                .searchAfterDate("01/01/2023") // Focus on recent publications
                .webSearchOptions(WebSearchOptions.Presets.RESEARCH)
                .maxTokens(2500)
                .temperature(0.2)
                .execute();

        System.out.println("Recent quantum computing research (2023-2024):");
        System.out.println(recentAcademicResponse.assistantMessage());

        // Example 4: Structured academic analysis with JSON schema
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== STRUCTURED LITERATURE REVIEW ===");
        
        // Define schema for literature review
        PerplexityJsonSchema literatureReviewSchema = PerplexityJsonSchema.objectSchema()
            .property("research_topic", PerplexityJsonSchema.stringSchema("The main research topic"), true)
            .property("key_findings", PerplexityJsonSchema.arraySchema(
                PerplexityJsonSchema.stringSchema("A key research finding")), true)
            .property("recent_studies", PerplexityJsonSchema.arraySchema(
                PerplexityJsonSchema.objectSchema()
                    .property("authors", PerplexityJsonSchema.stringSchema("Study authors"), true)
                    .property("title", PerplexityJsonSchema.stringSchema("Study title"), true)
                    .property("year", PerplexityJsonSchema.integerSchema("Publication year"), true)
                    .property("main_finding", PerplexityJsonSchema.stringSchema("Primary finding"), true)
                    .additionalProperties(false)
                ), true)
            .property("research_gaps", PerplexityJsonSchema.arraySchema(
                PerplexityJsonSchema.stringSchema("An identified research gap")), true)
            .property("future_directions", PerplexityJsonSchema.arraySchema(
                PerplexityJsonSchema.stringSchema("A suggested future research direction")), true)
            .additionalProperties(false);

        PerplexityChatCompletionResponse structuredReviewResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.ACADEMIC)
                .addSystemMessage("You are conducting a structured literature review. Focus on peer-reviewed sources and format according to the provided schema.")
                .addUserMessage("Conduct a literature review on machine learning applications in drug discovery. Include recent studies, key findings, research gaps, and future directions.")
                .jsonSchema(literatureReviewSchema)
                .searchAfterDate("01/01/2022") // Focus on recent literature
                .maxTokens(3000)
                .temperature(0.1)
                .execute();

        System.out.println("=== STRUCTURED LITERATURE REVIEW (JSON) ===");
        String structuredReview = structuredReviewResponse.assistantMessage();
        System.out.println(structuredReview);

        // Parse and format the literature review
        try {
            org.json.JSONObject review = new org.json.JSONObject(structuredReview);
            
            System.out.println("\n=== FORMATTED LITERATURE REVIEW ===");
            System.out.println("Topic: " + review.getString("research_topic"));
            
            System.out.println("\nKey Findings:");
            org.json.JSONArray findings = review.getJSONArray("key_findings");
            for (int i = 0; i < findings.length(); i++) {
                System.out.println("• " + findings.getString(i));
            }
            
            System.out.println("\nRecent Studies:");
            org.json.JSONArray studies = review.getJSONArray("recent_studies");
            for (int i = 0; i < studies.length(); i++) {
                org.json.JSONObject study = studies.getJSONObject(i);
                System.out.println("• " + study.getString("authors") + " (" + study.getInt("year") + ")");
                System.out.println("  \"" + study.getString("title") + "\"");
                System.out.println("  Finding: " + study.getString("main_finding"));
                System.out.println();
            }
            
            System.out.println("Research Gaps:");
            org.json.JSONArray gaps = review.getJSONArray("research_gaps");
            for (int i = 0; i < gaps.length(); i++) {
                System.out.println("• " + gaps.getString(i));
            }
            
            System.out.println("\nFuture Directions:");
            org.json.JSONArray directions = review.getJSONArray("future_directions");
            for (int i = 0; i < directions.length(); i++) {
                System.out.println("• " + directions.getString(i));
            }
            
        } catch (Exception e) {
            System.err.println("Error parsing literature review: " + e.getMessage());
        }

        // Example 5: Deep research with academic focus
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== DEEP ACADEMIC RESEARCH ===");
        
        PerplexityChatCompletionResponse deepAcademicResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_DEEP_RESEARCH)
                .searchMode(SearchMode.ACADEMIC)
                .reasoningEffort(ReasoningEffort.LOW) // Thorough analysis
                .addSystemMessage("You are a senior researcher conducting comprehensive analysis. Use rigorous academic standards and cite specific studies.")
                .addUserMessage("Analyze the current state of artificial intelligence in medical diagnosis. What are the proven benefits, limitations, and ethical considerations according to recent peer-reviewed research?")
                .webSearchOptions(WebSearchOptions.Presets.RESEARCH)
                .maxTokens(4000)
                .temperature(0.15)
                .execute();

        System.out.println("Deep academic research on AI in medical diagnosis:");
        System.out.println(deepAcademicResponse.assistantMessage());
        
        System.out.println("\nUsage statistics:");
        System.out.println("Total tokens: " + deepAcademicResponse.getTotalTokens());
        if (deepAcademicResponse.getReasoningTokens() > 0) {
            System.out.println("Reasoning tokens: " + deepAcademicResponse.getReasoningTokens());
        }

        // Example 6: Multi-disciplinary academic search
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== MULTI-DISCIPLINARY ACADEMIC RESEARCH ===");
        
        PerplexityChatCompletionResponse multidisciplinaryResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.ACADEMIC)
                .addSystemMessage("You are conducting interdisciplinary research. Draw from multiple academic fields including psychology, neuroscience, computer science, and education.")
                .addUserMessage("How does cognitive load theory apply to the design of educational AI systems? Include perspectives from cognitive psychology, educational technology, and human-computer interaction research.")
                .maxTokens(2500)
                .temperature(0.25)
                .execute();

        System.out.println("Multi-disciplinary academic analysis:");
        System.out.println(multidisciplinaryResponse.assistantMessage());

        // Token usage comparison
        System.out.println("\n=== TOKEN USAGE ANALYSIS ===");
        System.out.println("Basic academic search: " + basicAcademicResponse.getTotalTokens() + " tokens");
        System.out.println("Academic vs Web comparison: " + 
                          (academicSearchResponse.getTotalTokens() + webSearchResponse.getTotalTokens()) + " tokens");
        System.out.println("Structured literature review: " + structuredReviewResponse.getTotalTokens() + " tokens");
        System.out.println("Deep academic research: " + deepAcademicResponse.getTotalTokens() + " tokens");
        
        System.out.println("\n=== ACADEMIC SEARCH BEST PRACTICES ===");
        System.out.println("1. Use SearchMode.ACADEMIC for scholarly sources priority");
        System.out.println("2. Set low temperature (0.1-0.3) for factual accuracy");
        System.out.println("3. Use date filters (searchAfterDate) to focus on recent publications");
        System.out.println("4. Combine with structured output for literature reviews");
        System.out.println("5. Use SONAR_DEEP_RESEARCH with LOW reasoning effort for comprehensive analysis");
        System.out.println("6. Request specific citation information in prompts");
        System.out.println("7. Consider multi-disciplinary perspectives for complex topics");
        System.out.println("8. Academic sources typically provide higher-quality, peer-reviewed information");
        System.out.println("9. Use specific, focused questions with technical terminology");
        System.out.println("10. Higher search context size provides more comprehensive academic responses");
        System.out.println("11. Academic searches may take longer due to specialized database queries");
        System.out.println("12. Coverage varies by field - some paywalled content may not be accessible");
    }
}