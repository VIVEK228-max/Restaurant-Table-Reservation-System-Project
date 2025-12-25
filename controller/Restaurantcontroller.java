package com.codegnan.controller;

import java.util.List;

import com.codegnan.exception.RestaurantNotFoundException;
import com.codegnan.model.Restaurant;
import com.codegnan.service.Restaurantservice;
import com.codegnan.service.Restaurantserviceimpl;


public class Restaurantcontroller {
	
	public static void main(String args[]) {
		Restaurantservice service=new Restaurantserviceimpl();
		service.addRestaurant(new Restaurant("1","ravi","7248484848","4","27-10-2025","10.40","10","Reserved"));
		service.addRestaurant(new Restaurant("2","vivek","8248484586","8","28-10-2025","9.40","12","Not Reserved"));
		service.addRestaurant(new Restaurant("3","Bhavya","9248484878","5","29-10-2025","7.40","1","cancelled"));
		service.addRestaurant(new Restaurant("4","mani","6248484712","3","26-10-2025","6.40","2","Reserved"));
		service.addRestaurant(new Restaurant("5","prakyat","9248484845","2","25-10-2025","5.40","4","cancelled"));
		System.out.println("restaurant customer details added successfully");
		
		System.out.println("All restaurant customers");
		System.out.println("---------------------------------");
		List<Restaurant>restaurant=service.getAllRestaurant();
		for(Restaurant emp:restaurant) {
			System.out.println(emp);
		}
		
		//get employee by id 2
		System.out.println("Fetching restaurant customer with ID:1");
		try {
			Restaurant fetchemployee=service.getRestaurant("1");
			System.out.println(fetchemployee);
		} catch (RestaurantNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//update the employee with id 3
		System.out.println("update the restaurant customer with id 1");
		try {
			Restaurant updated=service.updateRestaurant(new Restaurant("1","Virat","7248484231","7","20-10-2025","10.50","1","reserved"));
			System.out.println(updated);
		} catch (RestaurantNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("delete the restaurant customer with id 1");
		try {
			service.deleteRestaurant("1");
			System.out.println(" deleted successfully");
		} catch(RestaurantNotFoundException e) {
			e.printStackTrace();

		}
		System.out.println("After all mofication employee list");
		System.out.println("---------------------------------");
		List<Restaurant>restaurant1=service.getAllRestaurant();
		for(Restaurant emp:restaurant1) {
			System.out.println(emp);
		}
				

		
	}

}
