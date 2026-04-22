package com.patton.pkg.pms.error;

public class PlanNotFoundException extends RuntimeException {

    public PlanNotFoundException(String id) {
        super("Plan not found: " + id);
    }
}
