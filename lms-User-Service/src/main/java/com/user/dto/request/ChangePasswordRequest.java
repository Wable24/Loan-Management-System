package com.user.dto.request;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChangePasswordRequest {

	@NotBlank(message = "Current password is Required")
	private String currentPassword;
	
	@NotBlank(message = "New Password is required")
	@Size(min = 8, max =  20, 
	message = "Password must be between 8 and 20 characters")
	@Pattern(
			regexp =  "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).*$",
			message = "Password must contain uppercase, lowercase, number and special character"
			)
	private String newPassword;
	
	@NotBlank(message = "COnfirm Password is required")
	private String confirmPassword;
}
