package com.example.springsecuritychef.model;

public record Kitchen(
        Long id,
        String restaurant,
        Long chefId,
        Integer capacity
) {
}
