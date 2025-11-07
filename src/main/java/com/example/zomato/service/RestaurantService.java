package com.example.zomato.service;

import com.example.zomato.entity.Restaurant;
import com.example.zomato.exception.ResourceNotFoundException;
import com.example.zomato.repository.RestaurantRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public Restaurant create(Restaurant r) { return restaurantRepository.save(r); }
    public Restaurant getById(Long id) { return restaurantRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Restaurant not found")); }
    public List<Restaurant> getAll() { return restaurantRepository.findAll(); }
    public List<Restaurant> getByCity(String city) { return restaurantRepository.findByCity(city); }
    public Restaurant update(Long id, Restaurant r) {
        Restaurant existing = getById(id);
        existing.setName(r.getName());
        existing.setAddress(r.getAddress());
        existing.setCity(r.getCity());
        existing.setPhone(r.getPhone());
        return restaurantRepository.save(existing);
    }
    public void delete(Long id) { restaurantRepository.deleteById(id); }
}
