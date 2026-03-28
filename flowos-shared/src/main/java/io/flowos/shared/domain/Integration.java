package io.flowos.shared.domain;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Data @Builder
public class Integration {
    private UUID id;
    private UUID tenantId;
    private String provider;
    private String accessToken;
    private String refreshToken;
    private Instant tokenExpiresAt;
    private List<String> scopes;
    private String accountId;
    private Instant connectedAt;
}
