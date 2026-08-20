package com.user.service.impl;

import java.util.List;

import javax.transaction.Transactional;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.dto.request.UserRegistrationRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.UserResponse;
import com.user.exception.ResourceNotFoundException;
import com.user.mapper.UserMapper;
import com.user.repo.UserRepository;
import com.user.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private UserMapper userMapper;
	
	
	@Override
	public UserResponse registerUser(@Valid UserRegistrationRequest request) {
		
	log.info("Registering the new users");
	
	if(userRepository.existsById(request.getBranchId()))
	{
		throw new ResourceNotFoundException("The User is not Registered by this Id");
	}
	
	if(userRepository.existsByMobileNumber(request.getMobileNumber()))
	{
		throw new ResourceNotFoundException("Resource not found by mobile No");
	}
	
	if(userRepository.existsByEmail(request.getEmail()))
	{
		throw new ResourceNotFoundException("Resource not found by Email");
	}
	
	if(userRepository.existsByAadhaarNumber(request.getAadhaarNumber()))
	{
		throw new ResourceNotFoundException("Resource not found by aadharNo");
	}
		return null;
	}

	@Override
	public UserResponse getUserById(long id) {
		return null;
	}

	@Override
	public List<UserResponse> getAllUsers() {
		return null;
	}

	@Override
	public UserResponse updateUserDetails(long id) {
		return null;
	}

	@Override
	public ApiResponse activateUser(long id) {
		return null;
	}

	@Override
	public ApiResponse deactivateUser(long id) {
		return null;
	}

	@Override
	public ApiResponse deleteUsers(long id) {
		return null;
	}

}
