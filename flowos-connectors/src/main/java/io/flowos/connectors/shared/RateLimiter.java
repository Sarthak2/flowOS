package io.flowos.connectors.shared;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.time.Duration;

/**
 * Token-bucket rate limiter backed by Redis.
 * Key pattern: ratelimit:{provider}:{tenantId} → token count
 */
@Component
@RequiredArgsConstructor
public class RateLimiter {

    private static final String KEY_PREFIX = "ratelimit:";

    private final ReactiveRedisTemplate<String, String> redisTemplate;

    /**
     * Attempt to consume one token for the given provider + tenant.
     *
     * @return Mono<Boolean> true if allowed, false if rate limited
     */
    public Mono<Boolean> tryAcquire(String provider, String tenantId) {
        // Stub — Session 7: token bucket algorithm via Redis DECR + TTL
        return Mono.just(true);
    }

    /**
     * Refill tokens for a provider/tenant bucket (called on schedule or lazily).
     */
    public Mono<Void> refill(String provider, String tenantId, int tokens, Duration window) {
        // Stub — Session 7
        return Mono.empty();
    }
}
