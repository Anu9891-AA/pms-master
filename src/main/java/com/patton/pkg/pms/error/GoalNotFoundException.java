package com.patton.pkg.pms.error;

public class GoalNotFoundException extends RuntimeException {

    public GoalNotFoundException(String id) {
        super("Goal not found: " + id);
    }
}
