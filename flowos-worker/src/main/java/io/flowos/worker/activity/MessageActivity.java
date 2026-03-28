package io.flowos.worker.activity;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

import java.util.Map;

@ActivityInterface
public interface MessageActivity {

    /**
     * Send a message for a specific workflow step.
     * Idempotency key: {tenantId}:{instanceId}:{executionId}:{stepId}
     */
    @ActivityMethod
    String send(String tenantId, String instanceId, String executionId, String stepId,
                Map<String, Object> payload);
}
