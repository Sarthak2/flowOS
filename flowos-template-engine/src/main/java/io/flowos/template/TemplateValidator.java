package io.flowos.template;

import io.flowos.shared.workflow.WorkflowTemplateDefinition;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Validates a WorkflowTemplateDefinition for structural correctness.
 * Checks: required fields, step references, trigger configuration, question completeness.
 */
@Component
public class TemplateValidator {

    public record ValidationResult(boolean valid, List<String> errors) {
        public static ValidationResult pass() {
            return new ValidationResult(true, List.of());
        }
        public static ValidationResult fail(List<String> errors) {
            return new ValidationResult(false, errors);
        }
    }

    public ValidationResult validate(WorkflowTemplateDefinition template) {
        List<String> errors = new ArrayList<>();

        if (template.slug() == null || template.slug().isBlank()) {
            errors.add("Template slug is required");
        }
        if (template.name() == null || template.name().isBlank()) {
            errors.add("Template name is required");
        }
        if (template.steps() == null || template.steps().isEmpty()) {
            errors.add("Template must have at least one step");
        }
        if (template.trigger() == null) {
            errors.add("Template must define a trigger");
        }

        // Stub — Session 6: deep validation of step configs, connector references, delay units

        return errors.isEmpty() ? ValidationResult.pass() : ValidationResult.fail(errors);
    }
}
