package com.chefquiz.dto;

public record KitchenResponse(
        Long id,
        String restaurant,
        Long chefId,
        String chefUsername,
        Integer capacity
) {
}
