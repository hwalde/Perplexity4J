package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONObject;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/**
 * Implementation of PerplexityResponseFormat for Regex-based structured outputs.
 * <p>
 * <b>IMPORTANT:</b> Regex format is only supported by the "sonar" model.
 * Using this format with other models will result in an API error.
 * <p>
 * The structure for regex format is:
 * <pre>
 * {
 *   "type": "regex",
 *   "regex": {
 *     "regex": "your_pattern_here"
 *   }
 * }
 * </pre>
 * <p>
 * <b>Supported Regex Features:</b>
 * <ul>
 *   <li>Characters: \d, \w, \s, .</li>
 *   <li>Character classes: [0-9A-Fa-f], [^x]</li>
 *   <li>Quantifiers: *, ?, +, {3}, {2,4}, {3,}</li>
 *   <li>Alternation: |</li>
 *   <li>Group: ( ... )</li>
 *   <li>Non-capturing group: (?: ... )</li>
 * </ul>
 * <p>
 * <b>Unsupported Regex Features:</b>
 * <ul>
 *   <li>Contents of group: \1</li>
 *   <li>Anchors: ^, $, \b</li>
 *   <li>Lookahead/lookbehind: (?= ... ), (?! ... ), (?&lt;= ... ), (?&lt;! ... )</li>
 *   <li>Recursion: (?R)</li>
 * </ul>
 */
public final class PerplexityRegexFormat implements PerplexityResponseFormat {

    private final String regex;

    PerplexityRegexFormat(String regex) {
        if (regex == null || regex.trim().isEmpty()) {
            throw new IllegalArgumentException("Regex pattern cannot be null or empty");
        }
        this.regex = regex;
        validateRegexPattern(regex);
    }

    @Override
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        obj.put("type", "regex");

        JSONObject regexWrapper = new JSONObject();
        regexWrapper.put("regex", regex);
        
        obj.put("regex", regexWrapper);
        
        return obj;
    }

    @Override
    public String getType() {
        return "regex";
    }

    /**
     * Returns the regex pattern string.
     * @return the regex pattern
     */
    public String getRegex() {
        return regex;
    }

    @Override
    public boolean isCompatibleWith(PerplexityModel model) {
        // Regex format is only supported by sonar model
        return model.supportsRegexFormat();
    }

    /**
     * Validates the regex pattern for basic syntax correctness.
     * Note: This doesn't validate against Perplexity-specific limitations,
     * only basic Java regex syntax.
     * 
     * @param pattern the regex pattern to validate
     * @throws IllegalArgumentException if the pattern is syntactically invalid
     */
    private void validateRegexPattern(String pattern) {
        try {
            Pattern.compile(pattern);
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException("Invalid regex pattern: " + e.getMessage(), e);
        }
        
        // Check for some unsupported features (basic detection)
        if (pattern.contains("\\1") || pattern.contains("\\2")) {
            throw new IllegalArgumentException("Group references (\\1, \\2, etc.) are not supported by Perplexity regex format");
        }
        
        // Check for anchors, but exclude ^ inside character classes [^...] and escaped characters
        if (hasStartAnchor(pattern) || hasEndAnchor(pattern) || pattern.contains("\\b")) {
            throw new IllegalArgumentException("Anchors (^, $, \\b) are not supported by Perplexity regex format. Pattern: " + pattern);
        }
        
        if (pattern.contains("(?=") || pattern.contains("(?!") || 
            pattern.contains("(?<=") || pattern.contains("(?<!")) {
            throw new IllegalArgumentException("Lookahead and lookbehind assertions are not supported by Perplexity regex format");
        }
        
        if (pattern.contains("(?R)")) {
            throw new IllegalArgumentException("Recursion (?R) is not supported by Perplexity regex format");
        }
    }
    
    /**
     * Checks if the pattern contains ^ as a start anchor (not inside character classes).
     * @param pattern the regex pattern to check
     * @return true if the pattern contains ^ as an anchor
     */
    private boolean hasStartAnchor(String pattern) {
        int i = 0;
        while (i < pattern.length()) {
            char c = pattern.charAt(i);
            if (c == '^') {
                // Check if we're at the start of the pattern or after |
                if (i == 0 || pattern.charAt(i - 1) == '|') {
                    return true;
                }
            } else if (c == '[') {
                // Skip character class content
                i++; // Skip the opening [
                if (i < pattern.length() && pattern.charAt(i) == '^') {
                    i++; // Skip the negation ^
                }
                // Find the closing ]
                while (i < pattern.length() && pattern.charAt(i) != ']') {
                    if (pattern.charAt(i) == '\\' && i + 1 < pattern.length()) {
                        i += 2; // Skip escaped character
                    } else {
                        i++;
                    }
                }
            }
            i++;
        }
        return false;
    }
    
    /**
     * Checks if the pattern contains $ as an end anchor (not escaped).
     * @param pattern the regex pattern to check
     * @return true if the pattern contains $ as an anchor
     */
    private boolean hasEndAnchor(String pattern) {
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            if (c == '$') {
                // Check if it's escaped
                if (i > 0 && pattern.charAt(i - 1) == '\\') {
                    // It's escaped (\$), not an anchor
                    continue;
                }
                // Check if we're at the end of the pattern or before |
                if (i == pattern.length() - 1 || (i < pattern.length() - 1 && pattern.charAt(i + 1) == '|')) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "PerplexityRegexFormat{" +
                "type=regex" +
                ", pattern='" + regex + '\'' +
                '}';
    }

    /**
     * Creates common regex patterns for typical use cases.
     */
    public static final class CommonPatterns {
        
        /**
         * Email address pattern.
         */
        public static final String EMAIL = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";
        
        /**
         * Phone number pattern (US format).
         */
        public static final String PHONE_US = "\\(?\\d{3}\\)?[\\s.-]?\\d{3}[\\s.-]?\\d{4}";
        
        /**
         * URL pattern (basic).
         */
        public static final String URL = "https?://[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}(?:/[^\\s]*)?";
        
        /**
         * Date pattern (YYYY-MM-DD).
         */
        public static final String DATE_ISO = "\\d{4}-\\d{2}-\\d{2}";
        
        /**
         * Time pattern (HH:MM or HH:MM:SS).
         */
        public static final String TIME = "\\d{1,2}:\\d{2}(?::\\d{2})?";
        
        /**
         * IPv4 address pattern.
         */
        public static final String IPV4 = "\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}";
        
        /**
         * Hexadecimal color code pattern.
         */
        public static final String HEX_COLOR = "#[0-9A-Fa-f]{6}";
        
        private CommonPatterns() {
            // Utility class
        }
    }
}