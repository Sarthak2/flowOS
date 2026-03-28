package io.flowos.api.controller;

import io.flowos.api.security.JwtUser;
import io.flowos.api.service.IntegrationService;
import io.flowos.shared.domain.Integration;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

// Stub — full implementation in Sessions 7
@RestController
@RequestMapping("/api/v1/integrations")
@RequiredArgsConstructor
public class IntegrationController {

    private final IntegrationService service;

    @GetMapping
    public Flux<Integration> list(@AuthenticationPrincipal JwtUser user) {
        return service.listForTenant(user.tenantId());
    }

    @DeleteMapping("/{integrationId}")
    public Mono<Void> disconnect(
            @AuthenticationPrincipal JwtUser user,
            @PathVariable UUID integrationId) {
        return service.disconnect(user.tenantId(), integrationId);
    }
}
