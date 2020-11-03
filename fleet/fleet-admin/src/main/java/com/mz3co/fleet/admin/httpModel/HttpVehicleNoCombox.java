package com.mz3co.fleet.admin.httpModel;

import java.math.BigDecimal;

public class HttpVehicleNoCombox {

    private BigDecimal id;

    private String vehicleNo;
    
    private String ownCompany;
    
    private String selfCode;

    private String driver;
    
    private String driverTel;

    public BigDecimal getId() {
		return id;
	}

	public void setId(BigDecimal id) {
		this.id = id;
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
	
	

	public String getSelfCode() {
		return selfCode;
	}

	public void setSelfCode(String selfCode) {
		this.selfCode = selfCode;
	}

	public void setDriver(String driver) {
		this.driver = driver;
	}

	public String getDriverTel() {
		return driverTel;
	}

	public void setDriverTel(String driverTel) {
		this.driverTel = driverTel;
	}

	public String getOwnCompany() {
		return ownCompany;
	}

	public void setOwnCompany(String ownCompany) {
		this.ownCompany = ownCompany;
	}

	

}
