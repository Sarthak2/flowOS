package io.flowos.shared.workflow;

import java.util.List;
import java.util.Map;

public record TriggerDefinition(
    String type,
    String event,
    String cron,
    List<Map<String, Object>> conditions
) {}
