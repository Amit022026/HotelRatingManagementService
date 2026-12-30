package com.rating.service.RatingService.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rating.service.RatingService.Service.RatingService;
import com.rating.service.RatingService.entities.Rating;
import com.rating.service.RatingService.repository.RatingRepository;

@Service
public class RatingServiceImpl implements RatingService {
    
	@Autowired
	private RatingRepository ratingRepository;
	
	@Override
	public Rating createRating(Rating rating) {
		
		return ratingRepository.save(rating);
	}

	@Override
	public List<Rating> getAllRating() {
		
		return ratingRepository.findAll();
	}

	@Override
	public List<Rating> getRatingByUserId(Long userId) {
		
		return ratingRepository.findRatingByUserId(userId);
	}

	@Override
	public List<Rating> getRatingByHotelId(Long hotelId) {
		
		return ratingRepository.findRatingByHotelId(hotelId);
	}

}
