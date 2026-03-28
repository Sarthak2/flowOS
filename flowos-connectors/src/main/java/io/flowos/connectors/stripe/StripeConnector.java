package io.flowos.connectors.stripe;

import io.flowos.connectors.shared.CircuitBreaker;
import io.flowos.connectors.shared.RateLimiter;
import io.flowos.shared.connector.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Stripe connector — fetch invoices, payment intents; handle payment webhooks.
 * provider slug: "stripe"
 */
@Component
@RequiredArgsConstructor
public class StripeConnector implements FlowConnector {

    private final CircuitBreaker circuitBreaker;
    private final RateLimiter rateLimiter;

    @Override
    public String getProvider() {
        return "stripe";
    }

    @Override
    public String getCategory() {
        return "payments";
    }

    @Override
    public Mono<SendResult> send(ChannelType channel, MessagePayload payload) {
        // Stripe doesn't send messages — not applicable
        return Mono.empty();
    }

    @Override
    public Flux<Object> fetch(ResourceType resource, QueryParams query) {
        // Stub — Session 7: list invoices / payment intents via Stripe SDK
        return Flux.empty();
    }

    @Override
    public Mono<Object> create(ResourceType resource, Object data) {
        // Stub — Session 7: create PaymentIntent / Invoice
        return Mono.empty();
    }

    @Override
    public Mono<Object> update(ResourceType resource, String id, Object data) {
        return Mono.empty();
    }

    @Override
    public Mono<WebhookSubscription> subscribe(String event, String webhookUrl) {
        // Stub — Session 9: Stripe webhook endpoints API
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
        // Stripe uses static secret keys — no refresh needed
        return Mono.empty();
    }

    @Override
    public NormalisedEvent normaliseEvent(Object rawPayload, String eventType) {
        // Stub — Session 9: map Stripe Event to NormalisedEvent
        return NormalisedEvent.builder().eventType(eventType).build();
    }
}
