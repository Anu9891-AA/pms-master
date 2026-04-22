package com.patton.pkg.pms.util;

import java.io.Serializable;

import javax.persistence.Embeddable;

import com.sun.istack.NotNull;

@Embeddable
public class InternPlanIdentity implements Serializable {

	@NotNull
	public long planId;

	@NotNull
	public long internId;

}
