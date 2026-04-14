package com.chefquiz.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChefRequest(
        @NotNull Long userId,
        @NotBlank String name,
        @NotBlank String specialization,
        @NotNull @Min(18) Integer age
) {
}
