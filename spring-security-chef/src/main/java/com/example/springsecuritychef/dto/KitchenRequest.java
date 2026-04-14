package com.example.springsecuritychef.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record KitchenRequest(
        @NotBlank String restaurant,
        @NotNull Long chefId,
        @NotNull @Min(1) Integer capacity
) {
}
