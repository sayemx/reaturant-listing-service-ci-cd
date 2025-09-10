package com.sayem.restaurant.listing.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.sayem.restaurant.listing.dto.RestaurantDTO;
import com.sayem.restaurant.listing.entity.Restaurant;

@Mapper
public interface RestaurantMapper {
	
	RestaurantMapper INSTANCE = Mappers.getMapper(RestaurantMapper.class);
	
	Restaurant mapToRestaurant(RestaurantDTO restaurantDTO);
	
	RestaurantDTO maptoRestaurantDTO(Restaurant restaurant);
	
}
