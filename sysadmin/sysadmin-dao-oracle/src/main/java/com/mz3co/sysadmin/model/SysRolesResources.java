package com.mz3co.sysadmin.model;

import java.io.Serializable;
import java.math.BigDecimal;

public class SysRolesResources implements Serializable {
    private BigDecimal id;

    private BigDecimal rid;

    private BigDecimal resid;

    private BigDecimal organizationId;

    private String status;

    private static final long serialVersionUID = 1L;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getRid() {
        return rid;
    }

    public void setRid(BigDecimal rid) {
        this.rid = rid;
    }

    public BigDecimal getResid() {
        return resid;
    }

    public void setResid(BigDecimal resid) {
        this.resid = resid;
    }

    public BigDecimal getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(BigDecimal organizationId) {
        this.organizationId = organizationId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }
}