package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;

public class Mileage implements Serializable {
    private Long id;

    private String startAddr;

    private String endAddr;

    private String province;

    private String city;

    private String inOrOut;

    private String vehicleType;

    private String isPin;

    private String baseTon;

    private String scatterOrTray;

    private String scale;

    private Short delStatus;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province == null ? null : province.trim();
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city == null ? null : city.trim();
    }

    public String getInOrOut() {
        return inOrOut;
    }

    public void setInOrOut(String inOrOut) {
        this.inOrOut = inOrOut == null ? null : inOrOut.trim();
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType == null ? null : vehicleType.trim();
    }

    public String getIsPin() {
        return isPin;
    }

    public void setIsPin(String isPin) {
        this.isPin = isPin == null ? null : isPin.trim();
    }

    public String getBaseTon() {
        return baseTon;
    }

    public void setBaseTon(String baseTon) {
        this.baseTon = baseTon == null ? null : baseTon.trim();
    }

    public String getScatterOrTray() {
        return scatterOrTray;
    }

    public void setScatterOrTray(String scatterOrTray) {
        this.scatterOrTray = scatterOrTray == null ? null : scatterOrTray.trim();
    }

    public String getScale() {
        return scale;
    }

    public void setScale(String scale) {
        this.scale = scale == null ? null : scale.trim();
    }

    public Short getDelStatus() {
        return delStatus;
    }

    public void setDelStatus(Short delStatus) {
        this.delStatus = delStatus;
    }
}