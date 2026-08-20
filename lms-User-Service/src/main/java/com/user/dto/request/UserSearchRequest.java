package com.user.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserSearchRequest {

	private String customercode;
	
	private String firstName;
	
	private String lastName;
	
	private String email;
	
	private String mmobileNumber;
	
	private Boolean active;
	
	private long roleId;
	
	private long branchId;
	
	private Integer page = 0;
	
	private Integer size = 10;
	
	private String sortBy = "createdAt";
	
	private String sortDirection = "DESC";
}
