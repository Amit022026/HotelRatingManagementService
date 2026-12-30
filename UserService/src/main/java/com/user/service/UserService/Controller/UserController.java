package com.user.service.UserService.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.user.service.UserService.entities.User;
import com.user.service.UserService.service.UserService;

@RestController
@RequestMapping("/users")

public class UserController {

	@Autowired
	private UserService userService;
	
	//create
	@PostMapping
	public ResponseEntity<User>createUser(@RequestBody User user){
		
		User user1= userService.saveUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(user1);
		
	}
	//single user
	@GetMapping("/{userId}")
	public ResponseEntity<User>getUserById(@PathVariable Long userId){
		
		User user=userService.getUserById(userId);
		return ResponseEntity.ok(user);
	}
	
	
	//all user get
	
	@GetMapping
	public ResponseEntity<List<User>>getAllUser(){
		List<User>users=  userService.getAllUser();
		return ResponseEntity.ok(users);
	}
	
	
	
}
