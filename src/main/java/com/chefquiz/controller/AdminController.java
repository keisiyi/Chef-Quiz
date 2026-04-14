package com.chefquiz.controller;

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

import com.chefquiz.dto.ChefRequest;
import com.chefquiz.dto.ChefResponse;
import com.chefquiz.dto.KitchenRequest;
import com.chefquiz.dto.KitchenResponse;
import com.chefquiz.dto.UserRequest;
import com.chefquiz.dto.UserResponse;
import com.chefquiz.service.ChefService;
import com.chefquiz.service.KitchenService;
import com.chefquiz.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserService userService;
    private final ChefService chefService;
    private final KitchenService kitchenService;

    public AdminController(UserService userService, ChefService chefService, KitchenService kitchenService) {
        this.userService = userService;
        this.chefService = chefService;
        this.kitchenService = kitchenService;
    }

    @GetMapping("/users")
    public List<UserResponse> getUsers() {
        return userService.findAll();
    }

    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@Valid @RequestBody UserRequest request) {
        return userService.create(request);
    }

    @PutMapping("/users/{id}")
    public UserResponse updateUser(@PathVariable Long id, @Valid @RequestBody UserRequest request) {
        return userService.update(id, request);
    }

    @DeleteMapping("/users/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable Long id) {
        userService.delete(id);
    }

    @GetMapping("/chefs")
    public List<ChefResponse> getChefs() {
        return chefService.findAll();
    }

    @GetMapping("/chefs/{id}")
    public ChefResponse getChef(@PathVariable Long id) {
        return chefService.findById(id);
    }

    @PostMapping("/chefs")
    @ResponseStatus(HttpStatus.CREATED)
    public ChefResponse createChef(@Valid @RequestBody ChefRequest request) {
        return chefService.create(request);
    }

    @PutMapping("/chefs/{id}")
    public ChefResponse updateChef(@PathVariable Long id, @Valid @RequestBody ChefRequest request) {
        return chefService.update(id, request);
    }

    @DeleteMapping("/chefs/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteChef(@PathVariable Long id) {
        chefService.delete(id);
    }

    @GetMapping("/kitchens")
    public List<KitchenResponse> getKitchens() {
        return kitchenService.findAll();
    }

    @GetMapping("/kitchens/{id}")
    public KitchenResponse getKitchen(@PathVariable Long id) {
        return kitchenService.findById(id);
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
