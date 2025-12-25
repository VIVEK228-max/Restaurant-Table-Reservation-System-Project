package com.codegnan.dao;

import java.util.List;

import com.codegnan.exception.RestaurantNotFoundException;
import com.codegnan.model.Restaurant;

public interface RestaurantDao {
	
		public void save(Restaurant restaurant);
		public List<Restaurant> findAll();
		public Restaurant findById(String id)throws RestaurantNotFoundException;
		public Restaurant update(Restaurant restaurant)throws RestaurantNotFoundException;
		public void deleteById(String id)throws RestaurantNotFoundException;
	}



