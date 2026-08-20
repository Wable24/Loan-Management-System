package com.user.service.impl;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.dto.request.CreatePermissionRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.PermissionResponse;
import com.user.entity.Permission;
import com.user.exception.DuplicateResourceException;
import com.user.exception.ResourceNotFoundException;
import com.user.mapper.PermissionMapper;
import com.user.repo.PermissionRepository;
import com.user.service.PermissionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class PermissionServiceImpl implements PermissionService {

	@Autowired
	private PermissionRepository permissionRepository;
	@Autowired
	private PermissionMapper permissionMapper;

	@Override
	public PermissionResponse addPermission(CreatePermissionRequest request) {

		// check if permission name already exists
		if (permissionRepository.existsByPermissionName(request.getPremissionName())) {
			throw new DuplicateResourceException(
					"PermissionName already exists, Please add any another permission name");
		}

		// Map request to entity
		Permission permission = permissionMapper.toEntity(request);

		// Permission set active True
		permission.setActive(true);

		// save Permission and take permission in return
		permission = permissionRepository.save(permission);

		// add log for successful
		log.info("New Permission added Sucessfully");

		// return the response
		return permissionMapper.toResponse(permission);
	}

	@Override
	public PermissionResponse getPermissionById(long id) {
		
		//add log
		log.info("Get Permission by Id{}", id);
		
		//find Permission By id
		Permission permission = permissionRepository.findById(id).orElseThrow(() -> new DuplicateResourceException("Permission not found by ID"));
		
		//return Permission response 
		return permissionMapper.toResponse(permission);
	}

	@Override
	public List<PermissionResponse> getAllPermission() {

		//add log
		log.info("All Permissions can be accessed by ID");
		
		List<Permission> permission = permissionRepository.findAll();
		
		List<PermissionResponse> response = permissionMapper.toResponse(permission);
		
		return response;
	}

	@Override
	public PermissionResponse updatePermission(long id) {

		// add log
		log.info("Finding Permission by ID");
		
	    // find permission by id
		Permission permission = permissionRepository.findById(id).orElseThrow(() -> new DuplicateResourceException("Permission not found by using ID"));
		
	    // check if Permission already exists
		if(permissionRepository.existsById(id))
		{
			throw new ResourceNotFoundException("Resource not found");
		}
		
	    // update permission details
	
	    // save updated permission
//permissionRepository.save(permission);
	    // add log for successful update

	    // return permission response

		return null;
	}

	@Override
	public ApiResponse activatePermission(long id) {

		//add log
		log.info("Permission activated by id");
		
		//find permission by ID
		Permission permission  = permissionRepository.findById(id).orElseThrow(() -> new DuplicateResourceException("Permission not found by ID"));
		
		//permission set active true
		permission.setActive(true);
		
		permission = permissionRepository.save(permission);
		//return response
		return ApiResponse.builder().status(200).build();
	}

	@Override
	public ApiResponse deactivatePermission(long id) {

		//add log
		log.info("Permission deactivated");
		
		Permission permission = permissionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Permission not found by ID"));
		
		//set active false
		permission.setActive(false);
		
		permission = permissionRepository.save(permission); 
		
		//return response
		return ApiResponse.builder().status(201).build();
	}

	@Override
	public ApiResponse deletePermission(long id) {

		//find permission by id
		Permission permission = permissionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Permission not found by ID"));
		
		//set active false
		permission.setActive(false);
		
		permission = permissionRepository.save(permission);
		
		//add log
		log.info("Permission Deleted Sucessfully according to the ID");
		
		//return response
		return ApiResponse.builder().status(200).build();
	}

}
