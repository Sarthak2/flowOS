package io.flowos.shared.dto.response;

import java.util.List;

public record WorkflowCatalogResponse(
    List<WorkflowTemplateItem> templates
) {
    public record WorkflowTemplateItem(
        String id,
        String name,
        String description,
        String category,
        String outcomeHeadline
    ) {}
}
