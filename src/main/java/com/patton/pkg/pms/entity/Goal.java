package com.patton.pkg.pms.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Goal {

    private String goalId;
    private String goalName;
    private String shortDescription;
    private String longDescription;
    private Integer minimumDuration;
    private Integer maximumDuration;
    /** "Active" | "Inactive" */
    private String goalStatus;
    private String createdDate;
    private String updatedDate;
}
