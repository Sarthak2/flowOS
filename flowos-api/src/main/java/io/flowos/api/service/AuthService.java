package io.flowos.api.service;

import io.flowos.shared.dto.request.LoginRequest;
import io.flowos.shared.dto.request.SignupRequest;
import io.flowos.shared.dto.response.AuthResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

// Stub — full implementation in Session 4
@Service
public class AuthService {

    public Mono<AuthResponse> signup(SignupRequest request) {
        return Mono.empty();
    }

    public Mono<AuthResponse> login(LoginRequest request) {
        return Mono.empty();
    }

    public Mono<AuthResponse> refresh(String refreshToken) {
        return Mono.empty();
    }

    public Mono<Void> logout(String refreshToken) {
        return Mono.empty();
    }
}
