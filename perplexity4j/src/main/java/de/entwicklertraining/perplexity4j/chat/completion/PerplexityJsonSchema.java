package de.entwicklertraining.perplexity4j.chat.completion;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * A sealed interface representing a Perplexity-compatible JSON Schema definition,
 * supporting object/array/string/number/boolean/integer types and the ability to mark fields as required.
 * <p>
 * This implementation provides a fluent API for building JSON schemas without requiring a final "build()" method.
 * Each factory method returns a mutable schema instance that can be chained.
 * <p>
 * <b>Usage example:</b>
 * <pre>
 * PerplexityJsonSchema eventSchema = PerplexityJsonSchema.objectSchema()
 *     .property("name", PerplexityJsonSchema.stringSchema("The name of the event"), true)
 *     .property("date", PerplexityJsonSchema.stringSchema("The date of the event"), true)
 *     .property("participants", PerplexityJsonSchema.arraySchema(
 *         PerplexityJsonSchema.stringSchema("A participant's name")
 *     ), false)
 *     .additionalProperties(false);
 * </pre>
 * <p>
 * <b>Limitations (Perplexity-specific):</b>
 * <ul>
 *   <li>Recursive schemas are not supported</li>
 *   <li>Unconstrained objects (dict[str, Any]) are not supported</li>
 *   <li>Complex reference patterns may require simplification</li>
 * </ul>
 */
public sealed interface PerplexityJsonSchema permits PerplexityJsonSchemaImpl {

    /**
     * Produce the final JSON object describing this schema.
     * @return JSON representation of the schema
     */
    JSONObject toJson();

    /**
     * Add or override the schema's description.
     * @param desc the description text
     * @return this schema, for chaining
     */
    PerplexityJsonSchema description(String desc);

    /**
     * For object schemas, add a named property referencing another schema.
     *
     * @param name the property name
     * @param schema the schema of that property
     * @param requiredField if true, add this property name to the "required" array
     * @return this schema, for chaining
     */
    PerplexityJsonSchema property(String name, PerplexityJsonSchema schema, boolean requiredField);

    /**
     * For array schemas, set the items schema (what each element in the array should look like).
     * @param itemSchema the schema for array items
     * @return this schema, for chaining
     */
    PerplexityJsonSchema items(PerplexityJsonSchema itemSchema);

    /**
     * For string schemas, specify the possible enum values.
     * @param values the allowed string values
     * @return this schema, for chaining
     */
    PerplexityJsonSchema enumValues(String... values);

    /**
     * Mark whether additional properties are allowed in an object schema.
     * By default, additionalProperties is set to false for structured outputs.
     * 
     * @param allowed true to allow additional properties
     * @return this schema, for chaining
     */
    PerplexityJsonSchema additionalProperties(boolean allowed);

    // --- Static factory methods ---

    /**
     * Returns a new object schema (type="object").
     * @return new object schema instance
     */
    static PerplexityJsonSchema objectSchema() {
        return new PerplexityJsonSchemaImpl("object");
    }

    /**
     * Returns a new string schema (type="string") with optional description.
     * @param description optional description for the string field
     * @return new string schema instance
     */
    static PerplexityJsonSchema stringSchema(String description) {
        return new PerplexityJsonSchemaImpl("string").description(description);
    }

    /**
     * Returns a new number schema (type="number") with optional description.
     * @param description optional description for the number field
     * @return new number schema instance
     */
    static PerplexityJsonSchema numberSchema(String description) {
        return new PerplexityJsonSchemaImpl("number").description(description);
    }

    /**
     * Returns a new boolean schema (type="boolean") with optional description.
     * @param description optional description for the boolean field
     * @return new boolean schema instance
     */
    static PerplexityJsonSchema booleanSchema(String description) {
        return new PerplexityJsonSchemaImpl("boolean").description(description);
    }

    /**
     * Returns a new integer schema (type="integer") with optional description.
     * @param description optional description for the integer field
     * @return new integer schema instance
     */
    static PerplexityJsonSchema integerSchema(String description) {
        return new PerplexityJsonSchemaImpl("integer").description(description);
    }

    /**
     * Returns a new array schema (type="array") with the specified item schema.
     * @param itemsSchema schema definition for array items
     * @return new array schema instance
     */
    static PerplexityJsonSchema arraySchema(PerplexityJsonSchema itemsSchema) {
        return new PerplexityJsonSchemaImpl("array").items(itemsSchema);
    }

    /**
     * Returns a new string schema with an enum constraint.
     * The schema type is "string" and only the listed values are allowed.
     * 
     * @param description optional description for the enum field
     * @param enumValues allowed string values
     * @return new enum schema instance
     */
    static PerplexityJsonSchema enumSchema(String description, String... enumValues) {
        return new PerplexityJsonSchemaImpl("string")
                .description(description)
                .enumValues(enumValues);
    }

    /**
     * Returns a new "anyOf" schema allowing multiple type alternatives.
     * <p>
     * <b>Example usage:</b>
     * <pre>
     * PerplexityJsonSchema.anyOf(
     *    PerplexityJsonSchema.stringSchema("String value"),
     *    PerplexityJsonSchema.numberSchema("Numeric value")
     * );
     * </pre>
     * 
     * @param variants schema alternatives
     * @return new anyOf schema instance
     */
    static PerplexityJsonSchema anyOf(PerplexityJsonSchema... variants) {
        PerplexityJsonSchemaImpl schema = new PerplexityJsonSchemaImpl(null);
        schema.setAnyOfMode(true);
        for (PerplexityJsonSchema variant : variants) {
            schema.getAnyOfSchemas().put(variant.toJson());
        }
        return schema;
    }
}