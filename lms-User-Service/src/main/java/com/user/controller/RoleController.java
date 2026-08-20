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
import org.springframework.web.bind.annotation.RestController;

import com.user.dto.request.CreateRoleRequest;
import com.user.dto.request.UpdateRoleRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.RoleResponse;
import com.user.mapper.RoleMapper;
import com.user.service.RoleService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@Slf4j
public class RoleController {

	@Autowired
	public RoleService roleService;
	@Autowired
	public RoleMapper roleMapper;
	
	@PostMapping
	public ResponseEntity<RoleResponse> createRole(@Valid @RequestBody CreateRoleRequest request){
		
		log.info("REST Request: Create Role");
		
		RoleResponse response = roleService.createRole(request);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<RoleResponse> getRoleById(@PathVariable Long id){
		
		log.info("REST Request: Get Role {}:", id);
		
		RoleResponse response = roleService.getRoleById(id);
	return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping
	public ResponseEntity<List<RoleResponse>> getAllRoles(){
		
		log.info("REST Request: Get All Roles");
		
		List<RoleResponse> response = roleService.getAllRoles();
		
		return ResponseEntity.status(HttpStatus.FOUND).body(response);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<RoleResponse> updateRole(@PathVariable long id, 
			@Valid @RequestBody UpdateRoleRequest request){
		
		log.info("REST Request : Updae Role{}: ", id);
		
		RoleResponse response = roleService.updateRole(id, request);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
	}
	
	@PatchMapping("/{id}/activate")
	public ResponseEntity<ApiResponse> activateRole(@PathVariable Long id){
		
		log.info("REST Request: Activate Role: {}", id);
		
		ApiResponse response = roleService.activateRole(id);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
	}
	
	@PatchMapping("/{id}/deactivate")
	public ResponseEntity<ApiResponse> deactivateRole(@PathVariable long id){
		
		log.info("REST Request: Deactivated Role {}:", id);
		
		ApiResponse response = roleService.deactivateRole(id);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
		
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> deleteRole(@PathVariable long id){
		
		log.info("REST Request: Deleted Role{}:", id);
		
		ApiResponse response = roleService.deleteRole(id);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
}
