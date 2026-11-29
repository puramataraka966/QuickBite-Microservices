 
package com.quickbite.restaurantservice;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.quickbite.restaurantservice.entity.Restaurant;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    private final RestaurantService service;

    public RestaurantController(RestaurantService service) {
        this.service = service;
    }

    // Add Restaurant
    @PostMapping
    public Restaurant addRestaurant(@RequestBody Restaurant restaurant) {
        return service.addRestaurant(restaurant);
    }

    // Get All Restaurants
    @GetMapping
    public List<Restaurant> getAllRestaurants() {
        return service.getAllRestaurants();
    }

    // Get Restaurant By ID
    @GetMapping("/{id}")
    public Restaurant getRestaurantById(@PathVariable Long id) {
        return service.getRestaurantById(id);
    }

    // Update Restaurant
    @PutMapping("/{id}")
    public Restaurant updateRestaurant(
            @PathVariable Long id,
            @RequestBody Restaurant restaurant) {
        return service.updateRestaurant(id, restaurant);
    }

    // Delete Restaurant
    @DeleteMapping("/{id}")
    public String deleteRestaurant(@PathVariable Long id) {
        service.deleteRestaurant(id);
        return "Restaurant deleted successfully!";
    }
}
