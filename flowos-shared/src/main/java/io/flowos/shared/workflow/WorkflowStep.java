package io.flowos.shared.workflow;

import java.util.List;
import java.util.Map;

public record WorkflowStep(
    String id,
    String type,
    String channel,
    String delay,
    String templateKey,
    List<Map<String, Object>> conditions,
    Map<String, Object> metadata
) {}
