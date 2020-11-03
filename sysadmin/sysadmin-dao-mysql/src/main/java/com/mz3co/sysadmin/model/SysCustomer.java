package com.mz3co.sysadmin.model;

import java.io.Serializable;
import java.util.Date;

public class SysCustomer implements Serializable {
    private Integer customerId;

    private Integer companyId;

    private String companyName;

    private String customerName;

    private String sex;

    private String identifier;

    private String duties;

    private String interestedProducts;

    private String target;

    private String cellPhone;

    private String officePhone;

    private String qq;

    private String email;

    private String fax;

    private String type;

    private String status;

    private Integer creatorId;

    private String accessGroup;

    private Date createTime;

    private String comment;

    private Integer counterMan;

    private String winxinOpenid;

    private Date arrivaltime;

    private Date departuretime;

    private String isReception;

    private String isAccommodation;

    private String accommodationRequirement;

    private String accommodation;

    private Date applicationTime;

    private static final long serialVersionUID = 1L;

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public Integer getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Integer companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName == null ? null : companyName.trim();
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName == null ? null : customerName.trim();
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

    public String getDuties() {
        return duties;
    }

    public void setDuties(String duties) {
        this.duties = duties == null ? null : duties.trim();
    }

    public String getInterestedProducts() {
        return interestedProducts;
    }

    public void setInterestedProducts(String interestedProducts) {
        this.interestedProducts = interestedProducts == null ? null : interestedProducts.trim();
    }

    public String getTarget() {
        return target;
    }

    public void setTarget(String target) {
        this.target = target == null ? null : target.trim();
    }

    public String getCellPhone() {
        return cellPhone;
    }

    public void setCellPhone(String cellPhone) {
        this.cellPhone = cellPhone == null ? null : cellPhone.trim();
    }

    public String getOfficePhone() {
        return officePhone;
    }

    public void setOfficePhone(String officePhone) {
        this.officePhone = officePhone == null ? null : officePhone.trim();
    }

    public String getQq() {
        return qq;
    }

    public void setQq(String qq) {
        this.qq = qq == null ? null : qq.trim();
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public Integer getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Integer creatorId) {
        this.creatorId = creatorId;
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

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment == null ? null : comment.trim();
    }

    public Integer getCounterMan() {
        return counterMan;
    }

    public void setCounterMan(Integer counterMan) {
        this.counterMan = counterMan;
    }

    public String getWinxinOpenid() {
        return winxinOpenid;
    }

    public void setWinxinOpenid(String winxinOpenid) {
        this.winxinOpenid = winxinOpenid == null ? null : winxinOpenid.trim();
    }

    public Date getArrivaltime() {
        return arrivaltime;
    }

    public void setArrivaltime(Date arrivaltime) {
        this.arrivaltime = arrivaltime;
    }

    public Date getDeparturetime() {
        return departuretime;
    }

    public void setDeparturetime(Date departuretime) {
        this.departuretime = departuretime;
    }

    public String getIsReception() {
        return isReception;
    }

    public void setIsReception(String isReception) {
        this.isReception = isReception == null ? null : isReception.trim();
    }

    public String getIsAccommodation() {
        return isAccommodation;
    }

    public void setIsAccommodation(String isAccommodation) {
        this.isAccommodation = isAccommodation == null ? null : isAccommodation.trim();
    }

    public String getAccommodationRequirement() {
        return accommodationRequirement;
    }

    public void setAccommodationRequirement(String accommodationRequirement) {
        this.accommodationRequirement = accommodationRequirement == null ? null : accommodationRequirement.trim();
    }

    public String getAccommodation() {
        return accommodation;
    }

    public void setAccommodation(String accommodation) {
        this.accommodation = accommodation == null ? null : accommodation.trim();
    }

    public Date getApplicationTime() {
        return applicationTime;
    }

    public void setApplicationTime(Date applicationTime) {
        this.applicationTime = applicationTime;
    }
}