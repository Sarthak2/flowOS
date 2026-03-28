package io.flowos.api.controller;

import io.flowos.api.security.JwtUser;
import io.flowos.api.service.WorkflowService;
import io.flowos.shared.dto.response.WorkflowCatalogResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

// Stub — full implementation in Sessions 6/8
@RestController
@RequestMapping("/api/v1/workflows")
@RequiredArgsConstructor
public class WorkflowController {

    private final WorkflowService service;

    @GetMapping
    public Flux<WorkflowCatalogResponse> list(@AuthenticationPrincipal JwtUser user) {
        return service.listForTenant(user.tenantId());
    }

    @PostMapping("/{instanceId}/activate")
    public Mono<Void> activate(
            @AuthenticationPrincipal JwtUser user,
            @PathVariable UUID instanceId) {
        return service.activate(user.tenantId(), instanceId);
    }

    @PostMapping("/{instanceId}/deactivate")
    public Mono<Void> deactivate(
            @AuthenticationPrincipal JwtUser user,
            @PathVariable UUID instanceId) {
        return service.deactivate(user.tenantId(), instanceId);
    }
}
