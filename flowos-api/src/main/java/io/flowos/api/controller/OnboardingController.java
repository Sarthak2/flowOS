package io.flowos.api.controller;

import io.flowos.api.security.JwtUser;
import io.flowos.api.service.OnboardingService;
import io.flowos.shared.dto.request.BrandAnswerRequest;
import io.flowos.shared.dto.request.WorkflowAnswerRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

// Stub — full implementation in Session 5
@RestController
@RequestMapping("/api/v1/onboarding")
@RequiredArgsConstructor
public class OnboardingController {

    private final OnboardingService service;

    @PostMapping("/brand")
    public Mono<Void> submitBrandAnswers(
            @AuthenticationPrincipal JwtUser user,
            @Valid @RequestBody BrandAnswerRequest request) {
        return service.saveBrandAnswers(user.tenantId(), request);
    }

    @PostMapping("/workflow")
    public Mono<Void> submitWorkflowAnswers(
            @AuthenticationPrincipal JwtUser user,
            @Valid @RequestBody WorkflowAnswerRequest request) {
        return service.saveWorkflowAnswers(user.tenantId(), request);
    }
}
