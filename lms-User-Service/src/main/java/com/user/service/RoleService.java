package com.user.service;

import java.util.List;

import javax.validation.Valid;

import com.user.dto.request.CreateRoleRequest;
import com.user.dto.request.UpdateRoleRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.RoleResponse;

public interface RoleService {

	RoleResponse createRole(@Valid CreateRoleRequest request);

	RoleResponse getRoleById(Long id);

	List<RoleResponse> getAllRoles();

	RoleResponse updateRole(long id, @Valid UpdateRoleRequest request);

	ApiResponse activateRole(Long id);

	ApiResponse deactivateRole(long id);

	ApiResponse deleteRole(long id);

}
