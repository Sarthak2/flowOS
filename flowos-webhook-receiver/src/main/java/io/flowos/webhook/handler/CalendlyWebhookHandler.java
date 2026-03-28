package io.flowos.webhook.handler;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

// Stub — Session 9
@Component
@RequiredArgsConstructor
public class CalendlyWebhookHandler implements WebhookHandler {

    @Override
    public String getProvider() {
        return "calendly";
    }

    @Override
    public Mono<Void> handle(String rawPayload, String eventId) {
        // Stub — Session 9: verify Calendly webhook signature, normalise, signal Temporal
        return Mono.empty();
    }
}
