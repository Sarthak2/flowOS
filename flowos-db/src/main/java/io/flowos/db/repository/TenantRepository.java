package io.flowos.db.repository;

import io.flowos.db.entity.TenantEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface TenantRepository extends ReactiveCrudRepository<TenantEntity, UUID> {
    // Custom queries added in Session 2
}
