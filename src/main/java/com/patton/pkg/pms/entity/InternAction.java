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

import com.patton.pkg.pms.util.InternActionIdentity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "INTERN_ACTION_TBL")
public class InternAction {

	private static Logger LOGGER = LoggerFactory.getLogger(InternAction.class);

	@EmbeddedId
	private InternActionIdentity internAction;

	@Column(name = "activity_type", nullable = false)
	private String type;

	@Column(name = "activity_sequence_no", nullable = false)
	private Long seqNo;

	@Column(name = "activity_short_des", nullable = false)
	private String shortDescription;

	@Column(name = "activity_long_des", nullable = false)
	private String longDescription;

	@Column(name = "activity_deadline", nullable = false)
	private LocalDateTime deadline;

	@Column(name = "activity_submitted_date", nullable = false)
	private LocalDateTime submittedDate;

	@Column(name = "action_createdby", nullable = false)
	private String createdBy;

	@Column(name = "action_updatedby", nullable = false)
	private String updatedBy;

	@CreationTimestamp
	@Column(name = "activity_createdtimestamp")
	private LocalDateTime createdAt;

	@UpdateTimestamp
	@Column(name = "activity_updatedtimestamp")
	private LocalDateTime updatedAt;

	@Column(name = "activity_status", nullable = false)
	private Boolean status;

}
