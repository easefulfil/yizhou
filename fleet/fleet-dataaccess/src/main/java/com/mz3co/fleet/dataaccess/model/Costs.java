package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class Costs implements Serializable {
    private BigDecimal id;

    private String fleetName;

    private String chargeName;

    private String inExp;

    private String costName;

    private String costMoney;

    private Date happenDate;

    private String remark;

    private String checkFlag;

    private String verificat;

    private Short delStatus;

    private BigDecimal businessId;

    private Short isCarry;

    private BigDecimal carryId;

    private String invoiceNo;

    private String carryType;

    private String businessType;

    private String monthAccountId;

    private BigDecimal vehicleId;

    private Short isFormal;

    private BigDecimal formalId;

    private BigDecimal caculateCostId;

    private String feeRate;

    private static final long serialVersionUID = 1L;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getFleetName() {
        return fleetName;
    }

    public void setFleetName(String fleetName) {
        this.fleetName = fleetName == null ? null : fleetName.trim();
    }

    public String getChargeName() {
        return chargeName;
    }

    public void setChargeName(String chargeName) {
        this.chargeName = chargeName == null ? null : chargeName.trim();
    }

    public String getInExp() {
        return inExp;
    }

    public void setInExp(String inExp) {
        this.inExp = inExp == null ? null : inExp.trim();
    }

    public String getCostName() {
        return costName;
    }

    public void setCostName(String costName) {
        this.costName = costName == null ? null : costName.trim();
    }

    public String getCostMoney() {
        return costMoney;
    }

    public void setCostMoney(String costMoney) {
        this.costMoney = costMoney == null ? null : costMoney.trim();
    }

    public Date getHappenDate() {
        return happenDate;
    }

    public void setHappenDate(Date happenDate) {
        this.happenDate = happenDate;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public String getCheckFlag() {
        return checkFlag;
    }

    public void setCheckFlag(String checkFlag) {
        this.checkFlag = checkFlag == null ? null : checkFlag.trim();
    }

    public String getVerificat() {
        return verificat;
    }

    public void setVerificat(String verificat) {
        this.verificat = verificat == null ? null : verificat.trim();
    }

    public Short getDelStatus() {
        return delStatus;
    }

    public void setDelStatus(Short delStatus) {
        this.delStatus = delStatus;
    }

    public BigDecimal getBusinessId() {
        return businessId;
    }

    public void setBusinessId(BigDecimal businessId) {
        this.businessId = businessId;
    }

    public Short getIsCarry() {
        return isCarry;
    }

    public void setIsCarry(Short isCarry) {
        this.isCarry = isCarry;
    }

    public BigDecimal getCarryId() {
        return carryId;
    }

    public void setCarryId(BigDecimal carryId) {
        this.carryId = carryId;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo == null ? null : invoiceNo.trim();
    }

    public String getCarryType() {
        return carryType;
    }

    public void setCarryType(String carryType) {
        this.carryType = carryType == null ? null : carryType.trim();
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType == null ? null : businessType.trim();
    }

    public String getMonthAccountId() {
        return monthAccountId;
    }

    public void setMonthAccountId(String monthAccountId) {
        this.monthAccountId = monthAccountId == null ? null : monthAccountId.trim();
    }

    public BigDecimal getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(BigDecimal vehicleId) {
        this.vehicleId = vehicleId;
    }

    public Short getIsFormal() {
        return isFormal;
    }

    public void setIsFormal(Short isFormal) {
        this.isFormal = isFormal;
    }

    public BigDecimal getFormalId() {
        return formalId;
    }

    public void setFormalId(BigDecimal formalId) {
        this.formalId = formalId;
    }

    public BigDecimal getCaculateCostId() {
        return caculateCostId;
    }

    public void setCaculateCostId(BigDecimal caculateCostId) {
        this.caculateCostId = caculateCostId;
    }

    public String getFeeRate() {
        return feeRate;
    }

    public void setFeeRate(String feeRate) {
        this.feeRate = feeRate == null ? null : feeRate.trim();
    }
}