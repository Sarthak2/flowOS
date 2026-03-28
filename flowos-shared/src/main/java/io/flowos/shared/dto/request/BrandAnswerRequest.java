package io.flowos.shared.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BrandAnswerRequest(
    @NotBlank String questionId,
    @NotNull Object answer
) {}
