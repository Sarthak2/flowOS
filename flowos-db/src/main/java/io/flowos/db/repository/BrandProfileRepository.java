package io.flowos.db.repository;

import io.flowos.db.entity.BrandProfileEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface BrandProfileRepository extends ReactiveCrudRepository<BrandProfileEntity, UUID> {
    // Custom queries added in Session 2
}
