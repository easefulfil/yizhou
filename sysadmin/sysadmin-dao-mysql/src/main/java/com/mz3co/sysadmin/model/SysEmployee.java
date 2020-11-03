package com.mz3co.sysadmin.model;

import java.io.Serializable;
import java.util.Date;

public class SysEmployee implements Serializable {
    private Integer employeeId;

    private String employeeName;

    private String sex;

    private String identifier;

    private Integer employeeDepartment;

    private String employeeDuties;

    private String workGroup;

    private String workGroupDuties;

    private String employeeCellPhone;

    private String employeeOfficePhone;

    private String employeeQq;

    private String email;

    private String fax;

    private String employeeStatus;

    private Integer creatorId;

    private String employeeAccessGroup;

    private Date createTime;

    private String comment;

    private static final long serialVersionUID = 1L;

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName == null ? null : employeeName.trim();
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex == null ? null : sex.trim();
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier == null ? null : identifier.trim();
    }

    public Integer getEmployeeDepartment() {
        return employeeDepartment;
    }

    public void setEmployeeDepartment(Integer employeeDepartment) {
        this.employeeDepartment = employeeDepartment;
    }

    public String getEmployeeDuties() {
        return employeeDuties;
    }

    public void setEmployeeDuties(String employeeDuties) {
        this.employeeDuties = employeeDuties == null ? null : employeeDuties.trim();
    }

    public String getWorkGroup() {
        return workGroup;
    }

    public void setWorkGroup(String workGroup) {
        this.workGroup = workGroup == null ? null : workGroup.trim();
    }

    public String getWorkGroupDuties() {
        return workGroupDuties;
    }

    public void setWorkGroupDuties(String workGroupDuties) {
        this.workGroupDuties = workGroupDuties == null ? null : workGroupDuties.trim();
    }

    public String getEmployeeCellPhone() {
        return employeeCellPhone;
    }

    public void setEmployeeCellPhone(String employeeCellPhone) {
        this.employeeCellPhone = employeeCellPhone == null ? null : employeeCellPhone.trim();
    }

    public String getEmployeeOfficePhone() {
        return employeeOfficePhone;
    }

    public void setEmployeeOfficePhone(String employeeOfficePhone) {
        this.employeeOfficePhone = employeeOfficePhone == null ? null : employeeOfficePhone.trim();
    }

    public String getEmployeeQq() {
        return employeeQq;
    }

    public void setEmployeeQq(String employeeQq) {
        this.employeeQq = employeeQq == null ? null : employeeQq.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email == null ? null : email.trim();
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax == null ? null : fax.trim();
    }

    public String getEmployeeStatus() {
        return employeeStatus;
    }

    public void setEmployeeStatus(String employeeStatus) {
        this.employeeStatus = employeeStatus == null ? null : employeeStatus.trim();
    }

    public Integer getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Integer creatorId) {
        this.creatorId = creatorId;
    }

    public String getEmployeeAccessGroup() {
        return employeeAccessGroup;
    }

    public void setEmployeeAccessGroup(String employeeAccessGroup) {
        this.employeeAccessGroup = employeeAccessGroup == null ? null : employeeAccessGroup.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment == null ? null : comment.trim();
    }
}