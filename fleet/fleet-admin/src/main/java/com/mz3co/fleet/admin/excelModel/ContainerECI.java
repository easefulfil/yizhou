package com.mz3co.fleet.admin.excelModel;

import java.math.BigDecimal;
import java.util.Date;

public class ContainerECI {
	public static BigDecimal sum = new BigDecimal(0);
	public static String head = "";
//	Date date;
	String startTime;
	String company;
	String address;
	String ton;
	String vehicleNo;
	String driver;
	String packfee;
	String carryfee;
	String total;
	
	public ContainerECI(){}

	public ContainerECI(String startTime, String company, String address, String ton, String vehicleNo, String driver, String packfee, String carryfee) {
		super();
		this.startTime = startTime;
		this.company = company;
		this.address = address;
		this.ton = ton;
		this.vehicleNo = vehicleNo;
		this.driver = driver;
		this.packfee = packfee;
		this.carryfee = carryfee;
	}

//	public Date getDate() {
//		return date;
//	}
//
//	public void setDate(Date date) {
//		this.date = date;
//	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getTon() {
		return ton;
	}

	public void setTon(String ton) {
		this.ton = ton;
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

	public String getPackfee() {
		return packfee;
	}

	public void setPackfee(String packfee) {
		this.packfee = packfee;
	}

	public String getCarryfee() {
		return carryfee;
	}

	public void setCarryfee(String carryfee) {
		this.carryfee = carryfee;
	}

	public String getTotal() {
		return total;
	}

	public void setTotal(String total) {
		this.total = total;
	}

	@Override
	public String toString() {
		return "ContainerECI [startTime=" + startTime + ", company=" + company + ", address=" + address + ", ton=" + ton + ", vehicleNo=" + vehicleNo + ", driver=" + driver + ", packfee=" + packfee + ", carryfee=" + carryfee + "]";
	}

}
