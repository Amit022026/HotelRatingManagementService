package com.user.service.UserService.serviceImpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.user.service.UserService.entities.Hotel;
import com.user.service.UserService.entities.Rating;
import com.user.service.UserService.entities.User;
import com.user.service.UserService.exception.ResourceNotFoundException;
import com.user.service.UserService.repository.UserRepository;
import com.user.service.UserService.service.UserService;

@Service
public class UserServiceImpl implements UserService {
    
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private RestTemplate restTemplate;
	
	private Logger logger=LoggerFactory.getLogger(UserServiceImpl.class);
	
	@Override
	public User saveUser(User user) {
		
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUser() {
	
		return userRepository.findAll();
	}

	
	
	@Override
	public User getUserById(Long userId) {
		//get user from database with the help of user repository
		User user= userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException(" User with given id is not found on server : " + userId));
		
		//fetch rating of the above user from RATING SERVICE
		Rating[] ratingsOfUser = restTemplate.getForObject("http://RATINGSERVICE/ratings/users/"+user.getUserId(), Rating[].class);
		logger.info("{}",ratingsOfUser);
		
		List<Rating>ratings = Arrays.stream(ratingsOfUser).toList();
	
		List<Rating>ratingList = ratings.stream().map(rating -> {
			//api call to hotel service to get the hotel
			ResponseEntity<Hotel>forEntity=restTemplate.getForEntity("http://HOTELSERVICE/hotels/"+rating.getHotelId(), Hotel.class);
			
			Hotel hotel = forEntity.getBody();
			
			logger.info("response status code : {} ", forEntity.getStatusCode());
			//set the hotel to rating
			rating.setHotel(hotel);
			
			//return the rating
		
			return rating;
			
		}).collect(Collectors.toList());
		
		user.setRatings(ratingList);
		
		return user;
	}

}
