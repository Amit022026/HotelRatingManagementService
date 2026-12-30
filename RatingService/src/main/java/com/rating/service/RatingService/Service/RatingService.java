package com.rating.service.RatingService.Service;

import java.util.List;

import com.rating.service.RatingService.entities.Rating;

public interface RatingService {

	//create
	Rating createRating(Rating rating);
	
	//getAll
	List<Rating>getAllRating();
	
	//get by userid
	List<Rating>getRatingByUserId(Long userId);
	
	//get by hotel
	List<Rating>getRatingByHotelId(Long hotelId);
}
