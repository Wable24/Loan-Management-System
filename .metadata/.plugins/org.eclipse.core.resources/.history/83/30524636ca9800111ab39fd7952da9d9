package com.user.service;

import java.util.List;

import javax.validation.Valid;

import com.user.dto.request.CreateBranchRequest;
import com.user.dto.request.UpdateBranchRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.BranchResponse;

public interface BranchService {

	BranchResponse createBranch(@Valid CreateBranchRequest request);

	BranchResponse getBranchById(long id);

	List<BranchResponse> getAllBranches();

	ApiResponse activateBranch(Long id);

	ApiResponse deactivateBranch(long id);

	ApiResponse deleteBranch(long id);

	BranchResponse updateBranch(long id, @Valid UpdateBranchRequest request);

}
