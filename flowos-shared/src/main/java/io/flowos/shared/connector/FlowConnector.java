package io.flowos.shared.connector;

import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

/**
 * Normalised interface implemented by every integration connector.
 * The execution engine never calls third-party APIs directly — always via this interface.
 * Every implementation must wrap calls with CircuitBreaker and RateLimiter.
 */
public interface FlowConnector {

    String getProvider();

    String getCategory();

    /**
     * Send a message. MUST use idempotencyKey from payload to prevent duplicate sends.
     * Format: {tenantId}:{instanceId}:{executionId}:{stepId}
     */
    Mono<SendResult> send(ChannelType channel, MessagePayload payload);

    Flux<Object> fetch(ResourceType resource, QueryParams query);

    Mono<Object> create(ResourceType resource, Object data);

    Mono<Object> update(ResourceType resource, String id, Object data);

    Mono<WebhookSubscription> subscribe(String event, String webhookUrl);

    Mono<Void> unsubscribe(String webhookId);

    Mono<ConnectionStatus> healthCheck();

    Mono<TokenRefreshResult> refreshCredentials(String refreshToken);

    NormalisedEvent normaliseEvent(Object rawPayload, String eventType);
}
