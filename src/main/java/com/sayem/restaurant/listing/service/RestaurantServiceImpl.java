package com.sayem.restaurant.listing.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sayem.restaurant.listing.dto.RestaurantDTO;
import com.sayem.restaurant.listing.entity.Restaurant;
import com.sayem.restaurant.listing.mapper.RestaurantMapper;
import com.sayem.restaurant.listing.repo.RestaurantRepo;

@Service
public class RestaurantServiceImpl implements RestaurantService {
	
	@Autowired
	private RestaurantRepo restaurantRepo;

	@Override
	public List<RestaurantDTO> getAllRestaurants() {
		
		List<Restaurant> restaurantList = restaurantRepo.findAll();
		
		List<RestaurantDTO> restaurantListDTO = restaurantList.stream()
											     .map(restaurant -> RestaurantMapper.INSTANCE.maptoRestaurantDTO(restaurant))
											     .collect(Collectors.toList());
		return restaurantListDTO;
	}

	@Override
	public RestaurantDTO createRestaurant(RestaurantDTO restaurantDTO) {
		
		Restaurant restaurant = RestaurantMapper.INSTANCE.mapToRestaurant(restaurantDTO);
		
		Restaurant savedRestaurant = restaurantRepo.save(restaurant);
		
		return RestaurantMapper.INSTANCE.maptoRestaurantDTO(savedRestaurant);
	}

	@Override
	public RestaurantDTO getRestaurantById(int id) {
		
		Restaurant restaurant = restaurantRepo.findById(id)
												.orElseThrow(() -> new RuntimeException("Error in getting the restaurant: " + id));
		RestaurantDTO restaurantDTO = RestaurantMapper.INSTANCE.maptoRestaurantDTO(restaurant);
		
		return restaurantDTO;
	}

}
