package com.patton.pkg.pms.error;

public class ActionNotFoundException extends RuntimeException {

	public ActionNotFoundException(Long id) {
		super("Action id not found: " + id);
	}
}
