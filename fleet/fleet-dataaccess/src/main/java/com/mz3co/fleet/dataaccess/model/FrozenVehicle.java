package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class FrozenVehicle implements Serializable {
    private BigDecimal id;

    private BigDecimal businessId;

    private String vehicleNo;

    private String vehicleStatus;

    private String ratedTon;

    private String driverCode;

    private String driverName;

    private String clientCode;

    private String clientName;

    private String startFrom;

    private String isOutside;

    private String isTray;

    private String isCarry;

    private String realMileage;

    private String realTon;

    private String realPiece;

    private String outputValue;

    private String outputFrom;

    private String task;

    private Date transportDate;

    private Date entryDate;

    private Date backDate;

    private String isBack;

    private String remark;

    private Short delStatus;

    private String selfCode;

    private String businessCompany;

    private String vehicleType;

    private String singleDouble;

    private String assistant;

    private String transportCompany;

    private String driverTel;

    private String clientEmail;

    private String businessType;

    private String checkSign;

    private String externalRemark;

    private String temperature;

    private String humidity;

    private String goodsDes;

    private String packing;

    private String specification;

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

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo == null ? null : vehicleNo.trim();
    }

    public String getVehicleStatus() {
        return vehicleStatus;
    }

    public void setVehicleStatus(String vehicleStatus) {
        this.vehicleStatus = vehicleStatus == null ? null : vehicleStatus.trim();
    }

    public String getRatedTon() {
        return ratedTon;
    }

    public void setRatedTon(String ratedTon) {
        this.ratedTon = ratedTon == null ? null : ratedTon.trim();
    }

    public String getDriverCode() {
        return driverCode;
    }

    public void setDriverCode(String driverCode) {
        this.driverCode = driverCode == null ? null : driverCode.trim();
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName == null ? null : driverName.trim();
    }

    public String getClientCode() {
        return clientCode;
    }

    public void setClientCode(String clientCode) {
        this.clientCode = clientCode == null ? null : clientCode.trim();
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName == null ? null : clientName.trim();
    }

    public String getStartFrom() {
        return startFrom;
    }

    public void setStartFrom(String startFrom) {
        this.startFrom = startFrom == null ? null : startFrom.trim();
    }

    public String getIsOutside() {
        return isOutside;
    }

    public void setIsOutside(String isOutside) {
        this.isOutside = isOutside == null ? null : isOutside.trim();
    }

    public String getIsTray() {
        return isTray;
    }

    public void setIsTray(String isTray) {
        this.isTray = isTray == null ? null : isTray.trim();
    }

    public String getIsCarry() {
        return isCarry;
    }

    public void setIsCarry(String isCarry) {
        this.isCarry = isCarry == null ? null : isCarry.trim();
    }

    public String getRealMileage() {
        return realMileage;
    }

    public void setRealMileage(String realMileage) {
        this.realMileage = realMileage == null ? null : realMileage.trim();
    }

    public String getRealTon() {
        return realTon;
    }

    public void setRealTon(String realTon) {
        this.realTon = realTon == null ? null : realTon.trim();
    }

    public String getRealPiece() {
        return realPiece;
    }

    public void setRealPiece(String realPiece) {
        this.realPiece = realPiece == null ? null : realPiece.trim();
    }

    public String getOutputValue() {
        return outputValue;
    }

    public void setOutputValue(String outputValue) {
        this.outputValue = outputValue == null ? null : outputValue.trim();
    }

    public String getOutputFrom() {
        return outputFrom;
    }

    public void setOutputFrom(String outputFrom) {
        this.outputFrom = outputFrom == null ? null : outputFrom.trim();
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task == null ? null : task.trim();
    }

    public Date getTransportDate() {
        return transportDate;
    }

    public void setTransportDate(Date transportDate) {
        this.transportDate = transportDate;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public Date getBackDate() {
        return backDate;
    }

    public void setBackDate(Date backDate) {
        this.backDate = backDate;
    }

    public String getIsBack() {
        return isBack;
    }

    public void setIsBack(String isBack) {
        this.isBack = isBack == null ? null : isBack.trim();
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

    public String getSelfCode() {
        return selfCode;
    }

    public void setSelfCode(String selfCode) {
        this.selfCode = selfCode == null ? null : selfCode.trim();
    }

    public String getBusinessCompany() {
        return businessCompany;
    }

    public void setBusinessCompany(String businessCompany) {
        this.businessCompany = businessCompany == null ? null : businessCompany.trim();
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType == null ? null : vehicleType.trim();
    }

    public String getSingleDouble() {
        return singleDouble;
    }

    public void setSingleDouble(String singleDouble) {
        this.singleDouble = singleDouble == null ? null : singleDouble.trim();
    }

    public String getAssistant() {
        return assistant;
    }

    public void setAssistant(String assistant) {
        this.assistant = assistant == null ? null : assistant.trim();
    }

    public String getTransportCompany() {
        return transportCompany;
    }

    public void setTransportCompany(String transportCompany) {
        this.transportCompany = transportCompany == null ? null : transportCompany.trim();
    }

    public String getDriverTel() {
        return driverTel;
    }

    public void setDriverTel(String driverTel) {
        this.driverTel = driverTel == null ? null : driverTel.trim();
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail == null ? null : clientEmail.trim();
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType == null ? null : businessType.trim();
    }

    public String getCheckSign() {
        return checkSign;
    }

    public void setCheckSign(String checkSign) {
        this.checkSign = checkSign == null ? null : checkSign.trim();
    }

    public String getExternalRemark() {
        return externalRemark;
    }

    public void setExternalRemark(String externalRemark) {
        this.externalRemark = externalRemark == null ? null : externalRemark.trim();
    }

    public String getTemperature() {
        return temperature;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature == null ? null : temperature.trim();
    }

    public String getHumidity() {
        return humidity;
    }

    public void setHumidity(String humidity) {
        this.humidity = humidity == null ? null : humidity.trim();
    }

    public String getGoodsDes() {
        return goodsDes;
    }

    public void setGoodsDes(String goodsDes) {
        this.goodsDes = goodsDes == null ? null : goodsDes.trim();
    }

    public String getPacking() {
        return packing;
    }

    public void setPacking(String packing) {
        this.packing = packing == null ? null : packing.trim();
    }

    public String getSpecification() {
        return specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification == null ? null : specification.trim();
    }
}