package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class DanVehicleFormal implements Serializable {
    private BigDecimal id;

    private String fleetName;

    private String vehicleNo;

    private String driverName;

    private Long driverTel;

    private String clientName;

    private String clientEmail;

    private String clientTel;

    private String billNo;

    private String boxNo;

    private String sealNo;

    private String boxType;

    private Date closingDate;

    private String reachTime;

    private String leaveTime;

    private String entryTime;

    private String checkSign;

    private Long factoryTel;

    private String whiteCon;

    private String voy;

    private String vessel;

    private String entryAddr;

    private String waybillStatus;

    private String amount;

    private String ton;

    private String cube;

    private String businessType;

    private String carryType;

    private String product;

    private String inOrOut;

    private String startAddr;

    private String endAddr;

    private String endTime;

    private String putType;

    private String money;

    private String moneyTotal;

    private String carryRate;

    private String miles;

    private String backFlag;

    private String selfCode;

    private String startTime;

    private String remark;

    private String otherCost;

    private String editTime;

    private String editName;

    private String externalVehicle;

    private Short delStatus;

    private BigDecimal businessId;

    private String moneyOut;

    private String milesOut;

    private String carryRateOut;

    private String pack;

    private String standard;

    private String lot;

    private String danRank;

    private String unloadTon;

    private String unloadCube;

    private String priceType;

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

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo == null ? null : vehicleNo.trim();
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName == null ? null : driverName.trim();
    }

    public Long getDriverTel() {
        return driverTel;
    }

    public void setDriverTel(Long driverTel) {
        this.driverTel = driverTel;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName == null ? null : clientName.trim();
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail == null ? null : clientEmail.trim();
    }

    public String getClientTel() {
        return clientTel;
    }

    public void setClientTel(String clientTel) {
        this.clientTel = clientTel == null ? null : clientTel.trim();
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo == null ? null : billNo.trim();
    }

    public String getBoxNo() {
        return boxNo;
    }

    public void setBoxNo(String boxNo) {
        this.boxNo = boxNo == null ? null : boxNo.trim();
    }

    public String getSealNo() {
        return sealNo;
    }

    public void setSealNo(String sealNo) {
        this.sealNo = sealNo == null ? null : sealNo.trim();
    }

    public String getBoxType() {
        return boxType;
    }

    public void setBoxType(String boxType) {
        this.boxType = boxType == null ? null : boxType.trim();
    }

    public Date getClosingDate() {
        return closingDate;
    }

    public void setClosingDate(Date closingDate) {
        this.closingDate = closingDate;
    }

    public String getReachTime() {
        return reachTime;
    }

    public void setReachTime(String reachTime) {
        this.reachTime = reachTime == null ? null : reachTime.trim();
    }

    public String getLeaveTime() {
        return leaveTime;
    }

    public void setLeaveTime(String leaveTime) {
        this.leaveTime = leaveTime == null ? null : leaveTime.trim();
    }

    public String getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(String entryTime) {
        this.entryTime = entryTime == null ? null : entryTime.trim();
    }

    public String getCheckSign() {
        return checkSign;
    }

    public void setCheckSign(String checkSign) {
        this.checkSign = checkSign == null ? null : checkSign.trim();
    }

    public Long getFactoryTel() {
        return factoryTel;
    }

    public void setFactoryTel(Long factoryTel) {
        this.factoryTel = factoryTel;
    }

    public String getWhiteCon() {
        return whiteCon;
    }

    public void setWhiteCon(String whiteCon) {
        this.whiteCon = whiteCon == null ? null : whiteCon.trim();
    }

    public String getVoy() {
        return voy;
    }

    public void setVoy(String voy) {
        this.voy = voy == null ? null : voy.trim();
    }

    public String getVessel() {
        return vessel;
    }

    public void setVessel(String vessel) {
        this.vessel = vessel == null ? null : vessel.trim();
    }

    public String getEntryAddr() {
        return entryAddr;
    }

    public void setEntryAddr(String entryAddr) {
        this.entryAddr = entryAddr == null ? null : entryAddr.trim();
    }

    public String getWaybillStatus() {
        return waybillStatus;
    }

    public void setWaybillStatus(String waybillStatus) {
        this.waybillStatus = waybillStatus == null ? null : waybillStatus.trim();
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount == null ? null : amount.trim();
    }

    public String getTon() {
        return ton;
    }

    public void setTon(String ton) {
        this.ton = ton == null ? null : ton.trim();
    }

    public String getCube() {
        return cube;
    }

    public void setCube(String cube) {
        this.cube = cube == null ? null : cube.trim();
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType == null ? null : businessType.trim();
    }

    public String getCarryType() {
        return carryType;
    }

    public void setCarryType(String carryType) {
        this.carryType = carryType == null ? null : carryType.trim();
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product == null ? null : product.trim();
    }

    public String getInOrOut() {
        return inOrOut;
    }

    public void setInOrOut(String inOrOut) {
        this.inOrOut = inOrOut == null ? null : inOrOut.trim();
    }

    public String getStartAddr() {
        return startAddr;
    }

    public void setStartAddr(String startAddr) {
        this.startAddr = startAddr == null ? null : startAddr.trim();
    }

    public String getEndAddr() {
        return endAddr;
    }

    public void setEndAddr(String endAddr) {
        this.endAddr = endAddr == null ? null : endAddr.trim();
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime == null ? null : endTime.trim();
    }

    public String getPutType() {
        return putType;
    }

    public void setPutType(String putType) {
        this.putType = putType == null ? null : putType.trim();
    }

    public String getMoney() {
        return money;
    }

    public void setMoney(String money) {
        this.money = money == null ? null : money.trim();
    }

    public String getMoneyTotal() {
        return moneyTotal;
    }

    public void setMoneyTotal(String moneyTotal) {
        this.moneyTotal = moneyTotal == null ? null : moneyTotal.trim();
    }

    public String getCarryRate() {
        return carryRate;
    }

    public void setCarryRate(String carryRate) {
        this.carryRate = carryRate == null ? null : carryRate.trim();
    }

    public String getMiles() {
        return miles;
    }

    public void setMiles(String miles) {
        this.miles = miles == null ? null : miles.trim();
    }

    public String getBackFlag() {
        return backFlag;
    }

    public void setBackFlag(String backFlag) {
        this.backFlag = backFlag == null ? null : backFlag.trim();
    }

    public String getSelfCode() {
        return selfCode;
    }

    public void setSelfCode(String selfCode) {
        this.selfCode = selfCode == null ? null : selfCode.trim();
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime == null ? null : startTime.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public String getOtherCost() {
        return otherCost;
    }

    public void setOtherCost(String otherCost) {
        this.otherCost = otherCost == null ? null : otherCost.trim();
    }

    public String getEditTime() {
        return editTime;
    }

    public void setEditTime(String editTime) {
        this.editTime = editTime == null ? null : editTime.trim();
    }

    public String getEditName() {
        return editName;
    }

    public void setEditName(String editName) {
        this.editName = editName == null ? null : editName.trim();
    }

    public String getExternalVehicle() {
        return externalVehicle;
    }

    public void setExternalVehicle(String externalVehicle) {
        this.externalVehicle = externalVehicle == null ? null : externalVehicle.trim();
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

    public String getMoneyOut() {
        return moneyOut;
    }

    public void setMoneyOut(String moneyOut) {
        this.moneyOut = moneyOut == null ? null : moneyOut.trim();
    }

    public String getMilesOut() {
        return milesOut;
    }

    public void setMilesOut(String milesOut) {
        this.milesOut = milesOut == null ? null : milesOut.trim();
    }

    public String getCarryRateOut() {
        return carryRateOut;
    }

    public void setCarryRateOut(String carryRateOut) {
        this.carryRateOut = carryRateOut == null ? null : carryRateOut.trim();
    }

    public String getPack() {
        return pack;
    }

    public void setPack(String pack) {
        this.pack = pack == null ? null : pack.trim();
    }

    public String getStandard() {
        return standard;
    }

    public void setStandard(String standard) {
        this.standard = standard == null ? null : standard.trim();
    }

    public String getLot() {
        return lot;
    }

    public void setLot(String lot) {
        this.lot = lot == null ? null : lot.trim();
    }

    public String getDanRank() {
        return danRank;
    }

    public void setDanRank(String danRank) {
        this.danRank = danRank == null ? null : danRank.trim();
    }

    public String getUnloadTon() {
        return unloadTon;
    }

    public void setUnloadTon(String unloadTon) {
        this.unloadTon = unloadTon == null ? null : unloadTon.trim();
    }

    public String getUnloadCube() {
        return unloadCube;
    }

    public void setUnloadCube(String unloadCube) {
        this.unloadCube = unloadCube == null ? null : unloadCube.trim();
    }

    public String getPriceType() {
        return priceType;
    }

    public void setPriceType(String priceType) {
        this.priceType = priceType == null ? null : priceType.trim();
    }
}