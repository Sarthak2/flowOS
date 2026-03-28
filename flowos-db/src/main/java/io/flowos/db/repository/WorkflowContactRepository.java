package io.flowos.db.repository;

import io.flowos.db.entity.WorkflowContactEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface WorkflowContactRepository extends ReactiveCrudRepository<WorkflowContactEntity, UUID> {
    // Custom queries added in Session 2
}
