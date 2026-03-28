package io.flowos.shared.domain;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;
import java.util.UUID;

@Data @Builder
public class BrandProfile {
    private UUID id;
    private UUID tenantId;
    private String businessName;
    private String tagline;
    private String brandVoice;
    private String primaryColour;
    private String secondaryColour;
    private String logoUrl;
    private String websiteUrl;
    private String aiBrandSummary;
    private Instant createdAt;
    private Instant updatedAt;
}
