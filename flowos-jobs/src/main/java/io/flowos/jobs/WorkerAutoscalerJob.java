package io.flowos.jobs;

import io.temporal.client.WorkflowClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Polls Temporal queue depth every 30s and scales Railway worker replicas
 * up or down based on pending workflow task count thresholds.
 *
 * Scale-up: > 500 pending tasks → add replica
 * Scale-down: < 50 pending tasks for 5 consecutive polls → remove replica
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class WorkerAutoscalerJob {

    private final WorkflowClient workflowClient;

    @Scheduled(fixedDelay = 30_000)
    public void autoscale() {
        // Stub — Session 11:
        // 1. workflowClient.getWorkflowServiceStubs().blockingStub().describeTaskQueue(...)
        // 2. Read pollerInfo.taskQueueStatus.backlogCountHint
        // 3. Call Railway API to set replica count
        log.debug("WorkerAutoscalerJob running — stub");
    }
}
