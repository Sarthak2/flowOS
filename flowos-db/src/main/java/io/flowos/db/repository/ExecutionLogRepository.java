package io.flowos.db.repository;

import io.flowos.db.entity.ExecutionLogEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ExecutionLogRepository extends ReactiveCrudRepository<ExecutionLogEntity, UUID> {
    // Custom queries added in Session 2
}
