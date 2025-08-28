package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * The default implementation of PerplexityJsonSchema, holding mutable state for
 * the final toJson() call. This allows a fluent usage pattern without requiring
 * an explicit "build()" call at the end.
 * <p>
 * This implementation is specifically tailored for Perplexity's JSON Schema requirements,
 * which are simpler than OpenAI's (no name or strict parameters needed).
 */
final class PerplexityJsonSchemaImpl implements PerplexityJsonSchema {

    private String type;           // "object", "string", etc. May be null if we're in anyOfMode
    private String description;    // optional field
    private final JSONObject properties;
    private final JSONArray required;
    private final JSONArray enumValues;
    private PerplexityJsonSchema itemsSchema;
    private final JSONArray anyOfSchemas;
    private boolean additionalProperties;
    private boolean anyOfMode;

    PerplexityJsonSchemaImpl(String type) {
        this.type = type;          // e.g. "object", "array", "string", or null
        this.properties = new JSONObject();
        this.required = new JSONArray();
        this.enumValues = new JSONArray();
        this.anyOfSchemas = new JSONArray();
        this.additionalProperties = false; // structured outputs often require false by default
        this.anyOfMode = false;
    }

    @Override
    public PerplexityJsonSchema description(String desc) {
        this.description = desc;
        return this;
    }

    @Override
    public PerplexityJsonSchema property(String name, PerplexityJsonSchema schema, boolean requiredField) {
        if (anyOfMode) {
            throw new IllegalStateException("Cannot add properties when building an anyOf schema directly. " +
                    "Wrap the anyOf in an object if needed.");
        }
        if (!"object".equals(type)) {
            throw new IllegalStateException("Can only add properties to an object schema.");
        }
        this.properties.put(name, schema.toJson());
        if (requiredField) {
            this.required.put(name);
        }
        return this;
    }

    @Override
    public PerplexityJsonSchema items(PerplexityJsonSchema itemSchema) {
        if (anyOfMode) {
            throw new IllegalStateException("Cannot set items in anyOf mode directly.");
        }
        if (!"array".equals(type)) {
            throw new IllegalStateException("items can only be defined for array schemas.");
        }
        this.itemsSchema = itemSchema;
        return this;
    }

    @Override
    public PerplexityJsonSchema enumValues(String... values) {
        if (anyOfMode) {
            throw new IllegalStateException("Cannot set enum values in anyOf mode.");
        }
        if (this.type == null || !"string".equals(this.type)) {
            throw new IllegalStateException("Enum currently supported only on string type schemas.");
        }
        for (String v : values) {
            this.enumValues.put(v);
        }
        return this;
    }

    @Override
    public PerplexityJsonSchema additionalProperties(boolean allowed) {
        this.additionalProperties = allowed;
        return this;
    }

    // For internal usage by the anyOf(...) static method
    void setAnyOfMode(boolean anyOfMode) {
        this.anyOfMode = anyOfMode;
    }

    // Expose the anyOfSchemas array for the anyOf(...) factory
    JSONArray getAnyOfSchemas() {
        return this.anyOfSchemas;
    }

    @Override
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();

        // If we're in anyOf mode:
        if (anyOfMode) {
            obj.put("anyOf", anyOfSchemas);
            // Description can still be placed if user wants
            if (description != null && !description.isBlank()) {
                obj.put("description", description);
            }
            return obj;
        }

        // Otherwise we have a "type" schema
        if (type != null) {
            obj.put("type", type);
        }
        if (properties.length() > 0) {
            obj.put("properties", properties);
        }
        if (required.length() > 0) {
            obj.put("required", required);
        }
        if (enumValues.length() > 0) {
            obj.put("enum", enumValues);
        }

        if ("array".equals(type) && itemsSchema != null) {
            obj.put("items", itemsSchema.toJson());
        }

        obj.put("additionalProperties", additionalProperties);

        if (description != null && !description.isBlank()) {
            obj.put("description", description);
        }

        return obj;
    }

    /**
     * Validates that this schema doesn't contain unsupported features for Perplexity.
     * Throws IllegalStateException if unsupported patterns are detected.
     */
    void validate() {
        // Check for recursive patterns - this is a simplified check
        if (containsRecursion()) {
            throw new IllegalStateException("Recursive schemas are not supported by Perplexity");
        }
        
        // Check for unconstrained objects
        if ("object".equals(type) && properties.length() == 0 && additionalProperties) {
            throw new IllegalStateException("Unconstrained objects (equivalent to dict[str, Any]) are not supported");
        }
    }

    private boolean containsRecursion() {
        // This is a basic check - a full implementation would need deeper analysis
        // For now, we'll rely on the user to avoid recursive patterns
        return false;
    }
}