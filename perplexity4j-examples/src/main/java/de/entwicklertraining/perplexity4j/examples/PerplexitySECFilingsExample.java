package de.entwicklertraining.perplexity4j.examples;

import de.entwicklertraining.perplexity4j.PerplexityClient;
import de.entwicklertraining.perplexity4j.chat.completion.*;

import java.util.List;

/**
 * Comprehensive example demonstrating SEC filings search mode for financial analysis.
 * 
 * This example showcases how to use SEC search mode (search_mode: "sec") to:
 * • Target searches specifically to U.S. Securities and Exchange Commission filings
 * • Prioritize official financial documents and regulatory disclosures
 * • Filter results to SEC's EDGAR database and reputable regulatory sources
 * • Access authoritative financial information from public companies
 * 
 * SEC mode is particularly valuable for:
 * • Financial analysis requiring official statements and disclosures
 * • Regulatory compliance and due diligence research
 * • Market research tracking company events and earnings
 * • Investment analysis using authoritative financial documents
 */
public class PerplexitySECFilingsExample {
    public static void main(String[] args) {
        PerplexityClient client = new PerplexityClient();

        // Example 1: Basic SEC Filings Search
        System.out.println("=== BASIC SEC FILINGS RESEARCH ===");
        
        PerplexityChatCompletionResponse basicSECResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.SEC) // Focus on SEC filings
                .addSystemMessage("You are a financial analyst focused on official SEC filings and regulatory documents. Provide precise information from official sources.")
                .addUserMessage("What are the key risk factors mentioned in Apple Inc.'s latest 10-K filing?")
                .webSearchOptions(WebSearchOptions.Presets.RESEARCH)
                .maxTokens(2000)
                .temperature(0.2) // Low temperature for factual accuracy
                .execute();

        System.out.println("Apple 10-K Risk Factors Analysis:");
        System.out.println(basicSECResponse.assistantMessage());
        
        List<SearchResult> secSources = basicSECResponse.getSearchResults();
        System.out.println("\nSEC Filing sources (" + secSources.size() + "):");
        secSources.forEach(source -> {
            System.out.println("- " + source.title());
            System.out.println("  " + source.getDomain() + 
                             (source.hasDate() ? " (" + source.date() + ")" : ""));
        });

        // Example 2: Market Preparation with Recent Filings
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== MARKET PREPARATION: RECENT SEC FILINGS ===");
        
