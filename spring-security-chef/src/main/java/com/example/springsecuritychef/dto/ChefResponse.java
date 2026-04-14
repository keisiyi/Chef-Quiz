package com.example.springsecuritychef.dto;

public record ChefResponse(
        Long id,
        String username,
        String name,
        String specialization,
        Integer age
) {
}
