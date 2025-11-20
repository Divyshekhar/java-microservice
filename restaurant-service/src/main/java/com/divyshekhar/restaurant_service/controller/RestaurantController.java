package com.divyshekhar.restaurant_service.controller;

import com.divyshekhar.restaurant_service.entity.MenuItems;
import com.divyshekhar.restaurant_service.entity.Restaurant;
import com.divyshekhar.restaurant_service.repo.MenuItemsRepo;
import com.divyshekhar.restaurant_service.repo.RestaurantRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {
    private final RestaurantRepo restaurantRepo;
    private final MenuItemsRepo menuItemsRepo;
    public RestaurantController(RestaurantRepo restaurantRepo, MenuItemsRepo menuItemsRepo) {
        this.restaurantRepo = restaurantRepo;
        this.menuItemsRepo = menuItemsRepo;
    }

    @GetMapping("/")
    public List<Restaurant> getAll(){
        return restaurantRepo.findAll();
    }

    @PostMapping("/create")
    public ResponseEntity<Restaurant> create(@RequestBody Restaurant r){
        return ResponseEntity.status(HttpStatus.CREATED).body(restaurantRepo.save(r));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getById(@PathVariable Long id){
        return restaurantRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/menu")
    public ResponseEntity<MenuItems> addMenu(@PathVariable Long id, @RequestBody MenuItems menuItem){
        menuItem.setRestaurantId(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(menuItemsRepo.save(menuItem));
    }

    @GetMapping("/{id}/menu")
    public List<MenuItems> getMenu(@PathVariable Long id){
        return menuItemsRepo.findByRestaurantId(id);
    }
}
