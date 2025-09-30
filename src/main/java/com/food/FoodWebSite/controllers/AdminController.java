package com.food.FoodWebSite.controllers;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
public class AdminController {
    @GetMapping("/updateAdmin.json")
    public Map<String, String> updateAdmin() {
        return Map.of(
                "status", "success",
                "message", "Admin updated successfully"
        );
    }
}