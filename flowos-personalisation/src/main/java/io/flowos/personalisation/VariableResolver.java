package io.flowos.personalisation;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Resolves {{variable}} placeholders in template strings against a context map.
 * Unresolved variables are left in place (for debugging) or replaced with empty string.
 */
@Component
public class VariableResolver {

    private static final Pattern PLACEHOLDER = Pattern.compile("\\{\\{(\\w+)\\}\\}");

    /**
     * Replace all {{key}} tokens in text with values from the context map.
     * Missing keys are replaced with an empty string.
     */
    public String resolve(String text, Map<String, Object> context) {
        // Stub — Session 6: full implementation
        Matcher matcher = PLACEHOLDER.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (matcher.find()) {
            String key = matcher.group(1);
            Object value = context.getOrDefault(key, "");
            matcher.appendReplacement(sb, Matcher.quoteReplacement(value.toString()));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    /**
     * Extract all variable names referenced in a template string.
     */
    public java.util.Set<String> extractVariables(String text) {
        java.util.Set<String> vars = new java.util.LinkedHashSet<>();
        Matcher matcher = PLACEHOLDER.matcher(text);
        while (matcher.find()) {
            vars.add(matcher.group(1));
        }
        return vars;
    }
}
