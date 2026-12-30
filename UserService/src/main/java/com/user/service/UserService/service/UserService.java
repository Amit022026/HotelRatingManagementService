package com.user.service.UserService.service;

import java.util.List;

import com.user.service.UserService.entities.User;

public interface UserService {
	
	
    //user operation
	
	//create
	
	User saveUser(User user);
	
	//get all user
	List<User>getAllUser();
	
	//get single user by id
	
	User getUserById(Long userId);
	
	
}
