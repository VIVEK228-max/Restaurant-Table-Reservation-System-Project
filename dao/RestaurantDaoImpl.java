package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.exception.RestaurantNotFoundException;
import com.codegnan.factory.ConnectionFactory;
import com.codegnan.model.Restaurant;

public class RestaurantDaoImpl implements RestaurantDao {
	List<Restaurant>Restaurantlist=new ArrayList<>();

	@Override
	public void save(Restaurant restaurant) {
		String sql="insert into Restaurant(id,Name,phone_no,guests,date,time,table_no,status) values(?,?,?,?,?,?,?,?)";
		try(Connection con=ConnectionFactory.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			pst.setString(1, ((Restaurant)restaurant).getReservationId());
			pst.setString(2, ((Restaurant)restaurant).getCustomerName());
			pst.setString(3, ((Restaurant)restaurant).getCustomerPhone());
			pst.setString(4, ((Restaurant)restaurant).getNumberOfGuests());
			pst.setString(5, ((Restaurant)restaurant).getReservationDate());
			pst.setString(6, ((Restaurant)restaurant).getReservationTime());
			pst.setString(7, ((Restaurant)restaurant).getTableNumber());
			pst.setString(8, ((Restaurant)restaurant).getStatus());

			int rowsAffected=pst.executeUpdate();
			if(rowsAffected==1) {
				System.out.println("record inserted sucessfully");
			}
			else {
				System.out.println("Record insertion failure");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Restaurant> findAll() {
		List<Restaurant> list=new ArrayList<>();
		String sql="select * from Restaurant";
		try(Connection con=ConnectionFactory.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
				ResultSet rs=pst.executeQuery();
				while(rs.next()) {
					list.add(new Restaurant(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8)));
				}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return list;	
		}

	@Override
	public Restaurant findById(String id) throws RestaurantNotFoundException {
		String sql="select * from Restaurant where id=?";
		try(Connection con=ConnectionFactory.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			pst.setString(1, id);
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
				return new Restaurant(rs.getString(1),rs.getString(2),
						rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8));
			}else {
				throw new RestaurantNotFoundException("Id Not Found: "+id);
			}
		}catch(SQLException e) {
			throw new RestaurantNotFoundException("DataBase Error: "+e.getMessage());
		}
	}	

	@Override
	public Restaurant update(Restaurant restaurant) throws RestaurantNotFoundException {
		String sql="update Restaurant set Name=?,phone_no=?,date=? where id=?";
		try(Connection con=ConnectionFactory.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			pst.setString(1, restaurant.getCustomerName());
			pst.setString(2, restaurant.getCustomerPhone());
			pst.setString(3, restaurant.getReservationDate());
			pst.setString(4, restaurant.getReservationId());
			int rowsAffected=pst.executeUpdate();
			if(rowsAffected==0) {
				throw new RestaurantNotFoundException("Id Not Found for Update "+restaurant.getReservationId());
			}
			else {
				System.out.println("Updated: "+restaurant);
			}
			
		}catch(SQLException e) {
			throw new RestaurantNotFoundException("DataBase Error: "+e.getMessage());
		}
		return restaurant;
	}

	@Override
	public void deleteById(String id) throws RestaurantNotFoundException {
		String sql="delete from Restaurant where id=?";
		try(Connection con=ConnectionFactory.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			pst.setString(1,id);
			int rowsAffected=pst.executeUpdate();
			if(rowsAffected==0) {
				throw new RestaurantNotFoundException("Id Not Found for Update "+id);
			}
			else {
				System.out.println("Deleted Id: "+id);
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		}
		

	}




