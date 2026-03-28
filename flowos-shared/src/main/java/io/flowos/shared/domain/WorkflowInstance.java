package io.flowos.shared.domain;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Data @Builder
public class WorkflowInstance {
    private UUID id;
    private UUID tenantId;
    private String templateId;
    private String status;
    private Map<String, Object> config;
    private Instant createdAt;
    private Instant updatedAt;
}
