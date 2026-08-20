package com.user.controller;

import java.util.List;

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

import com.user.dto.request.CreatePermissionRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.PermissionResponse;
import com.user.service.PermissionService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/permission")
@Slf4j
public class PermissionController {

	@Autowired
	private PermissionService permissionService; 
//	@Autowired
//	private PermissionMapper permissionMapper;
	
	@PostMapping
	public ResponseEntity<PermissionResponse> addPermission(@RequestBody CreatePermissionRequest request){
		
		log.info("REST Request : Permission Added:");
		 
		 PermissionResponse response = permissionService.addPermission(request);
		 
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PermissionResponse> getPermissionById(@PathVariable long id){
		
		log.info("REST Request: Finding Permission by Id");
		
		PermissionResponse response = permissionService.getPermissionById(id);
		
		return ResponseEntity.status(HttpStatus.FOUND).body(response);
	}
	
	@GetMapping
	public ResponseEntity<List<PermissionResponse>> getAllPermission(){
		
		log.info("REST Request: Getting the list of All Permissions");
		
		List<PermissionResponse> response = permissionService.getAllPermission();
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<PermissionResponse> updatePermission(@PathVariable long id){
		
		log.info("REST Request: Updating All the Permissions");
		
		PermissionResponse response = permissionService.updatePermission(id);
		
		return ResponseEntity.status(HttpStatus.CONTINUE).body(response);
	}
	
	@PatchMapping("/{id}/activate")
	public ResponseEntity<ApiResponse> activatePermission(@PathVariable long id){
		
		log.info("REST Request: Permissions are Activated");
		
		ApiResponse response = permissionService.activatePermission(id);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
	}
	
	@PatchMapping("/{id}/deactivate")
	public ResponseEntity<ApiResponse> deactivatePermission(@PathVariable long id){
		
		log.info("REST Request: Permissions deleted");
		
		ApiResponse response = permissionService.deletePermission(id);
		
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> deletePermission(@PathVariable long id){
		
		log.info("REST Request: Permissions Deleted");
		
		ApiResponse response = permissionService.deletePermission(id);
		
		return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(response);
	}
}
