package io.flowos.connectors.shared;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.time.Duration;

/**
 * Redis-backed circuit breaker with three states: CLOSED, OPEN, HALF_OPEN.
 * Key pattern: circuit:{provider} → state string
 * Opens after 5 consecutive failures, half-opens after 60s cooldown.
 */
@Component
@RequiredArgsConstructor
public class CircuitBreaker {

    private static final int FAILURE_THRESHOLD = 5;
    private static final Duration OPEN_DURATION = Duration.ofSeconds(60);
    private static final String KEY_PREFIX = "circuit:";

    private final ReactiveRedisTemplate<String, String> redisTemplate;

    public Mono<CircuitBreakerState> getState(String provider) {
        // Stub — Session 7: read Redis key and return state
        return Mono.just(CircuitBreakerState.CLOSED);
    }

    public Mono<Void> recordSuccess(String provider) {
        // Stub — Session 7: reset failure counter, transition HALF_OPEN → CLOSED
        return Mono.empty();
    }

    public Mono<Void> recordFailure(String provider) {
        // Stub — Session 7: increment failure counter, open circuit if >= threshold
        return Mono.empty();
    }

    public Mono<Boolean> allowRequest(String provider) {
        return getState(provider).map(state -> state != CircuitBreakerState.OPEN);
    }
}
