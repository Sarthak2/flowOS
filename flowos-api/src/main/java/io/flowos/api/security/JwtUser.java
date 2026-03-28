package io.flowos.api.security;

import java.util.UUID;

/**
 * Authenticated principal stored in ReactiveSecurityContextHolder.
 */
public record JwtUser(UUID userId, UUID tenantId) {
    public String tenantIdString() {
        return tenantId.toString();
    }
}
