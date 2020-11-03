package com.mz3co.fleet.admin.excelModel;

import java.math.BigDecimal;

public class ContainerEProfit {
	public static BigDecimal sum=new BigDecimal(0);
	public static String head="";
	String billNo;
	String vehicleNo;
	String boxType;
	String in;
	String out;
	String profit;
	String address;
	public ContainerEProfit(){}
	public ContainerEProfit(String billNo, String vehicleNo, String boxType, String in, String out, String profit, String address) {
		super();
		this.billNo = billNo;
		this.vehicleNo = vehicleNo;
		this.boxType = boxType;
		this.in = in;
		this.out = out;
		this.profit = profit;
		this.address = address;
	}
	public String getBillNo() {
		return billNo;
	}
	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}
	public String getVehicleNo() {
		return vehicleNo;
	}
	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}
	public String getBoxType() {
		return boxType;
	}
	public void setBoxType(String boxType) {
		this.boxType = boxType;
	}
	public String getIn() {
		return in;
	}
	public void setIn(String in) {
		this.in = in;
	}
	public String getOut() {
		return out;
	}
	public void setOut(String out) {
		this.out = out;
	}
	public String getProfit() {
		return profit;
	}
	public void setProfit(String profit) {
		this.profit = profit;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "ContainerEProfit [billNo=" + billNo + ", vehicleNo=" + vehicleNo + ", boxType=" + boxType + ", in=" + in + ", out=" + out + ", profit=" + profit + ", address=" + address + "]";
	}
	
	
}
