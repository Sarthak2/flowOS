package io.flowos.worker.workflow;

import io.flowos.worker.activity.AnalyticsActivity;
import io.flowos.worker.activity.MessageActivity;
import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;

import java.time.Duration;
import java.util.Map;

// Stub — Session 8 (follows same Temporal determinism rules as AppointmentReminderWorkflowImpl)
public class BulkBroadcastWorkflowImpl implements BulkBroadcastWorkflow {

    private final MessageActivity messageActivity = Workflow.newActivityStub(
            MessageActivity.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofSeconds(30))
                    .build());

    private final AnalyticsActivity analyticsActivity = Workflow.newActivityStub(
            AnalyticsActivity.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofSeconds(10))
                    .build());

    @Override
    public void execute(String tenantId, String instanceId, String executionId, Map<String, Object> payload) {
        // Stub — Session 8
    }
}
