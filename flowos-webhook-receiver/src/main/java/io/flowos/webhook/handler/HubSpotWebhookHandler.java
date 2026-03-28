package io.flowos.webhook.handler;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

// Stub — Session 9
@Component
@RequiredArgsConstructor
public class HubSpotWebhookHandler implements WebhookHandler {

    @Override
    public String getProvider() {
        return "hubspot";
    }

    @Override
    public Mono<Void> handle(String rawPayload, String eventId) {
        // Stub — Session 9: verify HubSpot X-HubSpot-Signature, normalise, signal Temporal
        return Mono.empty();
    }
}
