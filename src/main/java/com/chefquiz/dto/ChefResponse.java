package com.chefquiz.dto;

import java.util.List;

public record ChefResponse(
        Long id,
        String username,
        String name,
        String specialization,
        Integer age,
        List<KitchenResponse> kitchens
) {
}
