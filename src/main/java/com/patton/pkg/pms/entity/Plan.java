package com.patton.pkg.pms.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Plan {

    private String planId;
    /** Parent goal UUID */
    private String goalId;
    private String name;
    /** "Beginner" | "Intermediate" | "Advanced" */
    private String level;
    private String shortDescription;
    private String longDescription;
    private String createdDate;
    private String updatedDate;
}
