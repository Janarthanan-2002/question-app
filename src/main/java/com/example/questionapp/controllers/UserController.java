package com.example.questionapp.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.questionapp.entities.User;
import com.example.questionapp.exceptions.UserNotFoundException;
import com.example.questionapp.responses.UserResponse;
import com.example.questionapp.services.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	private UserService userService;

	public UserController(UserService userService) { // constructor injection
		this.userService = userService;
	}

	@GetMapping
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}

	@PostMapping
	public User createUser(@RequestBody User user) {
		return userService.createUser(user);
	}

	@GetMapping("/{userId}")
	public UserResponse getUserById(@PathVariable Long userId) {
		User user = userService.getUserById(userId);
		if (user == null) {
			throw new UserNotFoundException("User not found");
		}
		return new UserResponse(user);
	}

	@PutMapping("/{userId}") // update
	public User updateUserById(@PathVariable Long userId, @RequestBody User newUser) {
		return userService.updateUserById(userId, newUser);
	}

	@DeleteMapping("/{userId}") // delete
	public void deleteUserById(@PathVariable Long userId) {
		userService.deleteUserById(userId);
	}

	@GetMapping("/activity/{userId}")
	public List<Object> getUserActivityById(@PathVariable Long userId) {
		return userService.getUserActivityById(userId);
	}

	@ResponseBody
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<String> handleUserNotFoundException(UserNotFoundException ex) {
	    return ResponseEntity
	            .status(HttpStatus.NOT_FOUND)
	            .body(ex.getMessage());
	}

}
