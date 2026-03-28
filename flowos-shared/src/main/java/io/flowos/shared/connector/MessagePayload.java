package io.flowos.shared.connector;

import lombok.Builder;
import java.util.List;
import java.util.Map;

/**
 * Payload for sending a message via any connector.
 * idempotencyKey is REQUIRED — format: {tenantId}:{instanceId}:{executionId}:{stepId}
 */
@Builder
public record MessagePayload(
    List<String> to,
    String subject,
    String body,
    String htmlBody,
    String fromName,
    String replyTo,
    String idempotencyKey,
    Map<String, String> metadata
) {}
