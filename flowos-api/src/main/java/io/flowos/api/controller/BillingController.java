package io.flowos.api.controller;

import io.flowos.api.security.JwtUser;
import io.flowos.api.service.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

// Stub — full implementation in Session 11
@RestController
@RequestMapping("/api/v1/billing")
@RequiredArgsConstructor
public class BillingController {

    private final BillingService service;

    @PostMapping("/checkout")
    public Mono<Map<String, String>> createCheckout(
            @AuthenticationPrincipal JwtUser user,
            @RequestBody Map<String, String> body) {
        return service.createCheckoutSession(user.tenantId(), body.get("priceId"));
    }

    @PostMapping("/portal")
    public Mono<Map<String, String>> createPortal(@AuthenticationPrincipal JwtUser user) {
        return service.createPortalSession(user.tenantId());
    }

    @PostMapping("/webhook")
    public Mono<ResponseEntity<Void>> stripeWebhook(
            @RequestBody String payload,
            @RequestHeader("Stripe-Signature") String signature) {
        return service.handleWebhook(payload, signature)
                .thenReturn(ResponseEntity.<Void>ok().build());
    }
}
