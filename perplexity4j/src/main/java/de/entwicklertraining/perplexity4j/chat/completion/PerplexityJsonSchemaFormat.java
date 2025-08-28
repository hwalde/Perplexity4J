package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONObject;

/**
 * Implementation of PerplexityResponseFormat for JSON Schema structured outputs.
 * <p>
 * Unlike OpenAI's implementation, Perplexity's JSON Schema format doesn't require
 * a "name" or "strict" parameter. The structure is simplified to:
 * <pre>
 * {
 *   "type": "json_schema",
 *   "json_schema": {
 *     "schema": { ... }
 *   }
 * }
 * </pre>
 * <p>
 * This format is supported by all Perplexity models and ensures the response
 * matches the provided JSON schema structure.
 */
final class PerplexityJsonSchemaFormat implements PerplexityResponseFormat {

    private final PerplexityJsonSchema schema;

    PerplexityJsonSchemaFormat(PerplexityJsonSchema schema) {
        if (schema == null) {
            throw new IllegalArgumentException("Schema cannot be null");
        }
        this.schema = schema;
        
        // Validate the schema for Perplexity compatibility
        if (schema instanceof PerplexityJsonSchemaImpl impl) {
            impl.validate();
        }
    }

    @Override
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        obj.put("type", "json_schema");

        JSONObject schemaWrapper = new JSONObject();
        schemaWrapper.put("schema", schema.toJson());
        
        obj.put("json_schema", schemaWrapper);
        
        return obj;
    }

    @Override
    public String getType() {
        return "json_schema";
    }

    /**
     * Returns the underlying JSON schema.
     * @return the schema instance
     */
    public PerplexityJsonSchema getSchema() {
        return schema;
    }

    @Override
    public boolean isCompatibleWith(PerplexityModel model) {
        // JSON Schema is supported by all models
        return true;
    }

    @Override
    public String toString() {
        return "PerplexityJsonSchemaFormat{" +
                "type=json_schema" +
                ", schema=" + schema.toJson().toString() +
                '}';
    }
}