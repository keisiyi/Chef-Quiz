package com.example.springsecuritychef.service;

import org.springframework.stereotype.Service;

import com.example.springsecuritychef.dto.ChefResponse;
import com.example.springsecuritychef.exception.ResourceNotFoundException;
import com.example.springsecuritychef.model.Chef;

@Service
public class ChefService {

    private final DataStore dataStore;

    public ChefService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public ChefResponse findByUsername(String username) {
        Chef chef = getEntityByUsername(username);
        return new ChefResponse(chef.id(), chef.username(), chef.name(), chef.specialization(), chef.age());
    }

    public Chef getEntityByUsername(String username) {
        return dataStore.getChefs().stream()
                .filter(chef -> chef.username().equals(username))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Chef no encontrado para el usuario " + username));
    }
}
