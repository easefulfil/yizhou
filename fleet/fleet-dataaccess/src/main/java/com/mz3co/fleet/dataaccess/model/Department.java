package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.util.Date;

public class Department implements Serializable {
    private Long dptId;

    private String dptCode;

    private String dptName;

    private Short delStatus;

    private Date editTime;

    private String dptFunction;

    private static final long serialVersionUID = 1L;

    public Long getDptId() {
        return dptId;
    }

    public void setDptId(Long dptId) {
        this.dptId = dptId;
    }

    public String getDptCode() {
        return dptCode;
    }

    public void setDptCode(String dptCode) {
        this.dptCode = dptCode == null ? null : dptCode.trim();
    }

    public String getDptName() {
        return dptName;
    }

    public void setDptName(String dptName) {
        this.dptName = dptName == null ? null : dptName.trim();
    }

    public Short getDelStatus() {
        return delStatus;
    }

    public void setDelStatus(Short delStatus) {
        this.delStatus = delStatus;
    }

    public Date getEditTime() {
        return editTime;
    }

    public void setEditTime(Date editTime) {
        this.editTime = editTime;
    }

    public String getDptFunction() {
        return dptFunction;
    }

    public void setDptFunction(String dptFunction) {
        this.dptFunction = dptFunction == null ? null : dptFunction.trim();
    }
}