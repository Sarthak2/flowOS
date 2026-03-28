package io.flowos.db.entity;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.time.Instant;
import java.util.UUID;

/** R2DBC entity. Full fields and table name defined in Session 2. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class AnalyticsDailySummaryEntity {
    @Id
    private UUID id;
    private Instant createdAt;
    private Instant updatedAt;
}
