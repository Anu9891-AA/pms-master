package com.patton.pkg.pms.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
//@Entity
//@Table(name = "mentor_tbl")
public class MentorMinutes {

	@Id
	@GeneratedValue
	@Column(name = "meeting_id", nullable = false)
	private Long id;

	@Column(name = "intern_tbl_intern_email")
	private String internEmail;

	@Column(name = "meeting_description")
	private String description;

	@Column(name = "meeting_duration_hours")
	private String totalHours;

	@Column(name = "meeting_duration_mins")
	private String totalDuration;

	@Column(name = "meeting_createdby")
	private String createdBy;

	@Column(name = "meeting_updatedby")
	private String updatedBy;

	@CreationTimestamp
	@JsonProperty("meeting_createdtimestamp")
	private LocalDateTime createdDate;

	@UpdateTimestamp
	@JsonProperty("meeting_updatedtimestamp")
	private LocalDateTime updatedDate;
}
