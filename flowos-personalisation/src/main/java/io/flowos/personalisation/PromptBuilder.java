package io.flowos.personalisation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Builds AI prompts by combining brand context with a message template and runtime variables.
 * Prompt structure: system context + user instruction.
 */
@Component
@RequiredArgsConstructor
public class PromptBuilder {

    private final BrandContextGenerator brandContextGenerator;
    private final VariableResolver variableResolver;

    /**
     * Build a full prompt string for AI message generation.
     *
     * @param templateText raw message template with {{variable}} placeholders
     * @param brandContext brand context map from BrandContextGenerator
     * @param runtimeVars  runtime variables (contact name, appointment time, etc.)
     * @return resolved prompt string ready to send to LLM
     */
    public String build(String templateText, Map<String, Object> brandContext, Map<String, Object> runtimeVars) {
        // Stub — Session 6: merge brandContext + runtimeVars, resolve variables, build system+user prompt
        return templateText;
    }

    /**
     * Build system-level prompt that instructs the LLM about brand voice and constraints.
     */
    public String buildSystemPrompt(Map<String, Object> brandContext) {
        // Stub — Session 6
        String businessName = (String) brandContext.getOrDefault("businessName", "the business");
        String tone = (String) brandContext.getOrDefault("tone", "friendly");
        return String.format(
                "You are a helpful assistant for %s. Write in a %s tone. Keep messages concise.",
                businessName, tone
        );
    }
}
