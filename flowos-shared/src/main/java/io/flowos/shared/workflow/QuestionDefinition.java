package io.flowos.shared.workflow;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record QuestionDefinition(
    String id,
    String type,
    String question,
    List<String> options,
    @JsonProperty("variable_key") String variableKey,
    boolean required,
    String hint
) {}
