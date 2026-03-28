package io.flowos.worker.workflow;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

import java.util.Map;

@WorkflowInterface
public interface AppointmentReminderWorkflow {

    @WorkflowMethod
    void execute(String tenantId, String instanceId, String executionId, Map<String, Object> payload);
}
