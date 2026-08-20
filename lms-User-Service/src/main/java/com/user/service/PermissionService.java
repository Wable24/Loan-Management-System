package com.user.service;

import java.util.List;

import com.user.dto.request.CreatePermissionRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.PermissionResponse;

public interface PermissionService {

	PermissionResponse addPermission(CreatePermissionRequest request);

	PermissionResponse getPermissionById(long id);

	List<PermissionResponse> getAllPermission();

	PermissionResponse updatePermission(long id);

	ApiResponse activatePermission(long id);

	ApiResponse deactivatePermission(long id);

	ApiResponse deletePermission(long id);

}
