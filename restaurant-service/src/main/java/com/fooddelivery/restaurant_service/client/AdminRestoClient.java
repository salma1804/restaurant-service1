package com.fooddelivery.restaurant_service.client;

import com.fooddelivery.restaurant_service.dto.RestaurantDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        name = "admin-service",
        url = "http://localhost:8081"
)
public interface AdminRestoClient {

    @PostMapping("/api/admin/restaurant/create")
    ResponseEntity<RestaurantDTO> createRestaurant(@RequestBody RestaurantDTO restaurantDTO);

    @GetMapping("/api/admin/restaurant/{id}")
    ResponseEntity<RestaurantDTO> getRestaurantById(@PathVariable("id") Long id);

    @DeleteMapping("/api/admin/restaurant/{id}")
    ResponseEntity<Void> deleteRestaurant(@PathVariable("id") Long id);

    @GetMapping("/api/admin/restaurant")
    ResponseEntity<List<RestaurantDTO>> getAllRestaurants();
}
