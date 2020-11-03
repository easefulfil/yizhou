package com.mz3co.fleet.admin.httpModel;

import java.math.BigDecimal;

public class HttpFactoryCombox {
	private BigDecimal id;
	private String name;
	private String type;

	public BigDecimal getId() {
		return id;
	}

	public void setId(BigDecimal id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
}
