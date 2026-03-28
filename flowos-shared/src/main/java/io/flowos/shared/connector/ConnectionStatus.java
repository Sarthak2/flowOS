package io.flowos.shared.connector;

import java.util.List;

public record ConnectionStatus(
    boolean connected,
    String accountIdentifier,
    String error,
    List<String> scopes
) {}
