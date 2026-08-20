package com.user.service.impl;

import java.util.List;

import javax.transaction.Transactional;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.dto.request.CreateBranchRequest;
import com.user.dto.request.UpdateBranchRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.BranchResponse;
import com.user.entity.Branch;
import com.user.exception.DuplicateResourceException;
import com.user.exception.ResourceNotFoundException;
import com.user.mapper.BranchMapper;
import com.user.repo.BranchRepository;
import com.user.service.BranchService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Transactional
@Service
public class BranchServiceImpl implements BranchService {

	@Autowired
	private final BranchRepository branchRepository;
	@Autowired
	private BranchMapper branchMapper;

	@Override
	public BranchResponse createBranch(@Valid CreateBranchRequest request) {

		// add log
		log.info("Creating new Branch with branch code {}:", request.getBranchCode());

		// check if Branch code already Exist
		if (branchRepository.existsByBranchCode(request.getBranchCode())) {
			throw new DuplicateResourceException("Branch code already Exists {}");
		}

		// check if IFSC already Exist
		if (branchRepository.existsByIfscCode(request.getIfscCode())) {
			throw new DuplicateResourceException("IFSC Code already Exists");
		}

		// check if email already exist
		if (branchRepository.existsByEmail(request.getEmail())) {
			throw new DuplicateResourceException("Email Already Exists");
		}

		// check if phone number already exist
		if (branchRepository.existsByPhoneNumber(request.getPhoneNumber())) {
			throw new ResourceNotFoundException("The Resource Already Exists");
		}

		// Map request to Entity
		Branch branch = branchMapper.toEntity(request);

		// branch set active true
		branch.setActive(true);

		// save branch and take branch in return
		branch = branchRepository.save(branch);

		// add log for successful
		log.info("Created Resource Sucessfully");

		// return branch response
		return branchMapper.toResponse(branch);
	}

	@Override
	@Transactional
	public BranchResponse getBranchById(long id) {

		// add log
		log.info("Fetching Branch by id", id);

		// find branch by id
		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch not found by ID"));

		// return branch response
		return branchMapper.toResponse(branch);
	}

	@Override
	public List<BranchResponse> getAllBranches() {
		
		log.info("Fetching all branches");
		
		List<Branch> branch = branchRepository.findAll();
		
		List<BranchResponse> responselist = branchMapper.toResponse(branch);
		
		return responselist;
	}

	@Override
	public ApiResponse activateBranch(Long id) {
		// find branch by id
		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch not found by ID"));

		// set branch active true
		branch.setActive(true);

		// save updated branch
		branchRepository.save(branch);

		// add log for successful activation
		log.info("The Branch was Activated Sucessfully", id);

		// return success response
		return ApiResponse.builder().status(200).message("The Branch ia Activated").build();
	}

	@Override
	public ApiResponse deactivateBranch(long id) {
		// find branch by id
		Branch branch = branchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Branch not found by ID"));

		// set branch active false
		branch.setActive(false);
		
		// save updated branch
		 branch = branchRepository.save(branch);
		 
		// add log for successful deactivation
		 log.info("The Branch was deactivated");
		 
		// return success response
		return ApiResponse.builder().status(200).build();
	}

	@Override
	public ApiResponse deleteBranch(long id) {

		// find branch by id
		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch not found by ID"));

		// set branch active false
		branch.setActive(false);

		// save updated branch
		branch = branchRepository.save(branch);

		// add log for successful deletion
		log.info("The Branch is deleted Sucessfully");

		// return success response
		return ApiResponse.builder().status(200).message("Branch Deleted Sucessfully").build();
	}

	@Override
	public BranchResponse updateBranch(long id, @Valid UpdateBranchRequest request) {

		log.info("Updating the Branch:");

		if (branchRepository.existsById(id)) {
			throw new ResourceNotFoundException("Branch not available");
		}

		if (branchRepository.existsByBranchCode(request.getBranchName())) {
			throw new DuplicateResourceException("Branch Already Exists");
		}

		if (branchRepository.existsByIfscCode(request.getIfscCode())) {
			throw new DuplicateResourceException("IFSC Code Already Exists");
		}

		if (branchRepository.existsByEmail(request.getEmail())) {
			throw new DuplicateResourceException("Email Already Exists");
		}

		if (branchRepository.existsByEmail(request.getEmail())) {
			throw new ResourceNotFoundException("The Emaial is already available");
		}

		Branch branch = branchMapper.toEntity(request);

		branch = branchRepository.save(branch);

		log.info("The Resources are Saved Sucessfully");

		return branchMapper.toResponse(branch);
	}

}
