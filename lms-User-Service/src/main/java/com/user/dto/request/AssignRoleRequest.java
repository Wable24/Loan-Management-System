package com.user.dto.request;



import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignRoleRequest {

	@NotNull(message = "User ID is Required")
	private  long userId;
	
	@NotNull(message = "Role ID is Required")
	private long roleId;
}
