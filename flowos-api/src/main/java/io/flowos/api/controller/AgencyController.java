package io.flowos.api.controller;

import io.flowos.api.security.JwtUser;
import io.flowos.api.service.AgencyService;
import io.flowos.shared.domain.Tenant;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

// Stub — full implementation in Session 12
@RestController
@RequestMapping("/api/v1/agency")
@RequiredArgsConstructor
public class AgencyController {

    private final AgencyService service;

    @GetMapping("/accounts")
    public Flux<Tenant> listAccounts(@AuthenticationPrincipal JwtUser user) {
        return service.listManagedAccounts(user.tenantId());
    }
}
