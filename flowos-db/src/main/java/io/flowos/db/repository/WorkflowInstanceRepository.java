package io.flowos.db.repository;

import io.flowos.db.entity.WorkflowInstanceEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface WorkflowInstanceRepository extends ReactiveCrudRepository<WorkflowInstanceEntity, UUID> {
    // Custom queries added in Session 2
}
