package io.flowos.jobs;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Nightly job (02:00 UTC) that computes the best_send_hour per tenant
 * by analysing open/click rates by hour from the past 30 days of Redis analytics data.
 * Result stored in Redis: send_time:{tenantId} → best hour (0–23)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SendTimeOptimiserJob {

    private final ReactiveRedisTemplate<String, String> redisTemplate;

    @Scheduled(cron = "0 0 2 * * *", zone = "UTC")
    public void optimise() {
        // Stub — Session 11:
        // 1. For each active tenant, HGETALL analytics:{tenantId}:{date} for past 30 days
        // 2. Aggregate open rates by hour_of_day
        // 3. SET send_time:{tenantId} {bestHour} EX 86400
        log.info("SendTimeOptimiserJob running — stub");
    }
}
