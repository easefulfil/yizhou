package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class GwmsTransportInvItem implements Serializable {
    private BigDecimal invItemId;

    private BigDecimal invId;

    private BigDecimal taskDetailId;

    private String taskInvSid;

    private String tmsInvSid;

    private String fromCorpSid;

    private String fromCorpName;

    private String toCorpSid;

    private String toCorpName;

    private String fromStorSid;

    private String fromStorName;

    private String fromBuildingSid;

    private String fromBuildingName;

    private String materialCode;

    private String materialName;

    private String materialBatch;

    private String supplierSid;

    private Double quantity;

    private String quantityUnit;

    private Double quantity2;

    private String quantityUnit2;

    private String confirmType;

    private String confirmDate;

    private String remark11;

    private String remark12;

    private String remark13;

    private Date invDate;

    private String employeeName;

    private static final long serialVersionUID = 1L;

    public BigDecimal getInvItemId() {
        return invItemId;
    }

    public void setInvItemId(BigDecimal invItemId) {
        this.invItemId = invItemId;
    }

    public BigDecimal getInvId() {
        return invId;
    }

    public void setInvId(BigDecimal invId) {
        this.invId = invId;
    }

    public BigDecimal getTaskDetailId() {
        return taskDetailId;
    }

    public void setTaskDetailId(BigDecimal taskDetailId) {
        this.taskDetailId = taskDetailId;
    }

    public String getTaskInvSid() {
        return taskInvSid;
    }

    public void setTaskInvSid(String taskInvSid) {
        this.taskInvSid = taskInvSid == null ? null : taskInvSid.trim();
    }

    public String getTmsInvSid() {
        return tmsInvSid;
    }

    public void setTmsInvSid(String tmsInvSid) {
        this.tmsInvSid = tmsInvSid == null ? null : tmsInvSid.trim();
    }

    public String getFromCorpSid() {
        return fromCorpSid;
    }

    public void setFromCorpSid(String fromCorpSid) {
        this.fromCorpSid = fromCorpSid == null ? null : fromCorpSid.trim();
    }

    public String getFromCorpName() {
        return fromCorpName;
    }

    public void setFromCorpName(String fromCorpName) {
        this.fromCorpName = fromCorpName == null ? null : fromCorpName.trim();
    }

    public String getToCorpSid() {
        return toCorpSid;
    }

    public void setToCorpSid(String toCorpSid) {
        this.toCorpSid = toCorpSid == null ? null : toCorpSid.trim();
    }

    public String getToCorpName() {
        return toCorpName;
    }

    public void setToCorpName(String toCorpName) {
        this.toCorpName = toCorpName == null ? null : toCorpName.trim();
    }

    public String getFromStorSid() {
        return fromStorSid;
    }

    public void setFromStorSid(String fromStorSid) {
        this.fromStorSid = fromStorSid == null ? null : fromStorSid.trim();
    }

    public String getFromStorName() {
        return fromStorName;
    }

    public void setFromStorName(String fromStorName) {
        this.fromStorName = fromStorName == null ? null : fromStorName.trim();
    }

    public String getFromBuildingSid() {
        return fromBuildingSid;
    }

    public void setFromBuildingSid(String fromBuildingSid) {
        this.fromBuildingSid = fromBuildingSid == null ? null : fromBuildingSid.trim();
    }

    public String getFromBuildingName() {
        return fromBuildingName;
    }

    public void setFromBuildingName(String fromBuildingName) {
        this.fromBuildingName = fromBuildingName == null ? null : fromBuildingName.trim();
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode == null ? null : materialCode.trim();
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName == null ? null : materialName.trim();
    }

    public String getMaterialBatch() {
        return materialBatch;
    }

    public void setMaterialBatch(String materialBatch) {
        this.materialBatch = materialBatch == null ? null : materialBatch.trim();
    }

    public String getSupplierSid() {
        return supplierSid;
    }

    public void setSupplierSid(String supplierSid) {
        this.supplierSid = supplierSid == null ? null : supplierSid.trim();
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public String getQuantityUnit() {
        return quantityUnit;
    }

    public void setQuantityUnit(String quantityUnit) {
        this.quantityUnit = quantityUnit == null ? null : quantityUnit.trim();
    }

    public Double getQuantity2() {
        return quantity2;
    }

    public void setQuantity2(Double quantity2) {
        this.quantity2 = quantity2;
    }

    public String getQuantityUnit2() {
        return quantityUnit2;
    }

    public void setQuantityUnit2(String quantityUnit2) {
        this.quantityUnit2 = quantityUnit2 == null ? null : quantityUnit2.trim();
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

    public String getRemark11() {
        return remark11;
    }

    public void setRemark11(String remark11) {
        this.remark11 = remark11 == null ? null : remark11.trim();
    }

    public String getRemark12() {
        return remark12;
    }

    public void setRemark12(String remark12) {
        this.remark12 = remark12 == null ? null : remark12.trim();
    }

    public String getRemark13() {
        return remark13;
    }

    public void setRemark13(String remark13) {
        this.remark13 = remark13 == null ? null : remark13.trim();
    }

    public Date getInvDate() {
        return invDate;
    }

    public void setInvDate(Date invDate) {
        this.invDate = invDate;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName == null ? null : employeeName.trim();
    }
}