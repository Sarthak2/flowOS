package io.flowos.worker.config;

import io.flowos.worker.activity.MessageActivityImpl;
import io.flowos.worker.activity.ContactActivityImpl;
import io.flowos.worker.activity.AnalyticsActivityImpl;
import io.flowos.worker.activity.IntegrationActivityImpl;
import io.flowos.worker.workflow.*;
import io.temporal.client.WorkflowClient;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import io.temporal.worker.WorkerOptions;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class TemporalWorkerConfig {

    private final WorkerProperties props;
    private final MessageActivityImpl messageActivity;
    private final ContactActivityImpl contactActivity;
    private final AnalyticsActivityImpl analyticsActivity;
    private final IntegrationActivityImpl integrationActivity;

    @Bean
    public WorkerFactory workerFactory(WorkflowClient workflowClient) {
        WorkerFactory factory = WorkerFactory.newInstance(workflowClient);

        WorkerOptions workerOptions = WorkerOptions.newBuilder()
                .setMaxConcurrentWorkflowTaskExecutionSize(props.getMaxConcurrentWorkflows())
                .setMaxConcurrentActivityExecutionSize(props.getMaxConcurrentActivities())
                .build();

        // Realtime queue — single-contact trigger workflows
        Worker realtimeWorker = factory.newWorker(props.getRealtimeTaskQueue(), workerOptions);
        registerWorkflowsAndActivities(realtimeWorker);

        // Standard queue
        Worker standardWorker = factory.newWorker(props.getStandardTaskQueue(), workerOptions);
        registerWorkflowsAndActivities(standardWorker);

        // Batch queue — bulk broadcast workflows
        Worker batchWorker = factory.newWorker(props.getBatchTaskQueue(), workerOptions);
        registerWorkflowsAndActivities(batchWorker);

        factory.start();
        return factory;
    }

    private void registerWorkflowsAndActivities(Worker worker) {
        worker.registerWorkflowImplementationTypes(
                AppointmentReminderWorkflowImpl.class,
                ReviewRequestWorkflowImpl.class,
                ReEngagementWorkflowImpl.class,
                WelcomeSeriesWorkflowImpl.class,
                BulkBroadcastWorkflowImpl.class,
                LeadNurtureWorkflowImpl.class
        );
        worker.registerActivitiesImplementations(
                messageActivity,
                contactActivity,
                analyticsActivity,
                integrationActivity
        );
    }
}
