package io.flowos.api.controller;

import io.flowos.api.security.JwtUser;
import io.flowos.api.service.ExecutionService;
import io.flowos.shared.dto.response.ExecutionLogResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.UUID;

// Stub — full implementation in Session 8
@RestController
@RequestMapping("/api/v1/executions")
@RequiredArgsConstructor
public class ExecutionController {

    private final ExecutionService service;

    @GetMapping
    public Flux<ExecutionLogResponse> list(
            @AuthenticationPrincipal JwtUser user,
            @RequestParam(required = false) UUID workflowInstanceId) {
        return service.listForTenant(user.tenantId(), workflowInstanceId);
    }
}
