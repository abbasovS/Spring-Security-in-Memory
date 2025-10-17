package com.example.taskmenu.config;

import com.example.taskmenu.dto.RestaurantRequest;
import com.example.taskmenu.dto.RestaurantResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "TaskRestaurant", url = "http://localhost:8080")
public interface FeignConfig {


    @GetMapping("/restaurants/{id}")
     RestaurantResponse findRestaurantById(@PathVariable Long id);

    @PostMapping("/restaurant")
        RestaurantResponse createRestaurant(@RequestBody RestaurantRequest request);


}
