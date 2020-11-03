package com.mz3co.fleet.admin.excelModel;

import java.math.BigDecimal;

public class ContainerEProfitDTO {
	public static BigDecimal sum=new BigDecimal(0);
	public static String head="";
	
	String businessId;
	String vehicleNo;
	
	String startTime;
	String billNo;
	String boxType;
//	String inOrOut;
//	String money;
	
	String inMoney;
	String outMoney;
	String profit;
	String startAddress;
	String endAddress;
	
	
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
//    public String getInOrOut() {
//        return inOrOut;
//    }
//    public void setInOrOut(String inOrOut) {
//        this.inOrOut = inOrOut;
//    }
//    public String getMoney() {
//        return money;
//    }
//    public void setMoney(String money) {
//        this.money = money;
//    }
    public String getStartAddress() {
        return startAddress;
    }
    public void setStartAddress(String address) {
        this.startAddress = address;
    }
    @Override
    public String toString() {
        return "ContainerEProfit [billNo=" + billNo + ", vehicleNo="
                + vehicleNo + ", boxType=" + boxType + ", inOrOut=" 
                + ", money="  + ", address=" + startAddress + "]";
    }
	public String getEndAddress() {
		return endAddress;
	}
	public void setEndAddress(String endAddress) {
		this.endAddress = endAddress;
	}
	public String getProfit() {
		return profit;
	}
	public void setProfit(String profit) {
		this.profit = profit;
	}
	public String getInMoney() {
		return inMoney;
	}
	public void setInMoney(String inMoney) {
		this.inMoney = inMoney;
	}
	public String getOutMoney() {
		return outMoney;
	}
	public void setOutMoney(String outMoney) {
		this.outMoney = outMoney;
	}
	public String getBusinessId() {
		return businessId;
	}
	public void setBusinessId(String businessId) {
		this.businessId = businessId;
	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
}
