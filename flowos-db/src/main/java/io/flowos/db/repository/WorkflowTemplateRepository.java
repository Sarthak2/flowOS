package io.flowos.db.repository;

import io.flowos.db.entity.WorkflowTemplateEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface WorkflowTemplateRepository extends ReactiveCrudRepository<WorkflowTemplateEntity, UUID> {
    // Custom queries added in Session 2
}
