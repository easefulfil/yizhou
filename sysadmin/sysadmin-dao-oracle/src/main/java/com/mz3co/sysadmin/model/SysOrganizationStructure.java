package com.mz3co.sysadmin.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class SysOrganizationStructure implements Serializable {
    private BigDecimal osId;

    private String superior;

    private String fullName;

    private String name;

    private String status;

    private BigDecimal creator;

    private String accessGroup;

    private Date createTime;

    private String address;

    private String phone;

    private String head;

    private BigDecimal contacts;

    private static final long serialVersionUID = 1L;

    public BigDecimal getOsId() {
        return osId;
    }

    public void setOsId(BigDecimal osId) {
        this.osId = osId;
    }

    public String getSuperior() {
        return superior;
    }

    public void setSuperior(String superior) {
        this.superior = superior == null ? null : superior.trim();
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName == null ? null : fullName.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public BigDecimal getCreator() {
        return creator;
    }

    public void setCreator(BigDecimal creator) {
        this.creator = creator;
    }

    public String getAccessGroup() {
        return accessGroup;
    }

    public void setAccessGroup(String accessGroup) {
        this.accessGroup = accessGroup == null ? null : accessGroup.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address == null ? null : address.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone == null ? null : phone.trim();
    }

    public String getHead() {
        return head;
    }

    public void setHead(String head) {
        this.head = head == null ? null : head.trim();
    }

    public BigDecimal getContacts() {
        return contacts;
    }

    public void setContacts(BigDecimal contacts) {
        this.contacts = contacts;
    }
}