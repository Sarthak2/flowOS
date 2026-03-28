package io.flowos.worker.activity;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Component;

// Stub — Session 8/10: uses HINCRBY on Redis hash key analytics:{tenantId}:{date}
@Component
@RequiredArgsConstructor
public class AnalyticsActivityImpl implements AnalyticsActivity {

    private final ReactiveRedisTemplate<String, String> redisTemplate;

    @Override
    public void recordSent(String tenantId, String instanceId, String executionId) {
        // Session 10: HINCRBY analytics:{tenantId}:{today} sent 1
    }

    @Override
    public void recordDelivered(String tenantId, String instanceId, String executionId) {
        // Session 10: HINCRBY analytics:{tenantId}:{today} delivered 1
    }

    @Override
    public void recordFailed(String tenantId, String instanceId, String executionId, String reason) {
        // Session 10: HINCRBY analytics:{tenantId}:{today} failed 1
    }
}
