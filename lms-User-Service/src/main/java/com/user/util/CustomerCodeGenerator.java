package com.user.util;

import org.springframework.stereotype.Component;

@Component
public class CustomerCodeGenerator {

	public String generateCustomerCode(long userId) {
		return String.format("CUS%06d", userId);
	}
}
