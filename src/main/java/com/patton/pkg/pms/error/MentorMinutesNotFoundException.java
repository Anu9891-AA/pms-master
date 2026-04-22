package com.patton.pkg.pms.error;

public class MentorMinutesNotFoundException extends RuntimeException {

	public MentorMinutesNotFoundException(Long id) {
		super("MentorMinutes id not found: " + id);
	}
}
