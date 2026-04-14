package com.example.springsecuritychef.dto;

public record KitchenResponse(
        Long id,
        String restaurant,
        Long chefId,
        Integer capacity
) {
}
