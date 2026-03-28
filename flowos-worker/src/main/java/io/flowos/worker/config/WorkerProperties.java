package io.flowos.worker.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "flowos.worker")
@Data
public class WorkerProperties {

    /** Temporal task queue for realtime (single-contact) workflows */
    private String realtimeTaskQueue = "realtime";

    /** Temporal task queue for standard workflows */
    private String standardTaskQueue = "standard";

    /** Temporal task queue for batch workflows */
    private String batchTaskQueue = "batch";

    /** Maximum concurrent workflow executions per worker instance */
    private int maxConcurrentWorkflows = 100;

    /** Maximum concurrent activity task executions */
    private int maxConcurrentActivities = 200;

    /** S3 bucket name for PayloadGuard offload (>64KB payloads) */
    private String payloadBucket = "flowos-payloads";
}
