package com.user.service;

import java.util.List;

import javax.validation.Valid;

import com.user.dto.request.UserRegistrationRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.UserResponse;

public interface UserService {
	
	UserResponse registerUser(@Valid UserRegistrationRequest user);

	UserResponse getUserById(long id);

	List<UserResponse> getAllUsers();

	UserResponse updateUserDetails(long id);

	ApiResponse activateUser(long id);

	ApiResponse deactivateUser(long id);

	ApiResponse deleteUsers(long id);

	

}
