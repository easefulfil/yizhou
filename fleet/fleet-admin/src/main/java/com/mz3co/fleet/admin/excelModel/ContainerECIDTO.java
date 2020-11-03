package com.mz3co.fleet.admin.excelModel;

import java.math.BigDecimal;
import java.util.Date;


/**
 * 
 * 集卡应收带货报表bean
 * XX客户（应收带货）								
 * 日期,往来户,地址,吨位（付）,运价率（付）,车号,驾驶员,装车费,带货费,合计总运费
 * @author cxl
 *
 */
public class ContainerECIDTO {
	public static BigDecimal sum=new BigDecimal(0);
	public static String head="";
//	String formalId;
//	Date date;
	String startTime;
	String fleetName;
//	String company;
//	String address;
	String startAddress;
	String ton;
	String feeRate;
	String vehicleNo;
//	String driver;
	String driverName;
	
	String loadMoney;//装车费
	String carryMoney;//带货费
	String totalMoney;//合计总运费
//	String costName;
//	String money;
//	public String getFormalId() {
//		return formalId;
//	}
//	public void setFormalId(String formalId) {
//		this.formalId = formalId;
//	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
	public String getFleetName() {
		return fleetName;
	}
	public void setFleetName(String fleetName) {
		this.fleetName = fleetName;
	}
	public String getStartAddress() {
		return startAddress;
	}
	public void setStartAddress(String startAddress) {
		this.startAddress = startAddress;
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
	public String getDriverName() {
		return driverName;
	}
	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}
	public String getLoadMoney() {
		return loadMoney;
	}
	public void setLoadMoney(String loadMoney) {
		this.loadMoney = loadMoney;
	}
	public String getCarryMoney() {
		return carryMoney;
	}
	public void setCarryMoney(String carryMoney) {
		this.carryMoney = carryMoney;
	}
	public String getTotalMoney() {
		return totalMoney;
	}
	public void setTotalMoney(String totalMoney) {
		this.totalMoney = totalMoney;
	}
	public String getFeeRate() {
		return feeRate;
	}
	public void setFeeRate(String feeRate) {
		this.feeRate = feeRate;
	}
   
   
//    @Override
//    public String toString() {
//        return "ContainerECI [formalId=" + formalId + ", startTime=" + startTime
//                + ", company=" + company + ", address=" + address + ", ton="
//                + ton + ", vehicleNo=" + vehicleNo + ", driver=" + driver
//                + ", costName=" + costName + ", money=" + money + "]";
//    }

}
