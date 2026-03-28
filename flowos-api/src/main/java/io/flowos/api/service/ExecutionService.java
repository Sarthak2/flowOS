package io.flowos.api.service;

import io.flowos.shared.dto.response.ExecutionLogResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.UUID;

// Stub — full implementation in Session 8
@Service
public class ExecutionService {

    public Flux<ExecutionLogResponse> listForTenant(UUID tenantId, UUID workflowInstanceId) {
        return Flux.empty();
    }
}
