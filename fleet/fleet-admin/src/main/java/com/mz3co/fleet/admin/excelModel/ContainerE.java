package com.mz3co.fleet.admin.excelModel;

import java.math.BigDecimal;
import java.util.Date;

public class ContainerE {
	public static BigDecimal sum=new BigDecimal(0);
	public static String head="";
//	Date date;
	String startTime;
	String vehicleNo; 
	String driver;
	String billNo;
	String boxNo;
	String money;
	String address;
	
//	public Date getDate() {
//		return date;
//	}
//	public void setDate(Date date) {
//		this.date = date;
//	}
	public String getVehicleNo() {
		return vehicleNo;
	}
	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}
	public String getDriver() {
		return driver;
	}
	public void setDriver(String driver) {
		this.driver = driver;
	}
	public String getBillNo() {
		return billNo;
	}
	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}
	public String getBoxNo() {
		return boxNo;
	}
	public void setBoxNo(String boxNo) {
		this.boxNo = boxNo;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getMoney() {
		return money;
	}
	public void setMoney(String money) {
		this.money = money;
	}
    @Override
    public String toString() {
        return "ContainerE [startTime=" + startTime + ", vehicleNo=" + vehicleNo
                + ", driver=" + driver + ", billNo=" + billNo + ", boxNo="
                + boxNo + ", money=" + money + ", address=" + address + "]";
    }
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
	
}
