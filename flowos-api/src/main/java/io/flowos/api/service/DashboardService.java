package io.flowos.api.service;

import io.flowos.shared.dto.response.DashboardSummaryResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

// Stub — full implementation in Session 10 (reads Redis HGETALL counters, NOT DB queries)
@Service
public class DashboardService {

    public Mono<DashboardSummaryResponse> getSummary(UUID tenantId) {
        return Mono.empty();
    }
}
