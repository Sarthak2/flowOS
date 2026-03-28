package io.flowos.db.config;

import reactor.core.publisher.Mono;

/**
 * Sets PostgreSQL app.tenant_id for every R2DBC connection.
 * This activates Row Level Security — without this, RLS does not work.
 * Full implementation in Session 2.
 */
public class TenantContextInterceptor {

    public static Mono<Void> setTenantId(String tenantId) {
        // Stub — executes: SET LOCAL app.tenant_id = '{tenantId}' — Session 2
        return Mono.empty();
    }
}
