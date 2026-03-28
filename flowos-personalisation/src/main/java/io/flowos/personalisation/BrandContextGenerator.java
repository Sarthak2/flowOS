package io.flowos.personalisation;

import io.flowos.shared.domain.BrandProfile;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.Map;

/**
 * Assembles brand context map from BrandProfile for use in prompt building.
 * Merges static brand answers with dynamic runtime variables (contact name, appointment time, etc.).
 */
@Component
@RequiredArgsConstructor
public class BrandContextGenerator {

    /**
     * Build a context map from the brand profile that can be merged with
     * runtime variables before rendering a prompt or message template.
     */
    public Map<String, Object> generate(BrandProfile profile) {
        // Stub — Session 5: extract business name, tone, services, location from profile
        return Map.of(
                "businessName", profile.getBusinessName() != null ? profile.getBusinessName() : "",
                "tone", "friendly"
        );
    }

    /**
     * Async version that fetches a stored brand profile by tenantId then generates context.
     */
    public Mono<Map<String, Object>> generateForTenant(String tenantId) {
        // Stub — Session 5: load BrandProfileEntity from DB, map to BrandProfile, call generate()
        return Mono.just(Map.of("businessName", "", "tone", "friendly"));
    }
}
