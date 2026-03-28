package io.flowos.api.service;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;

// Stub — full implementation in Session 11
@Service
public class BillingService {

    public Mono<Map<String, String>> createCheckoutSession(UUID tenantId, String priceId) {
        // Session 11: create Stripe Checkout session, return {url: checkoutUrl}
        return Mono.just(Map.of("url", "https://checkout.stripe.com/stub"));
    }

    public Mono<Map<String, String>> createPortalSession(UUID tenantId) {
        // Session 11: create Stripe Billing Portal session
        return Mono.just(Map.of("url", "https://billing.stripe.com/stub"));
    }

    public Mono<Void> handleWebhook(String payload, String signature) {
        // Session 11: verify Stripe webhook signature, process event (subscription updates etc.)
        return Mono.empty();
    }
}
