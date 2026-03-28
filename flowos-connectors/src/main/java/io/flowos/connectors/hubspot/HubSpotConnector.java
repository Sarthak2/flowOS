package io.flowos.connectors.hubspot;

import io.flowos.connectors.shared.CircuitBreaker;
import io.flowos.connectors.shared.RateLimiter;
import io.flowos.shared.connector.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * HubSpot CRM connector — contacts, deals, timeline events.
 * provider slug: "hubspot"
 */
@Component
@RequiredArgsConstructor
public class HubSpotConnector implements FlowConnector {

    private final CircuitBreaker circuitBreaker;
    private final RateLimiter rateLimiter;
    private final WebClient.Builder webClientBuilder;

    @Override
    public String getProvider() {
        return "hubspot";
    }

    @Override
    public String getCategory() {
        return "crm";
    }

    @Override
    public Mono<SendResult> send(ChannelType channel, MessagePayload payload) {
        // HubSpot doesn't send messages — not applicable
        return Mono.empty();
    }

    @Override
    public Flux<Object> fetch(ResourceType resource, QueryParams query) {
        // Stub — Session 7: GET /crm/v3/objects/contacts with cursor pagination
        return Flux.empty();
    }

    @Override
    public Mono<Object> create(ResourceType resource, Object data) {
        // Stub — Session 7: POST /crm/v3/objects/{objectType}
        return Mono.empty();
    }

    @Override
    public Mono<Object> update(ResourceType resource, String id, Object data) {
        // Stub — Session 7: PATCH /crm/v3/objects/{objectType}/{objectId}
        return Mono.empty();
    }

    @Override
    public Mono<WebhookSubscription> subscribe(String event, String webhookUrl) {
        // Stub — Session 9: HubSpot webhook subscriptions API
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
        // Stub — Session 7: exchange via HubSpot OAuth token endpoint
        return Mono.empty();
    }

    @Override
    public NormalisedEvent normaliseEvent(Object rawPayload, String eventType) {
        return NormalisedEvent.builder().eventType(eventType).build();
    }
}
