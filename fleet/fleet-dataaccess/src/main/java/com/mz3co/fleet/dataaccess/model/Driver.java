package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class Driver implements Serializable {
    private Long eId;

    private String eCode;

    private String eEname;

    private String eCname;

    private String idcard;

    private String tel;

    private String email;

    private Date joinDate;

    private String licenseNo;

    private String licenseType;

    private String licenseDate;

    private String areaName;

    private String userName;

    private String password;

    private Short delStatus;

    private Date editTime;

    private BigDecimal roleId;

    private String weixinId;

    private String bandingTime;

    private String tel1;

    private String driverAddr;

    private String licenseNum;

    private String licenseReg;

    private String areaCode;

    private String drvierType;

    private Date licenseExaminationDate;

    private Date qualificationExaminationDate;

    private static final long serialVersionUID = 1L;

    public Long geteId() {
        return eId;
    }

    public void seteId(Long eId) {
        this.eId = eId;
    }

    public String geteCode() {
        return eCode;
    }

    public void seteCode(String eCode) {
        this.eCode = eCode == null ? null : eCode.trim();
    }

    public String geteEname() {
        return eEname;
    }

    public void seteEname(String eEname) {
        this.eEname = eEname == null ? null : eEname.trim();
    }

    public String geteCname() {
        return eCname;
    }

    public void seteCname(String eCname) {
        this.eCname = eCname == null ? null : eCname.trim();
    }

    public String getIdcard() {
        return idcard;
    }

    public void setIdcard(String idcard) {
        this.idcard = idcard == null ? null : idcard.trim();
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel == null ? null : tel.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email == null ? null : email.trim();
    }

    public Date getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(Date joinDate) {
        this.joinDate = joinDate;
    }

    public String getLicenseNo() {
        return licenseNo;
    }

    public void setLicenseNo(String licenseNo) {
        this.licenseNo = licenseNo == null ? null : licenseNo.trim();
    }

    public String getLicenseType() {
        return licenseType;
    }

    public void setLicenseType(String licenseType) {
        this.licenseType = licenseType == null ? null : licenseType.trim();
    }

    public String getLicenseDate() {
        return licenseDate;
    }

    public void setLicenseDate(String licenseDate) {
        this.licenseDate = licenseDate == null ? null : licenseDate.trim();
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName == null ? null : areaName.trim();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName == null ? null : userName.trim();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password == null ? null : password.trim();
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

    public BigDecimal getRoleId() {
        return roleId;
    }

    public void setRoleId(BigDecimal roleId) {
        this.roleId = roleId;
    }

    public String getWeixinId() {
        return weixinId;
    }

    public void setWeixinId(String weixinId) {
        this.weixinId = weixinId == null ? null : weixinId.trim();
    }

    public String getBandingTime() {
        return bandingTime;
    }

    public void setBandingTime(String bandingTime) {
        this.bandingTime = bandingTime == null ? null : bandingTime.trim();
    }

    public String getTel1() {
        return tel1;
    }

    public void setTel1(String tel1) {
        this.tel1 = tel1 == null ? null : tel1.trim();
    }

    public String getDriverAddr() {
        return driverAddr;
    }

    public void setDriverAddr(String driverAddr) {
        this.driverAddr = driverAddr == null ? null : driverAddr.trim();
    }

    public String getLicenseNum() {
        return licenseNum;
    }

    public void setLicenseNum(String licenseNum) {
        this.licenseNum = licenseNum == null ? null : licenseNum.trim();
    }

    public String getLicenseReg() {
        return licenseReg;
    }

    public void setLicenseReg(String licenseReg) {
        this.licenseReg = licenseReg == null ? null : licenseReg.trim();
    }

    public String getAreaCode() {
        return areaCode;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode == null ? null : areaCode.trim();
    }

    public String getDrvierType() {
        return drvierType;
    }

    public void setDrvierType(String drvierType) {
        this.drvierType = drvierType == null ? null : drvierType.trim();
    }

    public Date getLicenseExaminationDate() {
        return licenseExaminationDate;
    }

    public void setLicenseExaminationDate(Date licenseExaminationDate) {
        this.licenseExaminationDate = licenseExaminationDate;
    }

    public Date getQualificationExaminationDate() {
        return qualificationExaminationDate;
    }

    public void setQualificationExaminationDate(Date qualificationExaminationDate) {
        this.qualificationExaminationDate = qualificationExaminationDate;
    }
}