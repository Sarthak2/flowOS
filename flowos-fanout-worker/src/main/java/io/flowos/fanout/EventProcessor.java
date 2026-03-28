package io.flowos.fanout;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Reads bulk broadcast events from the Redis Stream (key: stream:fanout)
 * and fans out one Temporal workflow execution per contact.
 *
 * Redis Stream entry format:
 *   tenantId, instanceId, executionId, contactIds (JSON array)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class EventProcessor {

    private static final String STREAM_KEY = "stream:fanout";
    private static final String CONSUMER_GROUP = "fanout-workers";
    private static final String CONSUMER_NAME = "fanout-worker-1";

    private final ReactiveRedisTemplate<String, String> redisTemplate;
    private final WorkflowClient workflowClient;

    /**
     * Poll Redis Stream and fan out Temporal workflow starts.
     * Session 8: replace with XREADGROUP loop + acknowledgement.
     */
    @Scheduled(fixedDelay = 1000)
    public void poll() {
        // Stub — Session 8:
        // 1. XREADGROUP GROUP fanout-workers fanout-worker-1 COUNT 100 BLOCK 0 STREAMS stream:fanout >
        // 2. For each message: parse contactIds, start BulkBroadcastWorkflow per contact
        // 3. XACK stream:fanout fanout-workers {messageId}
    }
}
