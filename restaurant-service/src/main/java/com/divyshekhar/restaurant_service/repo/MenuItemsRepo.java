package com.divyshekhar.restaurant_service.repo;

import com.divyshekhar.restaurant_service.entity.MenuItems;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.*;
import java.util.List;

public interface MenuItemsRepo extends JpaRepository<MenuItems, Long> {
    List<MenuItems> findByRestaurantId(Long restaurantId);
}
