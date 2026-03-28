package io.flowos.personalisation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.util.Map;

/**
 * Generates static audience segments for bulk workflow targeting.
 * E.g.: "all contacts who haven't visited in 30 days", "contacts with upcoming appointments".
 */
@Component
@RequiredArgsConstructor
public class StaticSegmentGenerator {

    /**
     * Generate a segment based on filter criteria.
     * Returns a Flux of contact identifiers (external IDs or internal UUIDs).
     *
     * @param tenantId tenant context
     * @param filters  map of filter key → value (e.g. "daysSinceLastVisit" → 30)
     */
    public Flux<String> generate(String tenantId, Map<String, Object> filters) {
        // Stub — Session 5: query DB with RLS context, apply filters, stream contact IDs
        return Flux.empty();
    }

    /**
     * Count segment size without streaming all IDs (for UI preview).
     */
    public reactor.core.publisher.Mono<Long> count(String tenantId, Map<String, Object> filters) {
        // Stub — Session 5
        return reactor.core.publisher.Mono.just(0L);
    }
}
