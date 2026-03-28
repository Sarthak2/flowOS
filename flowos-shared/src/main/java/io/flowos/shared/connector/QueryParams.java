package io.flowos.shared.connector;

import java.time.Instant;
import java.util.Map;

public record QueryParams(
    Map<String, Object> filters,
    Integer limit,
    Integer offset,
    Instant since
) {}
