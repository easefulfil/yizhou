package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class Vehicle implements Serializable {
    private BigDecimal id;

    private String vehicleNo;

    private String insurer;

    private String vehicleType;

    private String ownCompany;

    private String owenDate;

    private String engineNo;

    private String serviceNo;

    private String examineSeasonDate1;

    private String examineSeasonDate2;

    private String examineSeasonDate3;

    private String examineSeasonDate4;

    private String serviceExamineDate1;

    private String serviceExamineDate2;

    private String examineResult;

    private String vehicleTon;

    private String isDhy;

    private String isJk;

    private String trayNum;

    private String gpsSim;

    private String trailerNo;

    private String driver;

    private String driverTel;

    private String replaceDriver;

    private String deputyDriver;

    private String replaceDriverTel;

    private String deputyDriverTel;

    private String supercargo;

    private String selfCode;

    private String insuranceDateStart;

    private String maxCigaretteNum;

    private String serviceFileNo;

    private String frameNo;

    private String purchaseNo;

    private String handFrameNo;

    private String gradeEvaluation;

    private String licenseNumberHand;

    private String profileDimensions;

    private String carDemensions;

    private String tankTest;

    private String buyDate;

    private String vehicleNumber;

    private String vehicleLable;

    private String vehicleInSize;

    private String vehicleOutSize;

    private String boxSize;

    private String renewalDate;

    private String hubRemind;

    private String oilRemind;

    private String compulsoryInsurance;

    private String compulsoryInsuranceTime;

    private String compulsoryInsuranceCom;

    private String businessInsurance;

    private String businessInsuranceTime;

    private String businessInsuranceCom;

    private String carrierInsurance;

    private String carrierInsuranceTime;

    private String carrierInsuranceCom;

    private String remark;

    private Short external;

    private String remindMark;

    private Short delStatus;

    private String status;

    private String isjk;

    private String isxc;

    private String issh;

    private String islc;

    private String iswhp;

    private Date statusEdittime;

    private BigDecimal lng;

    private BigDecimal lat;

    private Date gpsTime;

    private String vehicleBelong;

    private String position;

    private static final long serialVersionUID = 1L;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo == null ? null : vehicleNo.trim();
    }

    public String getInsurer() {
        return insurer;
    }

    public void setInsurer(String insurer) {
        this.insurer = insurer == null ? null : insurer.trim();
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType == null ? null : vehicleType.trim();
    }

    public String getOwnCompany() {
        return ownCompany;
    }

    public void setOwnCompany(String ownCompany) {
        this.ownCompany = ownCompany == null ? null : ownCompany.trim();
    }

    public String getOwenDate() {
        return owenDate;
    }

    public void setOwenDate(String owenDate) {
        this.owenDate = owenDate == null ? null : owenDate.trim();
    }

    public String getEngineNo() {
        return engineNo;
    }

    public void setEngineNo(String engineNo) {
        this.engineNo = engineNo == null ? null : engineNo.trim();
    }

    public String getServiceNo() {
        return serviceNo;
    }

    public void setServiceNo(String serviceNo) {
        this.serviceNo = serviceNo == null ? null : serviceNo.trim();
    }

    public String getExamineSeasonDate1() {
        return examineSeasonDate1;
    }

    public void setExamineSeasonDate1(String examineSeasonDate1) {
        this.examineSeasonDate1 = examineSeasonDate1 == null ? null : examineSeasonDate1.trim();
    }

    public String getExamineSeasonDate2() {
        return examineSeasonDate2;
    }

    public void setExamineSeasonDate2(String examineSeasonDate2) {
        this.examineSeasonDate2 = examineSeasonDate2 == null ? null : examineSeasonDate2.trim();
    }

    public String getExamineSeasonDate3() {
        return examineSeasonDate3;
    }

    public void setExamineSeasonDate3(String examineSeasonDate3) {
        this.examineSeasonDate3 = examineSeasonDate3 == null ? null : examineSeasonDate3.trim();
    }

    public String getExamineSeasonDate4() {
        return examineSeasonDate4;
    }

    public void setExamineSeasonDate4(String examineSeasonDate4) {
        this.examineSeasonDate4 = examineSeasonDate4 == null ? null : examineSeasonDate4.trim();
    }

    public String getServiceExamineDate1() {
        return serviceExamineDate1;
    }

    public void setServiceExamineDate1(String serviceExamineDate1) {
        this.serviceExamineDate1 = serviceExamineDate1 == null ? null : serviceExamineDate1.trim();
    }

    public String getServiceExamineDate2() {
        return serviceExamineDate2;
    }

    public void setServiceExamineDate2(String serviceExamineDate2) {
        this.serviceExamineDate2 = serviceExamineDate2 == null ? null : serviceExamineDate2.trim();
    }

    public String getExamineResult() {
        return examineResult;
    }

    public void setExamineResult(String examineResult) {
        this.examineResult = examineResult == null ? null : examineResult.trim();
    }

    public String getVehicleTon() {
        return vehicleTon;
    }

    public void setVehicleTon(String vehicleTon) {
        this.vehicleTon = vehicleTon == null ? null : vehicleTon.trim();
    }

    public String getIsDhy() {
        return isDhy;
    }

    public void setIsDhy(String isDhy) {
        this.isDhy = isDhy == null ? null : isDhy.trim();
    }

    public String getIsJk() {
        return isJk;
    }

    public void setIsJk(String isJk) {
        this.isJk = isJk == null ? null : isJk.trim();
    }

    public String getTrayNum() {
        return trayNum;
    }

    public void setTrayNum(String trayNum) {
        this.trayNum = trayNum == null ? null : trayNum.trim();
    }

    public String getGpsSim() {
        return gpsSim;
    }

    public void setGpsSim(String gpsSim) {
        this.gpsSim = gpsSim == null ? null : gpsSim.trim();
    }

    public String getTrailerNo() {
        return trailerNo;
    }

    public void setTrailerNo(String trailerNo) {
        this.trailerNo = trailerNo == null ? null : trailerNo.trim();
    }

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver == null ? null : driver.trim();
    }

    public String getDriverTel() {
        return driverTel;
    }

    public void setDriverTel(String driverTel) {
        this.driverTel = driverTel == null ? null : driverTel.trim();
    }

    public String getReplaceDriver() {
        return replaceDriver;
    }

    public void setReplaceDriver(String replaceDriver) {
        this.replaceDriver = replaceDriver == null ? null : replaceDriver.trim();
    }

    public String getDeputyDriver() {
        return deputyDriver;
    }

    public void setDeputyDriver(String deputyDriver) {
        this.deputyDriver = deputyDriver == null ? null : deputyDriver.trim();
    }

    public String getReplaceDriverTel() {
        return replaceDriverTel;
    }

    public void setReplaceDriverTel(String replaceDriverTel) {
        this.replaceDriverTel = replaceDriverTel == null ? null : replaceDriverTel.trim();
    }

    public String getDeputyDriverTel() {
        return deputyDriverTel;
    }

    public void setDeputyDriverTel(String deputyDriverTel) {
        this.deputyDriverTel = deputyDriverTel == null ? null : deputyDriverTel.trim();
    }

    public String getSupercargo() {
        return supercargo;
    }

    public void setSupercargo(String supercargo) {
        this.supercargo = supercargo == null ? null : supercargo.trim();
    }

    public String getSelfCode() {
        return selfCode;
    }

    public void setSelfCode(String selfCode) {
        this.selfCode = selfCode == null ? null : selfCode.trim();
    }

    public String getInsuranceDateStart() {
        return insuranceDateStart;
    }

    public void setInsuranceDateStart(String insuranceDateStart) {
        this.insuranceDateStart = insuranceDateStart == null ? null : insuranceDateStart.trim();
    }

    public String getMaxCigaretteNum() {
        return maxCigaretteNum;
    }

    public void setMaxCigaretteNum(String maxCigaretteNum) {
        this.maxCigaretteNum = maxCigaretteNum == null ? null : maxCigaretteNum.trim();
    }

    public String getServiceFileNo() {
        return serviceFileNo;
    }

    public void setServiceFileNo(String serviceFileNo) {
        this.serviceFileNo = serviceFileNo == null ? null : serviceFileNo.trim();
    }

    public String getFrameNo() {
        return frameNo;
    }

    public void setFrameNo(String frameNo) {
        this.frameNo = frameNo == null ? null : frameNo.trim();
    }

    public String getPurchaseNo() {
        return purchaseNo;
    }

    public void setPurchaseNo(String purchaseNo) {
        this.purchaseNo = purchaseNo == null ? null : purchaseNo.trim();
    }

    public String getHandFrameNo() {
        return handFrameNo;
    }

    public void setHandFrameNo(String handFrameNo) {
        this.handFrameNo = handFrameNo == null ? null : handFrameNo.trim();
    }

    public String getGradeEvaluation() {
        return gradeEvaluation;
    }

    public void setGradeEvaluation(String gradeEvaluation) {
        this.gradeEvaluation = gradeEvaluation == null ? null : gradeEvaluation.trim();
    }

    public String getLicenseNumberHand() {
        return licenseNumberHand;
    }

    public void setLicenseNumberHand(String licenseNumberHand) {
        this.licenseNumberHand = licenseNumberHand == null ? null : licenseNumberHand.trim();
    }

    public String getProfileDimensions() {
        return profileDimensions;
    }

    public void setProfileDimensions(String profileDimensions) {
        this.profileDimensions = profileDimensions == null ? null : profileDimensions.trim();
    }

    public String getCarDemensions() {
        return carDemensions;
    }

    public void setCarDemensions(String carDemensions) {
        this.carDemensions = carDemensions == null ? null : carDemensions.trim();
    }

    public String getTankTest() {
        return tankTest;
    }

    public void setTankTest(String tankTest) {
        this.tankTest = tankTest == null ? null : tankTest.trim();
    }

    public String getBuyDate() {
        return buyDate;
    }

    public void setBuyDate(String buyDate) {
        this.buyDate = buyDate == null ? null : buyDate.trim();
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber == null ? null : vehicleNumber.trim();
    }

    public String getVehicleLable() {
        return vehicleLable;
    }

    public void setVehicleLable(String vehicleLable) {
        this.vehicleLable = vehicleLable == null ? null : vehicleLable.trim();
    }

    public String getVehicleInSize() {
        return vehicleInSize;
    }

    public void setVehicleInSize(String vehicleInSize) {
        this.vehicleInSize = vehicleInSize == null ? null : vehicleInSize.trim();
    }

    public String getVehicleOutSize() {
        return vehicleOutSize;
    }

    public void setVehicleOutSize(String vehicleOutSize) {
        this.vehicleOutSize = vehicleOutSize == null ? null : vehicleOutSize.trim();
    }

    public String getBoxSize() {
        return boxSize;
    }

    public void setBoxSize(String boxSize) {
        this.boxSize = boxSize == null ? null : boxSize.trim();
    }

    public String getRenewalDate() {
        return renewalDate;
    }

    public void setRenewalDate(String renewalDate) {
        this.renewalDate = renewalDate == null ? null : renewalDate.trim();
    }

    public String getHubRemind() {
        return hubRemind;
    }

    public void setHubRemind(String hubRemind) {
        this.hubRemind = hubRemind == null ? null : hubRemind.trim();
    }

    public String getOilRemind() {
        return oilRemind;
    }

    public void setOilRemind(String oilRemind) {
        this.oilRemind = oilRemind == null ? null : oilRemind.trim();
    }

    public String getCompulsoryInsurance() {
        return compulsoryInsurance;
    }

    public void setCompulsoryInsurance(String compulsoryInsurance) {
        this.compulsoryInsurance = compulsoryInsurance == null ? null : compulsoryInsurance.trim();
    }

    public String getCompulsoryInsuranceTime() {
        return compulsoryInsuranceTime;
    }

    public void setCompulsoryInsuranceTime(String compulsoryInsuranceTime) {
        this.compulsoryInsuranceTime = compulsoryInsuranceTime == null ? null : compulsoryInsuranceTime.trim();
    }

    public String getCompulsoryInsuranceCom() {
        return compulsoryInsuranceCom;
    }

    public void setCompulsoryInsuranceCom(String compulsoryInsuranceCom) {
        this.compulsoryInsuranceCom = compulsoryInsuranceCom == null ? null : compulsoryInsuranceCom.trim();
    }

    public String getBusinessInsurance() {
        return businessInsurance;
    }

    public void setBusinessInsurance(String businessInsurance) {
        this.businessInsurance = businessInsurance == null ? null : businessInsurance.trim();
    }

    public String getBusinessInsuranceTime() {
        return businessInsuranceTime;
    }

    public void setBusinessInsuranceTime(String businessInsuranceTime) {
        this.businessInsuranceTime = businessInsuranceTime == null ? null : businessInsuranceTime.trim();
    }

    public String getBusinessInsuranceCom() {
        return businessInsuranceCom;
    }

    public void setBusinessInsuranceCom(String businessInsuranceCom) {
        this.businessInsuranceCom = businessInsuranceCom == null ? null : businessInsuranceCom.trim();
    }

    public String getCarrierInsurance() {
        return carrierInsurance;
    }

    public void setCarrierInsurance(String carrierInsurance) {
        this.carrierInsurance = carrierInsurance == null ? null : carrierInsurance.trim();
    }

    public String getCarrierInsuranceTime() {
        return carrierInsuranceTime;
    }

    public void setCarrierInsuranceTime(String carrierInsuranceTime) {
        this.carrierInsuranceTime = carrierInsuranceTime == null ? null : carrierInsuranceTime.trim();
    }

    public String getCarrierInsuranceCom() {
        return carrierInsuranceCom;
    }

    public void setCarrierInsuranceCom(String carrierInsuranceCom) {
        this.carrierInsuranceCom = carrierInsuranceCom == null ? null : carrierInsuranceCom.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public Short getExternal() {
        return external;
    }

    public void setExternal(Short external) {
        this.external = external;
    }

    public String getRemindMark() {
        return remindMark;
    }

    public void setRemindMark(String remindMark) {
        this.remindMark = remindMark == null ? null : remindMark.trim();
    }

    public Short getDelStatus() {
        return delStatus;
    }

    public void setDelStatus(Short delStatus) {
        this.delStatus = delStatus;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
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

    public Date getStatusEdittime() {
        return statusEdittime;
    }

    public void setStatusEdittime(Date statusEdittime) {
        this.statusEdittime = statusEdittime;
    }

    public BigDecimal getLng() {
        return lng;
    }

    public void setLng(BigDecimal lng) {
        this.lng = lng;
    }

    public BigDecimal getLat() {
        return lat;
    }

    public void setLat(BigDecimal lat) {
        this.lat = lat;
    }

    public Date getGpsTime() {
        return gpsTime;
    }

    public void setGpsTime(Date gpsTime) {
        this.gpsTime = gpsTime;
    }

    public String getVehicleBelong() {
        return vehicleBelong;
    }

    public void setVehicleBelong(String vehicleBelong) {
        this.vehicleBelong = vehicleBelong == null ? null : vehicleBelong.trim();
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position == null ? null : position.trim();
    }
}