package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;

public class CdroleCdresources implements Serializable {
    private BigDecimal id;

    private BigDecimal roleId;

    private BigDecimal resourcesId;

    private Short delStatus;
    private Cdresources resources;//  涓昏

    private static final long serialVersionUID = 1L;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getRoleId() {
        return roleId;
    }

    public void setRoleId(BigDecimal roleId) {
        this.roleId = roleId;
    }

    public BigDecimal getResourcesId() {
        return resourcesId;
    }

    public void setResourcesId(BigDecimal resourcesId) {
        this.resourcesId = resourcesId;
    }

    public Short getDelStatus() {
        return delStatus;
    }

    public void setDelStatus(Short delStatus) {
        this.delStatus = delStatus;
    }

	public Cdresources getResources() {
		return resources;
	}

	public void setResources(Cdresources resources) {
		this.resources = resources;
	}
}