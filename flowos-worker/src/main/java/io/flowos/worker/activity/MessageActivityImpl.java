package io.flowos.worker.activity;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

// Stub — Session 8: resolve connector, build MessagePayload, call FlowConnector.send()
@Component
@RequiredArgsConstructor
public class MessageActivityImpl implements MessageActivity {

    @Override
    public String send(String tenantId, String instanceId, String executionId, String stepId,
                       Map<String, Object> payload) {
        // Idempotency key: tenantId:instanceId:executionId:stepId
        String idempotencyKey = String.join(":", tenantId, instanceId, executionId, stepId);
        // TODO Session 8: check idempotency, resolve connector, send, persist ExecutionLog
        return "stub-external-id";
    }
}
