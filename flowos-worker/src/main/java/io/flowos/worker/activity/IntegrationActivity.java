package io.flowos.worker.activity;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

import java.util.List;
import java.util.Map;

@ActivityInterface
public interface IntegrationActivity {

    @ActivityMethod
    List<Map<String, Object>> fetchContacts(String tenantId, String provider, Map<String, Object> query);

    @ActivityMethod
    String refreshToken(String tenantId, String integrationId);
}
