package io.flowos.shared.connector;

import java.time.Instant;

public record TokenRefreshResult(String accessToken, Instant expiresAt) {}
