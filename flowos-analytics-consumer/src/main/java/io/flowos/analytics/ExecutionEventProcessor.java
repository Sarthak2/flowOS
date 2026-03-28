package io.flowos.analytics;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Reads execution events from Redis Stream (stream:analytics) and increments
 * Redis HASH counters per tenant per day.
 *
 * Hash key: analytics:{tenantId}:{yyyy-MM-dd}
 * Fields: sent, delivered, failed, opened, clicked
 *
 * Dashboard reads via HGETALL — zero DB queries required.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ExecutionEventProcessor {

    private static final String STREAM_KEY = "stream:analytics";
    private static final String CONSUMER_GROUP = "analytics-consumers";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final ReactiveRedisTemplate<String, String> redisTemplate;

    @Scheduled(fixedDelay = 500)
    public void process() {
        // Stub — Session 10:
        // 1. XREADGROUP from stream:analytics
        // 2. Parse event: {tenantId, eventType, instanceId, executionId}
        // 3. HINCRBY analytics:{tenantId}:{today} {eventType} 1
        // 4. XACK
    }

    private String analyticsKey(String tenantId) {
        return "analytics:" + tenantId + ":" + LocalDate.now().format(DATE_FMT);
    }
}
