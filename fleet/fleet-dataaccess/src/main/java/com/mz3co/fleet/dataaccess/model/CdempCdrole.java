package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;

public class CdempCdrole implements Serializable {
    private BigDecimal id;

    private BigDecimal cdroleId;

    private Long cduserId;

    private Short delStatus;

    private static final long serialVersionUID = 1L;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getCdroleId() {
        return cdroleId;
    }

    public void setCdroleId(BigDecimal cdroleId) {
        this.cdroleId = cdroleId;
    }

    public Long getCduserId() {
        return cduserId;
    }

    public void setCduserId(Long cduserId) {
        this.cduserId = cduserId;
    }

    public Short getDelStatus() {
        return delStatus;
    }

    public void setDelStatus(Short delStatus) {
        this.delStatus = delStatus;
    }
}