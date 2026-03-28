package io.flowos.connectors.googlebusiness;

import io.flowos.connectors.shared.CircuitBreaker;
import io.flowos.connectors.shared.RateLimiter;
import io.flowos.shared.connector.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Google Business Profile connector — fetch reviews, post replies.
 * provider slug: "google_business"
 */
@Component
@RequiredArgsConstructor
public class GoogleBusinessConnector implements FlowConnector {

    private final CircuitBreaker circuitBreaker;
    private final RateLimiter rateLimiter;

    @Override
    public String getProvider() {
        return "google_business";
    }

    @Override
    public String getCategory() {
        return "reviews";
    }

    @Override
    public Mono<SendResult> send(ChannelType channel, MessagePayload payload) {
        // Stub — Session 7: post review reply via My Business API
        return Mono.empty();
    }

    @Override
    public Flux<Object> fetch(ResourceType resource, QueryParams query) {
        // Stub — Session 7: fetch reviews via accounts.locations.reviews.list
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
        return Mono.empty();
    }

    @Override
    public NormalisedEvent normaliseEvent(Object rawPayload, String eventType) {
        return NormalisedEvent.builder().eventType(eventType).build();
    }
}
