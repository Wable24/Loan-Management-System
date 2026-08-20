package com.user.util;

public final class AppConstants {

	private AppConstants() {
		
	}
	
	//Roles
	public static final String ROLE_CUSTOMER = "CUSTOMER";
	public static final String ROLE_ADMIN = "ADMIN";
	
	//Status
	public static final Boolean ACTIVE = true;
	public static final Boolean INACTIVE = true;
	
	//Success message
	public static final String USER_REGISTERED = "User Registered Sucessfully";
	public static final String USER_UPDATED = "User Updated Sucessfully";
	public static final String USER_DELETED = "User deleted Sucessfully";
	public static final String PASSWORD_CHANGED = "Password Changed Sucessfully";
	
	//Error Message
	public static final String USER_NOT_FOUND = "User not found";
	public static final String ROLE_NOT_FOUND = "Role not found";
	public static final String BRANCH_NOT_FOUND = "Branch not found";
}
