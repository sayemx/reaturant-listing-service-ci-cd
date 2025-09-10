package com.sayem.restaurant.listing.service;

import java.util.List;

import com.sayem.restaurant.listing.dto.RestaurantDTO;

public interface RestaurantService {
	
	List<RestaurantDTO> getAllRestaurants();

	RestaurantDTO createRestaurant(RestaurantDTO restaurantDTO);

	RestaurantDTO getRestaurantById(int id);

}
