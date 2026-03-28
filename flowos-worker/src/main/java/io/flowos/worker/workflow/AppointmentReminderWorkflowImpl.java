package io.flowos.worker.workflow;

import io.flowos.worker.activity.AnalyticsActivity;
import io.flowos.worker.activity.MessageActivity;
import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;
import java.util.Map;

/**
 * Appointment reminder workflow — sends reminder N hours/days before appointment.
 *
 * TEMPORAL DETERMINISM RULES (must never be violated in this class):
 * - NEVER call new Date() or System.currentTimeMillis() — use Workflow.currentTimeMillis()
 * - NEVER call Thread.sleep() — use Workflow.sleep(Duration)
 * - NEVER make HTTP calls directly — delegate to Activities
 * - NEVER access mutable global state
 * - NEVER use non-deterministic collections (HashMap is OK, TreeMap preferred for iteration)
 * - NEVER throw checked exceptions from workflow code — wrap in ApplicationFailure
 * - All side effects (DB writes, sends, S3 uploads) MUST be in Activities
 */
public class AppointmentReminderWorkflowImpl implements AppointmentReminderWorkflow {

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
        // Stub — Session 8: full appointment reminder flow
        // 1. Fetch appointment details via ContactActivity
        // 2. Compute delay until (appointmentTime - reminderOffset)
        // 3. Workflow.sleep(delay) — deterministic sleep
        // 4. messageActivity.send(tenantId, instanceId, executionId, stepId, payload)
        // 5. analyticsActivity.recordSent(tenantId, instanceId, executionId)
    }
}
