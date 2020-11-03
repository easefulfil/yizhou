package com.ishsendtransportinv.yizhen.yizhou.gwms;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class GwmsTransportTaskDetail implements Serializable {
    private BigDecimal taskDetailId;

    private BigDecimal taskId;

    private String taskInvSid;

    private String fromStorSid;

    private String fromStorName;

    private String fromBuildingSid;

    private String fromBuildingName;

    private String dlvCorpSid;

    private String dlvCorpName;

    private String createDate;

    private String materialCode;

    private String materialName;

    private String materialBatch;

    private String supplierSid;

    private String deliverDate;

    private Double quantity;

    private String quantityUnit;

    private Double quantity2;

    private String quantityUnit2;

    private String remark11;

    private String remark12;

    private String remark13;

    private String invStatus;

    private Date invTime;

    private Double invQuantity;

    private Double invQuantity2;

    private static final long serialVersionUID = 1L;

    public BigDecimal getTaskDetailId() {
        return taskDetailId;
    }

    public void setTaskDetailId(BigDecimal taskDetailId) {
        this.taskDetailId = taskDetailId;
    }

    public BigDecimal getTaskId() {
        return taskId;
    }

    public void setTaskId(BigDecimal taskId) {
        this.taskId = taskId;
    }

    public String getTaskInvSid() {
        return taskInvSid;
    }

    public void setTaskInvSid(String taskInvSid) {
        this.taskInvSid = taskInvSid == null ? null : taskInvSid.trim();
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

    public String getDlvCorpSid() {
        return dlvCorpSid;
    }

    public void setDlvCorpSid(String dlvCorpSid) {
        this.dlvCorpSid = dlvCorpSid == null ? null : dlvCorpSid.trim();
    }

    public String getDlvCorpName() {
        return dlvCorpName;
    }

    public void setDlvCorpName(String dlvCorpName) {
        this.dlvCorpName = dlvCorpName == null ? null : dlvCorpName.trim();
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate == null ? null : createDate.trim();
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

    public String getDeliverDate() {
        return deliverDate;
    }

    public void setDeliverDate(String deliverDate) {
        this.deliverDate = deliverDate == null ? null : deliverDate.trim();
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

    public String getInvStatus() {
        return invStatus;
    }

    public void setInvStatus(String invStatus) {
        this.invStatus = invStatus == null ? null : invStatus.trim();
    }

    public Date getInvTime() {
        return invTime;
    }

    public void setInvTime(Date invTime) {
        this.invTime = invTime;
    }

    public Double getInvQuantity() {
        return invQuantity;
    }

    public void setInvQuantity(Double invQuantity) {
        this.invQuantity = invQuantity;
    }

    public Double getInvQuantity2() {
        return invQuantity2;
    }

    public void setInvQuantity2(Double invQuantity2) {
        this.invQuantity2 = invQuantity2;
    }
}