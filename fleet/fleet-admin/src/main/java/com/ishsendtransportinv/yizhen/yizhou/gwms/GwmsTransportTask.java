package com.ishsendtransportinv.yizhen.yizhou.gwms;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class GwmsTransportTask implements Serializable {
    private BigDecimal taskId;

    private String taskInvSid;

    private String isCancel;

    private String fromCorpSid;

    private String fromCorpName;

    private String toCorpSid;

    private String toCorpName;

    private String remark1;

    private String remark2;

    private String remark3;

    private Date receiveTime;

    private String invStatus;

    private Date invTime;

    private static final long serialVersionUID = 1L;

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

    public String getIsCancel() {
        return isCancel;
    }

    public void setIsCancel(String isCancel) {
        this.isCancel = isCancel == null ? null : isCancel.trim();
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

    public Date getReceiveTime() {
        return receiveTime;
    }

    public void setReceiveTime(Date receiveTime) {
        this.receiveTime = receiveTime;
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
}