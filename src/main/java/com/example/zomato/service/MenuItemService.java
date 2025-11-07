package com.example.zomato.service;

import com.example.zomato.entity.MenuItem;
import com.example.zomato.entity.Restaurant;
import com.example.zomato.repository.MenuItemRepository;
import com.example.zomato.repository.RestaurantRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MenuItemService {
    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;

    public MenuItemService(MenuItemRepository menuItemRepository, RestaurantRepository restaurantRepository) {
        this.menuItemRepository = menuItemRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public MenuItem addToRestaurant(Long restaurantId, MenuItem item) {
        Restaurant r = restaurantRepository.findById(restaurantId).orElseThrow();
        item.setRestaurant(r);
        return menuItemRepository.save(item);
    }

    public List<MenuItem> getByRestaurant(Long restaurantId) { return menuItemRepository.findByRestaurantId(restaurantId); }
}
