package io.flowos.connectors.twilio;

import io.flowos.connectors.shared.CircuitBreaker;
import io.flowos.connectors.shared.RateLimiter;
import io.flowos.shared.connector.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Twilio connector — send SMS and WhatsApp messages.
 * provider slug: "twilio"
 */
@Component
@RequiredArgsConstructor
public class TwilioConnector implements FlowConnector {

    private final CircuitBreaker circuitBreaker;
    private final RateLimiter rateLimiter;

    @Override
    public String getProvider() {
        return "twilio";
    }

    @Override
    public String getCategory() {
        return "messaging";
    }

    @Override
    public Mono<SendResult> send(ChannelType channel, MessagePayload payload) {
        // Stub — Session 7: call Twilio Messages API; prefix "whatsapp:" for WhatsApp
        return Mono.just(SendResult.builder()
                .success(true)
                .externalId("stub-sid")
                .build());
    }

    @Override
    public Flux<Object> fetch(ResourceType resource, QueryParams query) {
        return Flux.empty();
    }

    @Override
    public Mono<Object> create(ResourceType resource, Object data) {
        return Mono.empty();
    }

    @Override
    public Mono<Object> update(ResourceType resource, String id, Object data) {
        return Mono.empty();
    }

    @Override
    public Mono<WebhookSubscription> subscribe(String event, String webhookUrl) {
        return Mono.empty();
    }

    @Override
    public Mono<Void> unsubscribe(String webhookId) {
        return Mono.empty();
    }

    @Override
    public Mono<ConnectionStatus> healthCheck() {
        return Mono.just(ConnectionStatus.builder().connected(true).build());
    }

    @Override
    public Mono<TokenRefreshResult> refreshCredentials(String refreshToken) {
        // Twilio uses static API keys — no refresh needed
        return Mono.empty();
    }

    @Override
    public NormalisedEvent normaliseEvent(Object rawPayload, String eventType) {
        return NormalisedEvent.builder().eventType(eventType).build();
    }
}
