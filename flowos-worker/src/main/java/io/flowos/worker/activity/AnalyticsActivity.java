package io.flowos.worker.activity;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface AnalyticsActivity {

    @ActivityMethod
    void recordSent(String tenantId, String instanceId, String executionId);

    @ActivityMethod
    void recordDelivered(String tenantId, String instanceId, String executionId);

    @ActivityMethod
    void recordFailed(String tenantId, String instanceId, String executionId, String reason);
}
