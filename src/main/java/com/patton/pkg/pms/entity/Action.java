package com.patton.pkg.pms.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Action {

    private String actionId;
    /** Parent plan UUID *
    private String planId;
    private Integer seqNo;
    private String name;
    /** "Learning" | "Hands-on" | "Assessment" */
    private String type;
    private String shortDescription;
    private String longDescription;
    private Integer minimumDuration;
    private Integer maximumDuration;
    /** "Not Started" | "In Progress" | "Completed" */
    private String status;
    private String createdDate;
    private String updatedDate;
}
