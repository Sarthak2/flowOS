package io.flowos.db.repository;

import io.flowos.db.entity.WebhookEventEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface WebhookEventRepository extends ReactiveCrudRepository<WebhookEventEntity, UUID> {
    // Custom queries added in Session 2
}
