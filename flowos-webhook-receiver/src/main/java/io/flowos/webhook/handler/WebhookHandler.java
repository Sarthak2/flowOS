package io.flowos.webhook.handler;

import reactor.core.publisher.Mono;

/**
 * Strategy interface for provider-specific webhook processing.
 */
public interface WebhookHandler {

    String getProvider();

    /**
     * Validate signature, normalise payload, persist WebhookEventEntity,
     * then publish to Temporal or Redis Stream.
     */
    Mono<Void> handle(String rawPayload, String eventId);
}
