package com.patton.pkg.pms.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "intern_tbl")
public class Intern {

	private static Logger LOGGER = LoggerFactory.getLogger(Intern.class);

	@Id
	@GeneratedValue
	@Column(name = "intern_id", nullable = false)
	private Long id;

	@Column(name = "firstName")
	private String firstName;

	@Column(name = "lastName")
	private String lastName;

	@Column(name = "phone")
	private String phone;

	@Column(name = "email")
	private String email;

	@Column(name = "address")
	private String address;

	@Column(name = "city")
	private String city;

	@Column(name = "state")
	private String state;

	@Column(name = "country")
	private String country;

	@Column(name = "mentor")
	private String mentorName;

	@Column(name = "techSupervisor")
	private String techSupervisor;

	@Column(name = "goal_id")
	private Long goalId;

	@Column(name = "intern_status")
	private String status;

	@Column(name = "intern_createdby")
	private String createdBy;

	@Column(name = "intern_updatedby")
	private String updatedBy;
	@CreationTimestamp
	@JsonProperty("intern_createdtimestamp")
	private LocalDateTime createdDate;

	@UpdateTimestamp
	@JsonProperty("intern_updatedtimestamp")
	private LocalDateTime updatedDate;

}
