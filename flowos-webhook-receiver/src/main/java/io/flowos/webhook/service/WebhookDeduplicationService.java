package io.flowos.webhook.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.time.Duration;

/**
 * Redis-backed deduplication for inbound webhook events.
 * Key: webhook:dedup:{provider}:{eventId}  TTL: 24h
 * Falls back to payload hash if no eventId header is present.
 */
@Component
@RequiredArgsConstructor
public class WebhookDeduplicationService {

    private static final String KEY_PREFIX = "webhook:dedup:";
    private static final Duration TTL = Duration.ofHours(24);

    private final ReactiveRedisTemplate<String, String> redisTemplate;

    public Mono<Boolean> isDuplicate(String provider, String eventId, String rawPayload) {
        String key = KEY_PREFIX + provider + ":" + resolveEventId(eventId, rawPayload);
        return redisTemplate.opsForValue()
                .setIfAbsent(key, "1", TTL)
                .map(wasSet -> !wasSet);
    }

    private String resolveEventId(String eventId, String rawPayload) {
        if (eventId != null && !eventId.isBlank()) {
            return eventId;
        }
        return String.valueOf(rawPayload.hashCode());
    }
}
