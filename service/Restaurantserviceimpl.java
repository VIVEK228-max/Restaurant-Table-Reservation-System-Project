package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.RestaurantDao;
import com.codegnan.dao.RestaurantDaoImpl;
import com.codegnan.exception.RestaurantNotFoundException;
import com.codegnan.model.Restaurant;


public class Restaurantserviceimpl implements Restaurantservice  {
	RestaurantDao dao=new RestaurantDaoImpl();
	@Override
	public void addRestaurant(Restaurant restaurant) {
		dao.save(restaurant);
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		return dao.findAll();
	}

	@Override
	public Restaurant getRestaurant(String id) throws RestaurantNotFoundException {
		return dao.findById(id);
	}

	@Override
	public Restaurant updateRestaurant(Restaurant restaurant) throws RestaurantNotFoundException {
		return dao.update(restaurant);
	}

	@Override
	public void deleteRestaurant(String id) throws RestaurantNotFoundException {
		dao.deleteById(id);
	}

	
	

}
