package com.divyshekhar.order_service.services;

import com.divyshekhar.order_service.dto.RestaurantDto;
import com.divyshekhar.order_service.dto.UserDto;
import com.divyshekhar.order_service.entity.Order;
import com.divyshekhar.order_service.repo.OrderRepo;
import org.apache.catalina.User;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderService {
    private final WebClient webClient;
    private final OrderRepo repo;

    public OrderService(WebClient webClient, OrderRepo repo) {
        this.webClient = webClient;
        this.repo = repo;
    }
    public Order createOrder(Order order){
        UserDto user = webClient.get()
                .uri("http://localhost:8081/users/{id}", order.getUserId())
                .retrieve()
                .bodyToMono(UserDto.class)
                .block();
        if(user == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "user not found");
        }

        RestaurantDto restaurant = webClient.get()
                .uri("http://localhost:8082/restaurants/{id}", order.getRestaurantId())
                .retrieve()
                .bodyToMono(RestaurantDto.class)
                .block();
        if(restaurant == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "could not find the restaurant");
        }
        order.setStatus("Created");
        return repo.save(order);
    }
    public Order getOrder(Long id){
        return repo.findById(id).orElse(null);
    }
}
