package io.flowos.shared.domain;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Data @Builder
public class ExecutionLog {
    private UUID id;
    private UUID tenantId;
    private UUID instanceId;
    private String temporalRunId;
    private String status;
    private UUID contactId;
    private Instant startedAt;
    private Instant completedAt;
    private String error;
    private Map<String, Object> metadata;
}
