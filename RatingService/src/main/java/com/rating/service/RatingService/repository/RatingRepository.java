package com.rating.service.RatingService.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rating.service.RatingService.entities.Rating;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long>{

	//custom finder method
   List<Rating>findRatingByUserId(Long userId);
   
   List<Rating>findRatingByHotelId(Long hotelId);
	
}
