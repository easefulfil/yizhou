package com.ishmatdlvinvcancel.crea.gwms.ic.wsrelease.release;

import java.io.Serializable;
import java.math.BigDecimal;

public class GwmsTransportInv implements Serializable {
    private BigDecimal invId;

    private BigDecimal bulkVehicleId;

    private String tmsInvSid;

    private String dlvCorpSid;

    private String divCorpName;

    private String vehicleMark;

    private Object vehicleType;

    private String driverName;

    private String mobileNo;

    private String createDate;

    private String deliverDate;

    private String calArriveDate;

    private Double tonnage;

    private String confirmType;

    private String confirmDate;

    private String invPhotoData;

    private String invPhotoDataDate;

    private String remark1;

    private String remark2;

    private String remark3;

    //新加
//    public List<GwmsTransportInvItem> dlvitems;
//
//    public List<GwmsTransportInvItem> getDlvitems() {
//        return dlvitems;
//    }
//
//    public void setDlvitems(List<GwmsTransportInvItem> dlvitems) {
//        this.dlvitems = dlvitems;
//    }

    private static final long serialVersionUID = 1L;

    public BigDecimal getInvId() {
        return invId;
    }

    public void setInvId(BigDecimal invId) {
        this.invId = invId;
    }

    public BigDecimal getBulkVehicleId() {
        return bulkVehicleId;
    }

    public void setBulkVehicleId(BigDecimal bulkVehicleId) {
        this.bulkVehicleId = bulkVehicleId;
    }

    public String getTmsInvSid() {
        return tmsInvSid;
    }

    public void setTmsInvSid(String tmsInvSid) {
        this.tmsInvSid = tmsInvSid == null ? null : tmsInvSid.trim();
    }

    public String getDlvCorpSid() {
        return dlvCorpSid;
    }

    public void setDlvCorpSid(String dlvCorpSid) {
        this.dlvCorpSid = dlvCorpSid == null ? null : dlvCorpSid.trim();
    }

    public String getDivCorpName() {
        return divCorpName;
    }

    public void setDivCorpName(String divCorpName) {
        this.divCorpName = divCorpName == null ? null : divCorpName.trim();
    }

    public String getVehicleMark() {
        return vehicleMark;
    }

    public void setVehicleMark(String vehicleMark) {
        this.vehicleMark = vehicleMark == null ? null : vehicleMark.trim();
    }

    public Object getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(Object vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName == null ? null : driverName.trim();
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo == null ? null : mobileNo.trim();
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate == null ? null : createDate.trim();
    }

    public String getDeliverDate() {
        return deliverDate;
    }

    public void setDeliverDate(String deliverDate) {
        this.deliverDate = deliverDate == null ? null : deliverDate.trim();
    }

    public String getCalArriveDate() {
        return calArriveDate;
    }

    public void setCalArriveDate(String calArriveDate) {
        this.calArriveDate = calArriveDate == null ? null : calArriveDate.trim();
    }

    public Double getTonnage() {
        return tonnage;
    }

    public void setTonnage(Double tonnage) {
        this.tonnage = tonnage;
    }

    public String getConfirmType() {
        return confirmType;
    }

    public void setConfirmType(String confirmType) {
        this.confirmType = confirmType == null ? null : confirmType.trim();
    }

    public String getConfirmDate() {
        return confirmDate;
    }

    public void setConfirmDate(String confirmDate) {
        this.confirmDate = confirmDate == null ? null : confirmDate.trim();
    }

    public String getInvPhotoData() {
        return invPhotoData;
    }

    public void setInvPhotoData(String invPhotoData) {
        this.invPhotoData = invPhotoData == null ? null : invPhotoData.trim();
    }

    public String getInvPhotoDataDate() {
        return invPhotoDataDate;
    }

    public void setInvPhotoDataDate(String invPhotoDataDate) {
        this.invPhotoDataDate = invPhotoDataDate == null ? null : invPhotoDataDate.trim();
    }

    public String getRemark1() {
        return remark1;
    }

    public void setRemark1(String remark1) {
        this.remark1 = remark1 == null ? null : remark1.trim();
    }

    public String getRemark2() {
        return remark2;
    }

    public void setRemark2(String remark2) {
        this.remark2 = remark2 == null ? null : remark2.trim();
    }

    public String getRemark3() {
        return remark3;
    }

    public void setRemark3(String remark3) {
        this.remark3 = remark3 == null ? null : remark3.trim();
    }
}