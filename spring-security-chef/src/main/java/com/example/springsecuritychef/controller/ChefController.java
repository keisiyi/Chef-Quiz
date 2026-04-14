package com.example.springsecuritychef.controller;

import java.security.Principal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springsecuritychef.dto.ChefResponse;
import com.example.springsecuritychef.dto.KitchenResponse;
import com.example.springsecuritychef.service.ChefService;
import com.example.springsecuritychef.service.KitchenService;

@RestController
@RequestMapping("/api/chef")
public class ChefController {

    private final ChefService chefService;
    private final KitchenService kitchenService;

    public ChefController(ChefService chefService, KitchenService kitchenService) {
        this.chefService = chefService;
        this.kitchenService = kitchenService;
    }

    @GetMapping("/me")
    public ChefResponse getMyProfile(Principal principal) {
        return chefService.findByUsername(principal.getName());
    }

    @GetMapping("/kitchen")
    public KitchenResponse getMyKitchen(Principal principal) {
        return kitchenService.findAssignedKitchen(principal.getName());
    }

    @GetMapping("/kitchen/{id}")
    public KitchenResponse getMyKitchenById(@PathVariable Long id, Principal principal) {
        return kitchenService.findAssignedKitchenById(principal.getName(), id);
    }
}
