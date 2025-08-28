package de.entwicklertraining.perplexity4j.chat.completion;

/**
 * Enumeration for search mode options in Perplexity API.
 * Controls the type of sources prioritized during web search.
 * 
 * The search mode parameter allows you to tailor your searches to specific source types:
 * - ACADEMIC: Targets scholarly databases, peer-reviewed papers, and research publications
 * - WEB: Uses general web sources for broader information gathering
 * 
 * Academic mode is particularly valuable for:
 * • Research literature reviews and scholarly information gathering
 * • Technical and scientific queries requiring peer-reviewed sources
 * • Academic writing assistance for papers, theses, and dissertations
 * • Educational support requiring academically rigorous information
 * 
 * Best practices for academic searches:
 * • Use specific, focused questions with technical terminology
 * • Combine with date filters for recent research
 * • Set higher search context size for comprehensive academic responses
 * • Use lower temperature values (0.1-0.3) for factual accuracy
 * • Consider models like SONAR_DEEP_RESEARCH for complex academic inquiries
 */
public enum SearchMode {
    
    /**
     * Academic search mode - prioritizes scholarly sources and research publications.
     * 
     * This mode filters search results to focus on:
     * • Peer-reviewed papers and journal articles
     * • Academic databases and repositories
     * • Research publications from universities and institutions
     * • Scientific and technical documentation
     * 
     * Recommended for:
     * • Literature reviews and research analysis
     * • Scientific and technical inquiries
     * • Academic writing and citation requirements
     * • Fact-checking with authoritative sources
     * 
     * Performance considerations:
     * • May take slightly longer due to specialized database searches
     * • Coverage varies by field and topic area
     * • Recent research (last few months) may have limited availability
     * • Some subscription-only content may not be fully accessible
     * 
     * Usage example:
     * <pre>
     * client.chat().completion()
     *     .searchMode(SearchMode.ACADEMIC)
     *     .addUserMessage("What is the scientific name of the lion's mane mushroom?")
     *     .execute();
     * </pre>
     */
    ACADEMIC("academic"),
    
    /**
     * Web search mode - uses general internet sources for comprehensive information gathering.
     * 
     * This is the default search mode that queries:
     * • General websites and online resources
     * • News articles and media publications
     * • Blogs, forums, and community content
     * • E-commerce and commercial sites
     * • Government and organizational websites
     * 
     * Best suited for:
     * • General information and current events
     * • Product reviews and comparisons
     * • How-to guides and tutorials
     * • Popular culture and entertainment topics
     * • Broader context and diverse perspectives
     * 
     * Usage example:
     * <pre>
     * client.chat().completion()
     *     .searchMode(SearchMode.WEB)
     *     .addUserMessage("What are the latest trends in web development?")
     *     .execute();
     * </pre>
     */
    WEB("web"),
    
    /**
     * SEC filings search mode - prioritizes U.S. Securities and Exchange Commission filings.
     * 
     * This mode filters search results to focus on:
     * • Official SEC filings (10-K, 10-Q, 8-K, S-1, and other regulatory documents)
     * • EDGAR database content and regulatory submissions
     * • Official financial disclosures and compliance documents
     * • Public company regulatory filings and statements
     * 
     * Recommended for:
     * • Financial analysis requiring official statements and disclosures
     * • Regulatory compliance and due diligence research
     * • Market research tracking company events and earnings
     * • Investment analysis using authoritative financial documents
     * 
     * Limitations:
     * • Limited to filings made public through SEC's EDGAR system
     * • Only covers U.S. public companies and registered entities
     * • Some filings may have publication delays or amendments
     * • Does not include international regulatory filings
     * 
     * Usage example:
     * <pre>
     * client.chat().completion()
     *     .searchMode(SearchMode.SEC)
     *     .addUserMessage("Summarize the latest 10-K filings for Apple Inc.")
     *     .execute();
     * </pre>
     */
    SEC("sec");
    
    private final String value;
    
    SearchMode(String value) {
        this.value = value;
    }
    
    /**
     * Returns the string value used in API requests.
     * @return the search mode identifier string
     */
    public String getValue() {
        return value;
    }
    
    @Override
    public String toString() {
        return value;
    }
    
    /**
     * Parse a search mode string to enum value.
     * @param value the search mode string
     * @return the corresponding enum value
     * @throws IllegalArgumentException if the search mode is not recognized
     */
    public static SearchMode fromString(String value) {
        for (SearchMode mode : values()) {
            if (mode.value.equals(value)) {
                return mode;
            }
        }
        throw new IllegalArgumentException("Unknown search mode: " + value);
    }
}