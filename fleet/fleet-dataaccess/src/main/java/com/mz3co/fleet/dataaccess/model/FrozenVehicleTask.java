package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class FrozenVehicleTask implements Serializable {
    private BigDecimal id;

    private BigDecimal businessId;

    private String areaName;

    private String areaCode;

    private String addrName;

    private String addrCode;

    private String unloadName;

    private String unloadCode;

    private String standardMileage;

    private BigDecimal pieceNum;

    private BigDecimal costRate;

    private BigDecimal orderNum;

    private String taskMileage;

    private BigDecimal taskTon;

    private String taskOutput;

    private Short delStatus;

    private String transportBill;

    private String agreement;

    private String startFrom;

    private String amount;

    private Date startDate;

    private Date endDate;

    private BigDecimal frozenvehicleid;

    private String transportType;

    private BigDecimal standardRate;

    private String standardOutput;

    private static final long serialVersionUID = 1L;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getBusinessId() {
        return businessId;
    }

    public void setBusinessId(BigDecimal businessId) {
        this.businessId = businessId;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName == null ? null : areaName.trim();
    }

    public String getAreaCode() {
        return areaCode;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode == null ? null : areaCode.trim();
    }

    public String getAddrName() {
        return addrName;
    }

    public void setAddrName(String addrName) {
        this.addrName = addrName == null ? null : addrName.trim();
    }

    public String getAddrCode() {
        return addrCode;
    }

    public void setAddrCode(String addrCode) {
        this.addrCode = addrCode == null ? null : addrCode.trim();
    }

    public String getUnloadName() {
        return unloadName;
    }

    public void setUnloadName(String unloadName) {
        this.unloadName = unloadName == null ? null : unloadName.trim();
    }

    public String getUnloadCode() {
        return unloadCode;
    }

    public void setUnloadCode(String unloadCode) {
        this.unloadCode = unloadCode == null ? null : unloadCode.trim();
    }

    public String getStandardMileage() {
        return standardMileage;
    }

    public void setStandardMileage(String standardMileage) {
        this.standardMileage = standardMileage == null ? null : standardMileage.trim();
    }

    public BigDecimal getPieceNum() {
        return pieceNum;
    }

    public void setPieceNum(BigDecimal pieceNum) {
        this.pieceNum = pieceNum;
    }

    public BigDecimal getCostRate() {
        return costRate;
    }

    public void setCostRate(BigDecimal costRate) {
        this.costRate = costRate;
    }

    public BigDecimal getOrderNum() {
        return orderNum;
    }

    public void setOrderNum(BigDecimal orderNum) {
        this.orderNum = orderNum;
    }

    public String getTaskMileage() {
        return taskMileage;
    }

    public void setTaskMileage(String taskMileage) {
        this.taskMileage = taskMileage == null ? null : taskMileage.trim();
    }

    public BigDecimal getTaskTon() {
        return taskTon;
    }

    public void setTaskTon(BigDecimal taskTon) {
        this.taskTon = taskTon;
    }

    public String getTaskOutput() {
        return taskOutput;
    }

    public void setTaskOutput(String taskOutput) {
        this.taskOutput = taskOutput == null ? null : taskOutput.trim();
    }

    public Short getDelStatus() {
        return delStatus;
    }

    public void setDelStatus(Short delStatus) {
        this.delStatus = delStatus;
    }

    public String getTransportBill() {
        return transportBill;
    }

    public void setTransportBill(String transportBill) {
        this.transportBill = transportBill == null ? null : transportBill.trim();
    }

    public String getAgreement() {
        return agreement;
    }

    public void setAgreement(String agreement) {
        this.agreement = agreement == null ? null : agreement.trim();
    }

    public String getStartFrom() {
        return startFrom;
    }

    public void setStartFrom(String startFrom) {
        this.startFrom = startFrom == null ? null : startFrom.trim();
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount == null ? null : amount.trim();
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public BigDecimal getFrozenvehicleid() {
        return frozenvehicleid;
    }

    public void setFrozenvehicleid(BigDecimal frozenvehicleid) {
        this.frozenvehicleid = frozenvehicleid;
    }

    public String getTransportType() {
        return transportType;
    }

    public void setTransportType(String transportType) {
        this.transportType = transportType == null ? null : transportType.trim();
    }

    public BigDecimal getStandardRate() {
        return standardRate;
    }

    public void setStandardRate(BigDecimal standardRate) {
        this.standardRate = standardRate;
    }

    public String getStandardOutput() {
        return standardOutput;
    }

    public void setStandardOutput(String standardOutput) {
        this.standardOutput = standardOutput == null ? null : standardOutput.trim();
    }
}