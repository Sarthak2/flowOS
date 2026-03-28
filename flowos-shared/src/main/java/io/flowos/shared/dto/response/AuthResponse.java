package io.flowos.shared.dto.response;

import java.util.UUID;

public record AuthResponse(
    String accessToken,
    String refreshToken,
    UserInfo user
) {
    public record UserInfo(UUID id, String email, UUID tenantId) {}
}
