package io.flowos.shared.connector;

import java.time.Instant;
import java.util.Map;

public record NormalisedEvent(
    String type,
    ContactInfo contact,
    Map<String, Object> data,
    Object raw,
    Instant timestamp,
    String externalEventId
) {
    public record ContactInfo(String firstName, String lastName, String email, String phone) {}
}
