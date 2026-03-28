package io.flowos.worker.activity;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

// Stub — Session 8
@Component
@RequiredArgsConstructor
public class ContactActivityImpl implements ContactActivity {

    @Override
    public Map<String, Object> fetchContact(String tenantId, String contactId) {
        return Map.of("id", contactId, "tenantId", tenantId);
    }

    @Override
    public void updateContactLastContacted(String tenantId, String contactId, long epochMillis) {
        // Stub — Session 8: update WorkflowContactEntity.lastContactedAt
    }
}
