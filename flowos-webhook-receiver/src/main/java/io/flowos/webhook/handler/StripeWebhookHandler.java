package io.flowos.webhook.handler;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

// Stub — Session 9
@Component
@RequiredArgsConstructor
public class StripeWebhookHandler implements WebhookHandler {

    @Override
    public String getProvider() {
        return "stripe";
    }

    @Override
    public Mono<Void> handle(String rawPayload, String eventId) {
        // Stub — Session 9: verify Stripe-Signature HMAC, normalise, persist, signal Temporal
        return Mono.empty();
    }
}
