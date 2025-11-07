package com.example.zomato.controller;

import com.example.zomato.entity.Restaurant;
import com.example.zomato.service.RestaurantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) { this.restaurantService = restaurantService; }

    @PostMapping
    public ResponseEntity<Restaurant> create(@RequestBody Restaurant r) { return ResponseEntity.ok(restaurantService.create(r)); }

    @GetMapping
    public ResponseEntity<List<Restaurant>> getAll(@RequestParam(required = false) String city) {
        if (city != null) return ResponseEntity.ok(restaurantService.getByCity(city));
        return ResponseEntity.ok(restaurantService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getById(@PathVariable Long id) { return ResponseEntity.ok(restaurantService.getById(id)); }

    @PutMapping("/{id}")
    public ResponseEntity<Restaurant> update(@PathVariable Long id, @RequestBody Restaurant r) { return ResponseEntity.ok(restaurantService.update(id, r)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { restaurantService.delete(id); return ResponseEntity.noContent().build(); }
}
