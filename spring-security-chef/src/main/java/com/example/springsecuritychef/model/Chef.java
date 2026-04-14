package com.example.springsecuritychef.model;

public record Chef(
        Long id,
        String username,
        String name,
        String specialization,
        Integer age
) {
}
