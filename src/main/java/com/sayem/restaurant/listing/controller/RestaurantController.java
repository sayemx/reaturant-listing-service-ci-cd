package com.sayem.restaurant.listing.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sayem.restaurant.listing.dto.RestaurantDTO;
import com.sayem.restaurant.listing.service.RestaurantService;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {
	
	@Autowired
	RestaurantService restaurantService;
	
	@GetMapping("/fetchAllRestaurants")
	public ResponseEntity<List<RestaurantDTO>> getAllRestaurants() {
		
		List<RestaurantDTO> allRestaurants = restaurantService.getAllRestaurants();
		
		return new ResponseEntity<>(allRestaurants, HttpStatus.OK);
	}
	
	@PostMapping("/createRestaurant")
	public ResponseEntity<RestaurantDTO> createRestaurant(@RequestBody RestaurantDTO restaurantDTO) {
		
		RestaurantDTO cratedRestaurant = restaurantService.createRestaurant(restaurantDTO);
		
		return new ResponseEntity<>(cratedRestaurant, HttpStatus.CREATED);
	}
	
	@GetMapping("/fetchRestaurantById/{id}")
	public ResponseEntity<RestaurantDTO> getRestaurantById(@PathVariable int id) {
		
		RestaurantDTO restaurant = restaurantService.getRestaurantById(id);
		
		return new ResponseEntity<>(restaurant, HttpStatus.OK);
	}
	
}
