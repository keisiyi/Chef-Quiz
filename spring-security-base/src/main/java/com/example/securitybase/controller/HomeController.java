package com.example.securitybase.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "Endpoint publico";
    }

    @GetMapping("/user")
    public String userEndpoint() {
        return "Endpoint para USER o ADMIN";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Endpoint solo para ADMIN";
    }
}
