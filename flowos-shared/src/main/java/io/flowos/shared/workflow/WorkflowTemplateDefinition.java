package io.flowos.shared.workflow;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Java record mirroring the workflow template JSON schema.
 */
public record WorkflowTemplateDefinition(
    String id,
    String version,
    String name,
    String description,
    @JsonProperty("business_type") String businessType,
    String category,
    @JsonProperty("outcome_headline") String outcomeHeadline,
    List<TriggerDefinition> triggers,
    List<WorkflowStep> steps,
    @JsonProperty("onboarding_questions") List<QuestionDefinition> onboardingQuestions,
    @JsonProperty("required_integrations") List<String> requiredIntegrations,
    @JsonProperty("optional_integrations") List<String> optionalIntegrations,
    List<String> tags
) {}
