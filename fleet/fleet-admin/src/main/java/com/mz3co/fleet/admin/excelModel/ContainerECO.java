package com.mz3co.fleet.admin.excelModel;

import java.math.BigDecimal;
import java.util.Date;

public class ContainerECO {
	public static BigDecimal sum=new BigDecimal(0);
	public static String head="";
	Date date;
	String vehicleNo; 
	String driver;
	String billNo;
	String boxNo;
	String money;
	String address;
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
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
	public String getMoney() {
		return money;
	}
	public void setMoney(String money) {
		this.money = money;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "ContainerECO [date=" + date + ", vehicleNo=" + vehicleNo + ", driver=" + driver + ", billNo=" + billNo + ", boxNo=" + boxNo + ", money=" + money + ", address=" + address + "]";
	}

}
