package com.patton.pkg.pms.util;

import java.io.Serializable;

import javax.persistence.Embeddable;

import com.sun.istack.NotNull;

@Embeddable
public class InternGoalIdentity implements Serializable {

	@NotNull
	public long goalId;

	@NotNull
	public long internId;

}
