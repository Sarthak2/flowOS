package io.flowos.connectors.gmail;

import io.flowos.connectors.shared.CircuitBreaker;
import io.flowos.connectors.shared.RateLimiter;
import io.flowos.shared.connector.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Gmail connector — send transactional emails via Gmail API (OAuth2).
 * provider slug: "gmail"
 */
@Component
@RequiredArgsConstructor
public class GmailConnector implements FlowConnector {

    private final CircuitBreaker circuitBreaker;
    private final RateLimiter rateLimiter;

    @Override
    public String getProvider() {
        return "gmail";
    }

    @Override
    public String getCategory() {
        return "email";
    }

    @Override
    public Mono<SendResult> send(ChannelType channel, MessagePayload payload) {
        // Stub — Session 7: build RFC 2822 message, call Gmail API users.messages.send
        return Mono.just(SendResult.builder()
                .success(true)
                .externalId("stub-message-id")
                .build());
    }

    @Override
    public Flux<Object> fetch(ResourceType resource, QueryParams query) {
        // Stub — Session 7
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
        // Gmail uses Gmail Push Notifications (Cloud Pub/Sub) — stub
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
        // Stub — Session 7: exchange refresh token via Google OAuth2 token endpoint
        return Mono.empty();
    }

    @Override
    public NormalisedEvent normaliseEvent(Object rawPayload, String eventType) {
        // Stub — Session 9
        return NormalisedEvent.builder().eventType(eventType).build();
    }
}
