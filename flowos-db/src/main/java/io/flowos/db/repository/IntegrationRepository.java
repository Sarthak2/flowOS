package io.flowos.db.repository;

import io.flowos.db.entity.IntegrationEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface IntegrationRepository extends ReactiveCrudRepository<IntegrationEntity, UUID> {
    // Custom queries added in Session 2
}
