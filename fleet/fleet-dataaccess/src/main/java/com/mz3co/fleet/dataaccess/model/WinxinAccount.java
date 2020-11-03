package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;

public class WinxinAccount implements Serializable {
    private BigDecimal id;

    private String name;

    private String tel;

    private String opneId;

    private String bandingTime;

    private String type;

    private BigDecimal foreignId;

    private String delStatus;

    private String remark;

    private static final long serialVersionUID = 1L;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel == null ? null : tel.trim();
    }

    public String getOpneId() {
        return opneId;
    }

    public void setOpneId(String opneId) {
        this.opneId = opneId == null ? null : opneId.trim();
    }

    public String getBandingTime() {
        return bandingTime;
    }

    public void setBandingTime(String bandingTime) {
        this.bandingTime = bandingTime == null ? null : bandingTime.trim();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    public BigDecimal getForeignId() {
        return foreignId;
    }

    public void setForeignId(BigDecimal foreignId) {
        this.foreignId = foreignId;
    }

    public String getDelStatus() {
        return delStatus;
    }

    public void setDelStatus(String delStatus) {
        this.delStatus = delStatus == null ? null : delStatus.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }
}