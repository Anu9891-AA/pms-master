package com.patton.pkg.pms.entity;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
//@Entity
//@Table(name = "EXAM_MASTER_TBL")
public class Exam {

	private static Logger LOGGER = LoggerFactory.getLogger(Exam.class);

	@Id
	@GeneratedValue
	@Column(name = "exam_id", nullable = false)
	private Long id;

	@Column(name = "exam_excercise", nullable = false)
	private String exercise;

	@Column(name = "exam_description")
	private String description;

	@Column(name = "goal_long_description")
	private String longDescription;

	@Column(name = "goal_master_tbl_goal_intern_id")
	private Long internId;

	@Column(name = "goal_master_tbl_intern_email")
	private String internEmail;

}
