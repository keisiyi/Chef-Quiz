package com.example.springsecuritychef.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.springsecuritychef.dto.KitchenRequest;
import com.example.springsecuritychef.dto.KitchenResponse;
import com.example.springsecuritychef.service.KitchenService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final KitchenService kitchenService;

    public AdminController(KitchenService kitchenService) {
        this.kitchenService = kitchenService;
    }

    @GetMapping("/kitchens")
    public List<KitchenResponse> getAllKitchens() {
        return kitchenService.findAll();
    }

    @PostMapping("/kitchens")
    @ResponseStatus(HttpStatus.CREATED)
    public KitchenResponse createKitchen(@Valid @RequestBody KitchenRequest request) {
        return kitchenService.create(request);
    }

    @PutMapping("/kitchens/{id}")
    public KitchenResponse updateKitchen(@PathVariable Long id, @Valid @RequestBody KitchenRequest request) {
        return kitchenService.update(id, request);
    }

    @DeleteMapping("/kitchens/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteKitchen(@PathVariable Long id) {
        kitchenService.delete(id);
    }
}
