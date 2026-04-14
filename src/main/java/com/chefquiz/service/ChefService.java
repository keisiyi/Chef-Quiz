package com.chefquiz.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chefquiz.dto.ChefRequest;
import com.chefquiz.dto.ChefResponse;
import com.chefquiz.dto.KitchenResponse;
import com.chefquiz.exception.BusinessException;
import com.chefquiz.exception.ResourceNotFoundException;
import com.chefquiz.model.Chef;
import com.chefquiz.model.Role;
import com.chefquiz.model.User;
import com.chefquiz.repository.ChefRepository;

@Service
public class ChefService {

    private final ChefRepository chefRepository;
    private final UserService userService;

    public ChefService(ChefRepository chefRepository, UserService userService) {
        this.chefRepository = chefRepository;
        this.userService = userService;
    }

    @Transactional(readOnly = true)
    public List<ChefResponse> findAll() {
        return chefRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ChefResponse findById(Long id) {
        return toResponse(getEntity(id));
    }

    @Transactional(readOnly = true)
    public ChefResponse findCurrentChef(String username) {
        Chef chef = chefRepository.findByUserUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Chef no encontrado para el usuario " + username));
        return toResponse(chef);
    }

    @Transactional
    public ChefResponse create(ChefRequest request) {
        User user = userService.getEntity(request.userId());
        validateChefUser(user);

        if (user.getChef() != null) {
            throw new BusinessException("El usuario ya está asociado a un chef.");
        }

        Chef chef = new Chef();
        chef.setUser(user);
        chef.setName(request.name());
        chef.setSpecialization(request.specialization());
        chef.setAge(request.age());

        return toResponse(chefRepository.save(chef));
    }

    @Transactional
    public ChefResponse update(Long id, ChefRequest request) {
        Chef chef = getEntity(id);
        User user = userService.getEntity(request.userId());
        validateChefUser(user);

        if (user.getChef() != null && !user.getChef().getId().equals(id)) {
            throw new BusinessException("El usuario ya está asociado a otro chef.");
        }

        chef.setUser(user);
        chef.setName(request.name());
        chef.setSpecialization(request.specialization());
        chef.setAge(request.age());

        return toResponse(chefRepository.save(chef));
    }

    @Transactional
    public void delete(Long id) {
        chefRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public Chef getEntity(Long id) {
        return chefRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chef no encontrado con id " + id));
    }

    private void validateChefUser(User user) {
        if (user.getRole() != Role.CHEF) {
            throw new BusinessException("El usuario asignado al chef debe tener rol CHEF.");
        }
    }

    private ChefResponse toResponse(Chef chef) {
        List<KitchenResponse> kitchens = chef.getKitchens().stream()
                .map(kitchen -> new KitchenResponse(
                        kitchen.getId(),
                        kitchen.getRestaurant(),
                        chef.getId(),
                        chef.getUser().getUsername(),
                        kitchen.getCapacity()))
                .toList();

        return new ChefResponse(
                chef.getId(),
                chef.getUser().getUsername(),
                chef.getName(),
                chef.getSpecialization(),
                chef.getAge(),
                kitchens);
    }
}
