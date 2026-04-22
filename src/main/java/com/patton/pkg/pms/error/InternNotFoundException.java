package com.patton.pkg.pms.error;

public class InternNotFoundException extends RuntimeException {
	
	public InternNotFoundException(Long id) {
		super("User id not found: " + id);
	}
}
