package io.flowos.api.security;

import io.flowos.db.config.TenantContextInterceptor;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

/**
 * WebFilter that reads the authenticated JwtUser's tenantId and sets
 * it in the reactive context for RLS enforcement on every DB call.
 * Must run AFTER JwtAuthFilter in the filter chain.
 */
@Component
public class TenantContextFilter implements WebFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        return ReactiveSecurityContextHolder.getContext()
                .map(SecurityContext::getAuthentication)
                .filter(auth -> auth != null && auth.getPrincipal() instanceof JwtUser)
                .cast(org.springframework.security.core.Authentication.class)
                .flatMap(auth -> {
                    JwtUser user = (JwtUser) auth.getPrincipal();
                    return TenantContextInterceptor.setTenantId(user.tenantIdString())
                            .then(chain.filter(exchange));
                })
                .switchIfEmpty(chain.filter(exchange));
    }
}
