package io.flowos.api.controller;

import io.flowos.api.security.JwtUser;
import io.flowos.api.service.DashboardService;
import io.flowos.shared.dto.response.DashboardSummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

// Stub — full implementation in Session 10
@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping("/summary")
    public Mono<DashboardSummaryResponse> summary(@AuthenticationPrincipal JwtUser user) {
        return service.getSummary(user.tenantId());
    }
}
