package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class Contact implements Serializable {
    private Long id;

    private String code;

    private String ename;

    private String cname;

    private String idcard;

    private String tel;

    private String tel1;

    private String email;

    private String addr;

    private String areaCode;

    private String areaName;

    private String weixinId;

    private String bandingTime;

    private Date joinDate;

    private String licenseNo;

    private String licenseType;

    private String licenseDate;

    private String licenseNum;

    private String licenseReg;

    private Date licenseExaminationDate;

    private Date qualificationExaminationDate;

    private String drvierType;

    private String clearingAccount;

    private String empName;

    private Long empId;

    private String userName;

    private String password;

    private BigDecimal roleId;

    private String isDhy;

    private String type;

    private Date editTime;

    private String remark;

    private Short delStatus;

    private String isjk;

    private String isxc;

    private String issh;

    private String islc;

    private String iswhp;

    private Long costChange;

    private Date dimissionDate;

    private String onJob;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code == null ? null : code.trim();
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename == null ? null : ename.trim();
    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname == null ? null : cname.trim();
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

    public String getTel1() {
        return tel1;
    }

    public void setTel1(String tel1) {
        this.tel1 = tel1 == null ? null : tel1.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email == null ? null : email.trim();
    }

    public String getAddr() {
        return addr;
    }

    public void setAddr(String addr) {
        this.addr = addr == null ? null : addr.trim();
    }

    public String getAreaCode() {
        return areaCode;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode == null ? null : areaCode.trim();
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName == null ? null : areaName.trim();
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

    public String getDrvierType() {
        return drvierType;
    }

    public void setDrvierType(String drvierType) {
        this.drvierType = drvierType == null ? null : drvierType.trim();
    }

    public String getClearingAccount() {
        return clearingAccount;
    }

    public void setClearingAccount(String clearingAccount) {
        this.clearingAccount = clearingAccount == null ? null : clearingAccount.trim();
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName == null ? null : empName.trim();
    }

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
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

    public BigDecimal getRoleId() {
        return roleId;
    }

    public void setRoleId(BigDecimal roleId) {
        this.roleId = roleId;
    }

    public String getIsDhy() {
        return isDhy;
    }

    public void setIsDhy(String isDhy) {
        this.isDhy = isDhy == null ? null : isDhy.trim();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    public Date getEditTime() {
        return editTime;
    }

    public void setEditTime(Date editTime) {
        this.editTime = editTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public Short getDelStatus() {
        return delStatus;
    }

    public void setDelStatus(Short delStatus) {
        this.delStatus = delStatus;
    }

    public String getIsjk() {
        return isjk;
    }

    public void setIsjk(String isjk) {
        this.isjk = isjk == null ? null : isjk.trim();
    }

    public String getIsxc() {
        return isxc;
    }

    public void setIsxc(String isxc) {
        this.isxc = isxc == null ? null : isxc.trim();
    }

    public String getIssh() {
        return issh;
    }

    public void setIssh(String issh) {
        this.issh = issh == null ? null : issh.trim();
    }

    public String getIslc() {
        return islc;
    }

    public void setIslc(String islc) {
        this.islc = islc == null ? null : islc.trim();
    }

    public String getIswhp() {
        return iswhp;
    }

    public void setIswhp(String iswhp) {
        this.iswhp = iswhp == null ? null : iswhp.trim();
    }

    public Long getCostChange() {
        return costChange;
    }

    public void setCostChange(Long costChange) {
        this.costChange = costChange;
    }

    public Date getDimissionDate() {
        return dimissionDate;
    }

    public void setDimissionDate(Date dimissionDate) {
        this.dimissionDate = dimissionDate;
    }

    public String getOnJob() {
        return onJob;
    }

    public void setOnJob(String onJob) {
        this.onJob = onJob == null ? null : onJob.trim();
    }
}