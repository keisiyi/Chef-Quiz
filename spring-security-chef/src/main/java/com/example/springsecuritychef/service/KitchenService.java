package com.example.springsecuritychef.service;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.example.springsecuritychef.dto.KitchenRequest;
import com.example.springsecuritychef.dto.KitchenResponse;
import com.example.springsecuritychef.exception.ForbiddenOperationException;
import com.example.springsecuritychef.exception.ResourceNotFoundException;
import com.example.springsecuritychef.model.Chef;
import com.example.springsecuritychef.model.Kitchen;

@Service
public class KitchenService {

    private final DataStore dataStore;
    private final ChefService chefService;
    private final AtomicLong nextId;

    public KitchenService(DataStore dataStore, ChefService chefService) {
        this.dataStore = dataStore;
        this.chefService = chefService;
        long currentMaxId = dataStore.getKitchens().stream()
                .map(Kitchen::id)
                .max(Comparator.naturalOrder())
                .orElse(0L);
        this.nextId = new AtomicLong(currentMaxId + 1);
    }

    public List<KitchenResponse> findAll() {
        return dataStore.getKitchens().stream()
                .map(this::toResponse)
                .toList();
    }

    public KitchenResponse findAssignedKitchen(String username) {
        Chef chef = chefService.getEntityByUsername(username);
        Kitchen kitchen = dataStore.getKitchens().stream()
                .filter(item -> item.chefId().equals(chef.id()))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("El chef no tiene una cocina asignada."));
        return toResponse(kitchen);
    }

    public KitchenResponse findAssignedKitchenById(String username, Long kitchenId) {
        Chef chef = chefService.getEntityByUsername(username);
        Kitchen kitchen = getEntity(kitchenId);

        if (!kitchen.chefId().equals(chef.id())) {
            throw new ForbiddenOperationException("No puedes ver la cocina de otro chef.");
        }

        return toResponse(kitchen);
    }

    public KitchenResponse create(KitchenRequest request) {
        chefService.getEntityByUsername(findChefUsernameById(request.chefId()));

        Kitchen kitchen = new Kitchen(
                nextId.getAndIncrement(),
                request.restaurant(),
                request.chefId(),
                request.capacity());

        dataStore.getKitchens().add(kitchen);
        return toResponse(kitchen);
    }

    public KitchenResponse update(Long id, KitchenRequest request) {
        getEntity(id);
        chefService.getEntityByUsername(findChefUsernameById(request.chefId()));

        Kitchen updated = new Kitchen(id, request.restaurant(), request.chefId(), request.capacity());
        replaceKitchen(id, updated);
        return toResponse(updated);
    }

    public void delete(Long id) {
        Kitchen kitchen = getEntity(id);
        dataStore.getKitchens().remove(kitchen);
    }

    private Kitchen getEntity(Long id) {
        return dataStore.getKitchens().stream()
                .filter(kitchen -> kitchen.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Cocina no encontrada con id " + id));
    }

    private void replaceKitchen(Long id, Kitchen updated) {
        for (int index = 0; index < dataStore.getKitchens().size(); index++) {
            if (dataStore.getKitchens().get(index).id().equals(id)) {
                dataStore.getKitchens().set(index, updated);
                return;
            }
        }
    }

    private String findChefUsernameById(Long chefId) {
        return dataStore.getChefs().stream()
                .filter(chef -> chef.id().equals(chefId))
                .map(Chef::username)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Chef no encontrado con id " + chefId));
    }

    private KitchenResponse toResponse(Kitchen kitchen) {
        return new KitchenResponse(kitchen.id(), kitchen.restaurant(), kitchen.chefId(), kitchen.capacity());
    }
}
