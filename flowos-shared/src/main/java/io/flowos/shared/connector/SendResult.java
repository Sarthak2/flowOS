package io.flowos.shared.connector;

public record SendResult(
    boolean success,
    String messageId,
    Object providerResponse,
    String error
) {}
