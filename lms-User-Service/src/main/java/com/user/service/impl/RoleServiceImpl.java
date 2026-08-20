package com.user.service.impl;

import java.util.List;

import javax.transaction.Transactional;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.dto.request.CreateRoleRequest;
import com.user.dto.request.UpdateRoleRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.RoleResponse;
import com.user.entity.Role;
import com.user.exception.DuplicateResourceException;
import com.user.exception.ResourceNotFoundException;
import com.user.mapper.RoleMapper;
import com.user.repo.RoleRepository;
import com.user.service.RoleService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class RoleServiceImpl implements RoleService {

	@Autowired
	private RoleRepository roleRepository;
	@Autowired
	private RoleMapper roleMapper;

	@Override
	public RoleResponse createRole(@Valid CreateRoleRequest request) {

		// add log
		log.info("Created new Role {}: ");

		// find role
		if (roleRepository.existsByRoleName(request.getRoleName())) {
			throw new DuplicateResourceException("Role not Found by Name");
		}

		Role role = roleMapper.toEntity(request);

		role.setActive(true);

		role = roleRepository.save(role);

		log.info("Resource created Sy=ucessfully");

		return roleMapper.toResponse(role);
	}

	@Override
	public RoleResponse getRoleById(Long id) {

		Role role = roleRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Role was not found by ID"));

		role.setActive(true);

		role = roleRepository.save(role);

		log.info("Finding role by ID");

		return roleMapper.toResponse(role);
	}

	@Override
	public List<RoleResponse> getAllRoles() {

		List<Role> role = roleRepository.findAll();
		
		List<RoleResponse> response = roleMapper.toResponse(role);
		return response;
	}

	@Override
	public RoleResponse updateRole(long id, @Valid UpdateRoleRequest request) {

		log.info("Updating the Role");
		
		if(roleRepository.existsByRoleName(request.getRoleName()))
		{
			throw new DuplicateResourceException("Updating the role by ID");
		}
		
		Role role = roleMapper.toEntity(request);
		
		role = roleRepository.save(role);
		
		log.info("Updated Sucessfully");
		
		return roleMapper.toResponse(role);
	}

	@Override
	public ApiResponse activateRole(Long id) {

		Role role = roleRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Resource not found by id"));

		role.setActive(true);

		role = roleRepository.save(role);

		log.info("The Role was activated using ID");

		return ApiResponse.builder().status(200).build();
	}

	@Override
	public ApiResponse deactivateRole(long id) {

		Role role = roleRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("The Role was deactivated according to the ID"));

		role.setActive(false);

		role = roleRepository.save(role);

		log.info("The role was Deactivated according to the ID");

		return ApiResponse.builder().status(200).build();
	}

	@Override
	public ApiResponse deleteRole(long id) {

		Role role = roleRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("The Resource was deleted from the role"));

		role.setActive(false);
		
		role = roleRepository.save(role);
		
		log.info("The Resource was deleted Sucessfully according to the Id");
		
		return ApiResponse.builder().status(200).build();
	}

}
