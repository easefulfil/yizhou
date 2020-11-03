package com.mz3co.fleet.admin.excelModel;

import java.math.BigDecimal;

public class VehicleEDTO {
    public static BigDecimal sum=new BigDecimal(0);
    public static String head="";
    String vehicleNo;
    String costName;
    String money;
    String inOrOut;
    public String getVehicleNo() {
        return vehicleNo;
    }
    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }
    public String getCostName() {
        return costName;
    }
    public void setCostName(String costName) {
        this.costName = costName;
    }
    public String getMoney() {
        return money;
    }
    public void setMoney(String money) {
        this.money = money;
    }
    public String getInOrOut() {
        return inOrOut;
    }
    public void setInOrOut(String inOrOut) {
        this.inOrOut = inOrOut;
    }
    @Override
    public String toString() {
        return "VehicleE [vehicleNo=" + vehicleNo + ", costName=" + costName
                + ", money=" + money + ", inOrOut=" + inOrOut + "]";
    }
}
