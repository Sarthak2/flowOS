package io.flowos.worker.activity;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

// Stub — Session 8
@Component
@RequiredArgsConstructor
public class IntegrationActivityImpl implements IntegrationActivity {

    @Override
    public List<Map<String, Object>> fetchContacts(String tenantId, String provider,
                                                    Map<String, Object> query) {
        // Stub — Session 8: load integration creds from DB, call ConnectorRegistry.get(provider).fetch()
        return List.of();
    }

    @Override
    public String refreshToken(String tenantId, String integrationId) {
        // Stub — Session 8: call FlowConnector.refreshCredentials(), persist updated tokens
        return "stub-new-token";
    }
}
