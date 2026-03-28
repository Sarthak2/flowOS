package io.flowos.api.service;

import io.flowos.shared.domain.Integration;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

// Stub — full implementation in Session 7
@Service
public class IntegrationService {

    public Flux<Integration> listForTenant(UUID tenantId) {
        return Flux.empty();
    }

    public Mono<Void> disconnect(UUID tenantId, UUID integrationId) {
        return Mono.empty();
    }
}
