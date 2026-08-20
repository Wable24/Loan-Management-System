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

import com.user.dto.request.CreateBranchRequest;
import com.user.dto.request.UpdateBranchRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.BranchResponse;
import com.user.service.BranchService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/branch")
@Slf4j
@RequiredArgsConstructor
public class BranchController {

	@Autowired
	public BranchService branchService;

	@PostMapping
	public ResponseEntity<BranchResponse> createBranch(@Valid @RequestBody CreateBranchRequest request) {

		
		log.info("REST Request : Create Branch");

		BranchResponse response = branchService.createBranch(request);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<BranchResponse> getBranchById(@PathVariable long id) {

		log.info("REST Request : Get Branch{}", id);

		BranchResponse response = branchService.getBranchById(id);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping
	public ResponseEntity<List<BranchResponse>> getAllBranches() {
		log.info("REST Request: Get All branches");

		List<BranchResponse> response = branchService.getAllBranches();
		return ResponseEntity.status(HttpStatus.FOUND).body(response);
	}

	@PutMapping("/{id}")
	public ResponseEntity<BranchResponse> updateBranch(@PathVariable long id,
			@Valid @RequestBody UpdateBranchRequest request) {

		log.info("REST Request : Update Branch {}", id);

		BranchResponse response = branchService.updateBranch(id, request);

		return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
	}

	@PatchMapping("/{id}/activate")
	public ResponseEntity<ApiResponse> activateBranch(@PathVariable Long id) {

		log.info("REST Request : Activate Branch {}", id);

		ApiResponse response = branchService.activateBranch(id);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
	}

	@PatchMapping("/{id}")
	public ResponseEntity<ApiResponse> deactivateBranch(
			@PathVariable long id){
		log.info("REST Request : Deactivate Branch {}", id);
		
		ApiResponse response = branchService.deactivateBranch(id);
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
                

	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> deleteBranch(
			@PathVariable long id){
		
		log.info("REST Request : Delete Branch {}", id);

		ApiResponse response = branchService.deleteBranch(id);
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
	}
}