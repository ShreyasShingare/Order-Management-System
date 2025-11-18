package com.shreyas.restaurantSystem.controller;

import org.springframework.web.bind.annotation.*;

import com.shreyas.restaurantSystem.service.KitchenService;

import java.util.*;


@RestController
@RequestMapping("/kitchen")
public class KitchenController {

    private final KitchenService kitchenService;

    public KitchenController(KitchenService kitchenService) {
        this.kitchenService = kitchenService;
    }

    @GetMapping("/status/{token}")
    public String getStatus(@PathVariable int token) {
        return kitchenService.getStatus(token);
    }

    @GetMapping("/status/all")
    public Map<Integer, String> getAllStatus() {
        return kitchenService.getAllStatuses();
    }
}