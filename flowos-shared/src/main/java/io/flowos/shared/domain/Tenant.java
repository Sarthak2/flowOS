package io.flowos.shared.domain;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;
import java.util.UUID;

@Data @Builder
public class Tenant {
    private UUID id;
    private String businessName;
    private String subscriptionTier;
    private UUID parentTenantId;
    private Instant createdAt;
    private Instant updatedAt;
}
