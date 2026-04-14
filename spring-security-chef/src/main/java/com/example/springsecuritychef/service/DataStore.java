package com.example.springsecuritychef.service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.springsecuritychef.model.Chef;
import com.example.springsecuritychef.model.Kitchen;

@Component
public class DataStore {

    private final List<Chef> chefs = new java.util.concurrent.CopyOnWriteArrayList<>();
    private final List<Kitchen> kitchens = new java.util.concurrent.CopyOnWriteArrayList<>();

    public DataStore() {
        chefs.add(new Chef(1L, "chef.maria", "Maria Gomez", "Cocina italiana", 31));
        chefs.add(new Chef(2L, "chef.juan", "Juan Perez", "Parrilla", 29));

        kitchens.add(new Kitchen(1L, "Trattoria Central", 1L, 45));
        kitchens.add(new Kitchen(2L, "Brasa Norte", 2L, 60));
    }

    public List<Chef> getChefs() {
        return chefs;
    }

    public List<Kitchen> getKitchens() {
        return kitchens;
    }
}