        PerplexityChatCompletionResponse marketPrepResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.SEC)
                .addSystemMessage("You are preparing investors for market opening. Focus on recent SEC filings and official disclosures that could impact trading.")
                .addUserMessage("Prepare me for markets opening today. What recent SEC filings or regulatory announcements should investors be aware of?")
                .searchAfterDate(PerplexityDateValidator.CommonDates.daysAgo(7)) // Last week's filings
                .maxTokens(2500)
                .temperature(0.2)
                .execute();

        System.out.println("Market Preparation Brief:");
        System.out.println(marketPrepResponse.assistantMessage());

        // Example 3: Specific Filing Type Analysis
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== SPECIFIC FILING ANALYSIS: 8-K CURRENT REPORTS ===");
        
        PerplexityChatCompletionResponse eightKResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.SEC)
                .addSystemMessage("Focus on 8-K current reports which announce major corporate events. Analyze the business impact of recent filings.")
                .addUserMessage("What significant corporate events have been announced in recent 8-K filings by major tech companies (Apple, Microsoft, Google, Amazon)?")
                .searchAfterDate("01/01/2025") // Recent filings only
                .webSearchOptions(WebSearchOptions.Presets.COMPREHENSIVE)
                .maxTokens(2500)
                .temperature(0.25)
                .execute();

        System.out.println("Recent 8-K Filings Analysis:");
        System.out.println(eightKResponse.assistantMessage());

        // Example 4: Comparative Financial Analysis
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== COMPARATIVE ANALYSIS: PEER COMPANY FILINGS ===");
        
        PerplexityChatCompletionResponse comparativeResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.SEC)
                .addSystemMessage("You are conducting peer analysis using official SEC filings. Compare and contrast key financial metrics and business strategies.")
                .addUserMessage("Compare the latest 10-Q quarterly reports from Tesla, Ford, and General Motors. Focus on revenue trends, profitability, and electric vehicle strategy disclosure.")
                .searchAfterDate("10/01/2024") // Q4 2024 and Q1 2025 reports
                .maxTokens(3000)
                .temperature(0.2)
                .execute();

        System.out.println("Automotive Industry Peer Analysis:");
        System.out.println(comparativeResponse.assistantMessage());

        // Example 5: Compliance and Regulatory Focus
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== REGULATORY COMPLIANCE: PROXY STATEMENTS ===");
        
        PerplexityChatCompletionResponse complianceResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.SEC)
                .addSystemMessage("Focus on proxy statements (DEF 14A) and governance-related filings. Analyze executive compensation and corporate governance practices.")
                .addUserMessage("What are the key executive compensation trends and governance changes disclosed in recent proxy statements from S&P 500 companies?")
                .searchAfterDate("03/01/2024") // Proxy season
                .maxTokens(2500)
                .temperature(0.25)
                .execute();

        System.out.println("Executive Compensation & Governance Analysis:");
        System.out.println(complianceResponse.assistantMessage());

        // Example 6: IPO and New Issue Analysis
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== IPO ANALYSIS: S-1 REGISTRATION STATEMENTS ===");
        
        PerplexityChatCompletionResponse ipoResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.SEC)
                .addSystemMessage("Analyze S-1 registration statements for initial public offerings. Focus on business models, risk factors, and financial performance.")
                .addUserMessage("What companies have filed S-1 forms for initial public offerings in the past 6 months? Summarize their business models and key risk factors.")
                .searchAfterDate(PerplexityDateValidator.CommonDates.monthsAgo(6))
                .maxTokens(3000)
                .temperature(0.2)
                .execute();

        System.out.println("Recent IPO Filings Analysis:");
        System.out.println(ipoResponse.assistantMessage());

        // Example 7: Deep Research with Structured Analysis
        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== DEEP RESEARCH: STRUCTURED SEC FILING ANALYSIS ===");
        
        // Define schema for structured SEC analysis
        PerplexityJsonSchema secAnalysisSchema = PerplexityJsonSchema.objectSchema()
            .property("company", PerplexityJsonSchema.stringSchema("Company name"), true)
            .property("filing_type", PerplexityJsonSchema.stringSchema("Type of SEC filing"), true)
            .property("filing_date", PerplexityJsonSchema.stringSchema("Filing date"), true)
            .property("key_highlights", PerplexityJsonSchema.arraySchema(
                PerplexityJsonSchema.stringSchema("Key highlight from the filing")), true)
            .property("financial_metrics", PerplexityJsonSchema.objectSchema()
                .property("revenue", PerplexityJsonSchema.stringSchema("Revenue information"), false)
                .property("net_income", PerplexityJsonSchema.stringSchema("Net income information"), false)
                .property("key_ratios", PerplexityJsonSchema.arraySchema(
                    PerplexityJsonSchema.stringSchema("Important financial ratio")), false)
                .additionalProperties(false), false)
            .property("risk_factors", PerplexityJsonSchema.arraySchema(
                PerplexityJsonSchema.stringSchema("Risk factor mentioned")), true)
            .property("business_outlook", PerplexityJsonSchema.stringSchema("Management's business outlook"), false)
            .additionalProperties(false);

        PerplexityChatCompletionResponse structuredSECResponse = client.chat().completion()
                .model(PerplexityModel.SONAR_PRO)
                .searchMode(SearchMode.SEC)
                .addSystemMessage("Analyze SEC filings systematically according to the provided schema. Focus on extracting structured information from official documents.")
                .addUserMessage("Analyze Microsoft's most recent 10-K annual report. Extract key information according to the structured format.")
                .jsonSchema(secAnalysisSchema)
                .searchAfterDate("07/01/2024") // Recent annual report
                .maxTokens(3500)
                .temperature(0.1)
                .execute();

        System.out.println("=== STRUCTURED SEC ANALYSIS (JSON) ===");
        String structuredAnalysis = structuredSECResponse.assistantMessage();
        System.out.println(structuredAnalysis);

        // Parse and format the SEC analysis
        try {
            org.json.JSONObject analysis = new org.json.JSONObject(structuredAnalysis);
            
            System.out.println("\n=== FORMATTED SEC FILING ANALYSIS ===");
            System.out.println("Company: " + analysis.getString("company"));
            System.out.println("Filing Type: " + analysis.getString("filing_type"));
            System.out.println("Filing Date: " + analysis.getString("filing_date"));
            
            System.out.println("\nKey Highlights:");
            org.json.JSONArray highlights = analysis.getJSONArray("key_highlights");
            for (int i = 0; i < highlights.length(); i++) {
                System.out.println("• " + highlights.getString(i));
            }
            
            if (analysis.has("financial_metrics")) {
                org.json.JSONObject metrics = analysis.getJSONObject("financial_metrics");
                System.out.println("\nFinancial Metrics:");
                if (metrics.has("revenue")) System.out.println("• Revenue: " + metrics.getString("revenue"));
                if (metrics.has("net_income")) System.out.println("• Net Income: " + metrics.getString("net_income"));
                if (metrics.has("key_ratios")) {
                    org.json.JSONArray ratios = metrics.getJSONArray("key_ratios");
                    for (int i = 0; i < ratios.length(); i++) {
                        System.out.println("• Ratio: " + ratios.getString(i));
                    }
                }
            }
            
            System.out.println("\nRisk Factors:");
            org.json.JSONArray risks = analysis.getJSONArray("risk_factors");
            for (int i = 0; i < risks.length(); i++) {
                System.out.println("• " + risks.getString(i));
            }
            
            if (analysis.has("business_outlook")) {
                System.out.println("\nBusiness Outlook:");
                System.out.println(analysis.getString("business_outlook"));
            }
            
        } catch (Exception e) {
            System.err.println("Error parsing SEC analysis: " + e.getMessage());
        }

        // Usage statistics and best practices
        System.out.println("\n=== TOKEN USAGE ANALYSIS ===");
        System.out.println("Basic SEC research: " + basicSECResponse.getTotalTokens() + " tokens");
        System.out.println("Market preparation: " + marketPrepResponse.getTotalTokens() + " tokens");
        System.out.println("8-K analysis: " + eightKResponse.getTotalTokens() + " tokens");
        System.out.println("Comparative analysis: " + comparativeResponse.getTotalTokens() + " tokens");
        System.out.println("Structured analysis: " + structuredSECResponse.getTotalTokens() + " tokens");

        System.out.println("\n=== SEC SEARCH MODE BEST PRACTICES ===");
        System.out.println("1. Use SearchMode.SEC for official financial documents and regulatory filings");
        System.out.println("2. Combine with date filters to focus on recent filings");
        System.out.println("3. Reference specific filing types (10-K, 10-Q, 8-K, S-1, DEF 14A) for precision");
        System.out.println("4. Use low temperature (0.1-0.3) for factual accuracy with financial data");
        System.out.println("5. Use financial terminology (earnings, risk factors, management discussion)");
        System.out.println("6. Higher search context size provides more comprehensive regulatory coverage");
        System.out.println("7. Limited to U.S. public companies and EDGAR system filings");
        System.out.println("8. Some filings may have publication delays or amendments");
        System.out.println("9. Ideal for due diligence, compliance analysis, and investment research");
        System.out.println("10. Combine with structured output for systematic financial analysis");
    }
}