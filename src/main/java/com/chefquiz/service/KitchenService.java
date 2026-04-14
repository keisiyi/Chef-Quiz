package com.chefquiz.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chefquiz.dto.KitchenRequest;
import com.chefquiz.dto.KitchenResponse;
import com.chefquiz.exception.ResourceNotFoundException;
import com.chefquiz.model.Chef;
import com.chefquiz.model.Kitchen;
import com.chefquiz.repository.KitchenRepository;

@Service
public class KitchenService {

    private final KitchenRepository kitchenRepository;
    private final ChefService chefService;

    public KitchenService(KitchenRepository kitchenRepository, ChefService chefService) {
        this.kitchenRepository = kitchenRepository;
        this.chefService = chefService;
    }

    @Transactional(readOnly = true)
    public List<KitchenResponse> findAll() {
        return kitchenRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<KitchenResponse> findByChefUsername(String username) {
        return kitchenRepository.findByChefUserUsername(username).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public KitchenResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Transactional
    public KitchenResponse create(KitchenRequest request) {
        Chef chef = chefService.getEntity(request.chefId());

        Kitchen kitchen = new Kitchen();
        kitchen.setRestaurant(request.restaurant());
        kitchen.setChef(chef);
        kitchen.setCapacity(request.capacity());

        return toResponse(kitchenRepository.save(kitchen));
    }

    @Transactional
    public KitchenResponse update(Long id, KitchenRequest request) {
        Kitchen kitchen = getEntity(id);
        Chef chef = chefService.getEntity(request.chefId());

        kitchen.setRestaurant(request.restaurant());
        kitchen.setChef(chef);
        kitchen.setCapacity(request.capacity());

        return toResponse(kitchenRepository.save(kitchen));
    }

    @Transactional
    public void delete(Long id) {
        kitchenRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public Kitchen getEntity(Long id) {
        return kitchenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cocina no encontrada con id " + id));
    }

    private KitchenResponse toResponse(Kitchen kitchen) {
        return new KitchenResponse(
                kitchen.getId(),
                kitchen.getRestaurant(),
                kitchen.getChef().getId(),
                kitchen.getChef().getUser().getUsername(),
                kitchen.getCapacity());
    }
}
