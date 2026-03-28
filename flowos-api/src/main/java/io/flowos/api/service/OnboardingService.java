package io.flowos.api.service;

import io.flowos.shared.dto.request.BrandAnswerRequest;
import io.flowos.shared.dto.request.WorkflowAnswerRequest;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

// Stub — full implementation in Session 5
@Service
public class OnboardingService {

    public Mono<Void> saveBrandAnswers(UUID tenantId, BrandAnswerRequest request) {
        return Mono.empty();
    }

    public Mono<Void> saveWorkflowAnswers(UUID tenantId, WorkflowAnswerRequest request) {
        return Mono.empty();
    }
}
