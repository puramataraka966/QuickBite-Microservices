
package com.quickbite.restaurantservice;

import java.util.List;

import org.springframework.stereotype.Service;

import com.quickbite.restaurantservice.entity.Restaurant;

@Service
public class RestaurantService {

    private final RestaurantRepository repository;

    public RestaurantService(RestaurantRepository repository) {
        this.repository = repository;
    }

    // Add Restaurant
    public Restaurant addRestaurant(Restaurant restaurant) {
        return repository.save(restaurant);
    }

    // Get All Restaurants
    public List<Restaurant> getAllRestaurants() {
        return repository.findAll();
    }

    // Get Restaurant By ID
    public Restaurant getRestaurantById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Restaurant not found: " + id));
    }

    // Update Restaurant
    public Restaurant updateRestaurant(Long id, Restaurant restaurant) {
        Restaurant existing = getRestaurantById(id);

        existing.setName(restaurant.getName());
        existing.setLocation(restaurant.getLocation());
        existing.setCuisine(restaurant.getCuisine());
        existing.setRating(restaurant.getRating());

        return repository.save(existing);
    }

    // Delete Restaurant
    public void deleteRestaurant(Long id) {
        repository.deleteById(id);
    }
}
