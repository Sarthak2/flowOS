package io.flowos.api.service;

import io.flowos.shared.domain.Tenant;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.UUID;

// Stub — full implementation in Session 12
@Service
public class AgencyService {

    public Flux<Tenant> listManagedAccounts(UUID agencyTenantId) {
        return Flux.empty();
    }
}
