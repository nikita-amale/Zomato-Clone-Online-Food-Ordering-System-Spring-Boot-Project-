package com.example.zomato.controller;

import com.example.zomato.entity.MenuItem;
import com.example.zomato.service.MenuItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/restaurants/{restaurantId}/menu")
public class MenuItemController {
    private final MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService) { this.menuItemService = menuItemService; }

    @PostMapping
    public ResponseEntity<MenuItem> add(@PathVariable Long restaurantId, @RequestBody MenuItem item) {
        return ResponseEntity.ok(menuItemService.addToRestaurant(restaurantId, item));
    }

    @GetMapping
    public ResponseEntity<List<MenuItem>> list(@PathVariable Long restaurantId) {
        return ResponseEntity.ok(menuItemService.getByRestaurant(restaurantId));
    }
}
