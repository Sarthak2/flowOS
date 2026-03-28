package io.flowos.api.service;

import io.flowos.shared.dto.response.WorkflowCatalogResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

// Stub — full implementation in Sessions 6/8
@Service
public class WorkflowService {

    public Flux<WorkflowCatalogResponse> listForTenant(UUID tenantId) {
        return Flux.empty();
    }

    public Mono<Void> activate(UUID tenantId, UUID instanceId) {
        // Session 8: signal Temporal to start workflow execution
        return Mono.empty();
    }

    public Mono<Void> deactivate(UUID tenantId, UUID instanceId) {
        return Mono.empty();
    }
}
