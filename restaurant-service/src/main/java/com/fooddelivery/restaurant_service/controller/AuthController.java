package com.fooddelivery.restaurant_service.controller;

import com.fooddelivery.restaurant_service.client.AdminAuthClient;
import com.fooddelivery.restaurant_service.dto.LoginRequest;
import com.fooddelivery.restaurant_service.dto.LoginResponse;
import com.fooddelivery.restaurant_service.dto.ErrorResponse;
import com.fooddelivery.restaurant_service.model.Restaurant;
import com.fooddelivery.restaurant_service.repository.RestaurantRepository;
import com.fooddelivery.restaurant_service.util.JwtTokenProvider;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/restaurants/auth")
public class AuthController {


        @Autowired
        private AdminAuthClient adminAuthClient;

        @PostMapping("/login")
        public ResponseEntity<?> login(@RequestBody AdminAuthClient.LoginRequest loginRequest) {
            try {
                AdminAuthClient.LoginResponse response = adminAuthClient.login(loginRequest);
                return ResponseEntity.ok(response);  // forward JWT to deliverer client
            } catch (FeignException e) {
                return ResponseEntity.status(e.status()).body(e.getMessage());
            }
        }}



//@Autowired
//private JwtTokenProvider tokenProvider;

//@Autowired
//private RestaurantRepository restaurantRepository;

//@Autowired
//private PasswordEncoder passwordEncoder;

//@PostMapping("/login")
//public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {

    //Optional<Restaurant> optionalRestaurant = restaurantRepository.findByName(loginRequest.getName());
    //if (optionalRestaurant.isEmpty()) {
        //return ResponseEntity.badRequest()
                //.body(new ErrorResponse("Invalid credentials"));
    //}

    //Restaurant restaurant = optionalRestaurant.get();

    //if (!passwordEncoder.matches(loginRequest.getPassword(), restaurant.getPassword())) {
        //return ResponseEntity.badRequest()
               // .body(new ErrorResponse("Invalid credentials"));
   // }

    //Map<String, Object> claims = new HashMap<>();
    //claims.put("role", "RESTAURANT"); // you can add more roles if needed

    //String token = tokenProvider.generateToken(restaurant.getName(), claims);

    //return ResponseEntity.ok(new LoginResponse(token, restaurant.getName()));
//}
