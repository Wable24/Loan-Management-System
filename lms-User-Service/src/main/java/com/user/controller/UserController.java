package com.user.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.dto.request.UserRegistrationRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.UserResponse;
import com.user.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

	@Autowired
	public UserService userService;

	@PostMapping
	public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody UserRegistrationRequest user) {

		//add log
		log.info("REST Request: Registered New Users");
		
		UserResponse response  = userService.registerUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<UserResponse> getUserById(@PathVariable long id) {

		// add log
		log.info("REST Request: Get user by Id");

		UserResponse response = userService.getUserById(id);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping
	public ResponseEntity<List<UserResponse>> getAllUsers() {

		// add log
		log.info("REST Request: Getting the list of all Users");

		List<UserResponse> response = userService.getAllUsers();

		return ResponseEntity.status(HttpStatus.FOUND).body(response);
	}

	
	@PutMapping("/{id}")
	public ResponseEntity<UserResponse> updateUserDetails(@PathVariable long id){
	
		//add log
		log.info("RESTRequest: Updating the details of the existing Users");
		
		UserResponse response = userService.updateUserDetails(id);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@PatchMapping("/{id}/activate")
	public ResponseEntity<ApiResponse> activateUser(@PathVariable long id){
		
		log.info("REST Request: Activating the User");
		
		ApiResponse response = userService.activateUser(id);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<ApiResponse> deactivateUser(@PathVariable long id){
		
		log.info("REST Request: Deactivated the User");
		
		ApiResponse response = userService.deactivateUser(id);
		
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> deleteUsers(@PathVariable long id){
		
		log.info("REST Request: Deleted the User:", id);
		
		ApiResponse response = userService.deleteUsers(id);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
}
