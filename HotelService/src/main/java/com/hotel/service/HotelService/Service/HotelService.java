package com.hotel.service.HotelService.Service;

import java.util.List;

import com.hotel.service.HotelService.entities.Hotel;

public interface HotelService {

	//create
	Hotel create(Hotel hotel);
	
	//get all
	
	List<Hotel>getAll();
	
	//get by id
	
	Hotel getHotelByID(Long hotelId);
}
