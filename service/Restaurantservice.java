package com.codegnan.service;

import java.util.List;

import com.codegnan.exception.RestaurantNotFoundException;
import com.codegnan.model.Restaurant;


public interface Restaurantservice {
	public void addRestaurant(Restaurant restaurant);

	public List<Restaurant>getAllRestaurant();

	public Restaurant getRestaurant(String id)throws RestaurantNotFoundException;

	public Restaurant updateRestaurant(Restaurant restaurant)throws RestaurantNotFoundException;

	public void deleteRestaurant(String id)throws RestaurantNotFoundException;

}
