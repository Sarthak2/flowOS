package io.flowos.webhook.handler;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

// Stub — Session 9
@Component
@RequiredArgsConstructor
public class GoogleBusinessWebhookHandler implements WebhookHandler {

    @Override
    public String getProvider() {
        return "google_business";
    }

    @Override
    public Mono<Void> handle(String rawPayload, String eventId) {
        // Stub — Session 9: validate Google Pub/Sub push token, normalise review event, signal Temporal
        return Mono.empty();
    }
}
