package com.chefquiz.dto;

import com.chefquiz.model.Role;

public record UserResponse(
        Long id,
        String username,
        Role role
) {
}
