package io.flowos.worker.activity;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

import java.util.Map;

@ActivityInterface
public interface ContactActivity {

    @ActivityMethod
    Map<String, Object> fetchContact(String tenantId, String contactId);

    @ActivityMethod
    void updateContactLastContacted(String tenantId, String contactId, long epochMillis);
}
