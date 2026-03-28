package io.flowos.shared.dto.response;

public record DashboardSummaryResponse(
    long emailsSentToday,
    long smsSentToday,
    long executionsToday,
    long activeWorkflows
) {}
