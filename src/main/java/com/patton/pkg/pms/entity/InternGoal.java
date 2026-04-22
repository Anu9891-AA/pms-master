package com.patton.pkg.pms.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.patton.pkg.pms.util.InternGoalIdentity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "INTERN_GOAL_TBL")
public class InternGoal {

	private static Logger LOGGER = LoggerFactory.getLogger(InternGoal.class);

	@EmbeddedId
	private InternGoalIdentity internGoal;

	@Column(name = "goal_name", nullable = false)
	private String goalName;

	@Column(name = "intern_goal_startdate")
	private String startDate;

	@Column(name = "intern_goal_enddate")
	private String endDate;

	@Column(name = "goal_description")
	private String goalDescription;

	@Column(name = "goal_supervisor")
	private String supervisor;

	@Column(name = "goal_mentor")
	private String mentor;

	@Column(name = "goal_councillor")
	private String councillor;

	@Column(name = "goal_tech_support")
	private String techSupport;

	@Column(name = "status")
	private Boolean status;

	@Column(name = "goal_createdby")
	private String createdBy;

	@Column(name = "goal_updatedby")
	private String updatedBy;

	@CreationTimestamp
	@JsonProperty("createdDate")
	private LocalDateTime createdDate;

	@UpdateTimestamp
	@JsonProperty("updatedDate")
	private LocalDateTime updatedDate;

}
