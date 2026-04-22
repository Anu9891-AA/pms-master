package com.patton.pkg.pms.util;

import java.io.Serializable;

import javax.persistence.Embeddable;

import com.sun.istack.NotNull;

@Embeddable
public class InternActionIdentity implements Serializable {

	@NotNull
	public long actionId;

	@NotNull
	public long internId;

}
