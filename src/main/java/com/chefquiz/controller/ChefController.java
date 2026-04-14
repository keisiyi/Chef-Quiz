package com.chefquiz.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chefquiz.dto.ChefResponse;
import com.chefquiz.dto.KitchenResponse;
import com.chefquiz.service.ChefService;
import com.chefquiz.service.KitchenService;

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
    public ChefResponse getCurrentChef(Principal principal) {
        return chefService.findCurrentChef(principal.getName());
    }

    @GetMapping("/kitchens")
    public List<KitchenResponse> getAllKitchens() {
        return kitchenService.findAll();
    }

    @GetMapping("/my-kitchens")
    public List<KitchenResponse> getMyKitchens(Principal principal) {
        return kitchenService.findByChefUsername(principal.getName());
    }
}
