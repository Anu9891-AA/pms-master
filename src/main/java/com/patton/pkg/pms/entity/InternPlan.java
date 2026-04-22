package com.patton.pkg.pms.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.patton.pkg.pms.util.InternPlanIdentity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "intern_plan_tbl")
public class InternPlan {

	private static Logger LOGGER = LoggerFactory.getLogger(InternPlan.class);

	@EmbeddedId
	private InternPlanIdentity internPlan;

	@Column(name = "plan_name", nullable = false)
	private String name;

	@Column(name = "plan_level", nullable = false)
	private Long level;

	@Column(name = "plan_scope", nullable = false)
	private String scope;

	@Column(name = "plan_description")
	private String description;

	@Column(name = "plan_createdby", nullable = false)
	private String createdBy;

	@Column(name = "plan_updatedby", nullable = false)
	private String updatedBy;

	@Column(name = "plan_status", nullable = false)
	private String status;

	@Column(name = "plan_createdtimestamp")
	private LocalDateTime createdDate;

	@Column(name = "plan_updatedtimestamp")
	private LocalDateTime updatedDate;

}
