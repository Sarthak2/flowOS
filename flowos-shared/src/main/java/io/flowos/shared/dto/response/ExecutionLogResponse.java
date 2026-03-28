package io.flowos.shared.dto.response;

import java.time.Instant;
import java.util.UUID;

public record ExecutionLogResponse(
    UUID id,
    String status,
    String workflowName,
    Instant startedAt,
    Instant completedAt,
    String error
) {}
