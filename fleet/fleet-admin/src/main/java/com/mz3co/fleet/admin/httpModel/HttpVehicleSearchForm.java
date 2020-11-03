package com.mz3co.fleet.admin.httpModel;

public class HttpVehicleSearchForm {
	private String statusQueryOption;
	private String queryOption;
	private String VehicleNo;
	private String VehicleType;
	private String queryText;
	private String timeStart;
	private String timeEnd;
	private String business;
	private String isDhy;//是否为自有车辆
	private String own_company;	
	private String selfCode;//自编号
	private String vehicleBelong;//车辆归属
	
	public String getSelfCode() {
		return selfCode;
	}
	public void setSelfCode(String selfCode) {
		this.selfCode = selfCode;
	}
	public String getOwn_company() {
		return own_company;
	}
	public void setOwn_company(String own_company) {
		this.own_company = own_company;
	}
	public String getIsDhy() {
		return isDhy;
	}
	public void setIsDhy(String isDhy) {
		this.isDhy = isDhy;
	}
	public String getBusiness() {
		return business;
	}
	public void setBusiness(String business) {
		this.business = business;
	}
	public String getStatusQueryOption() {
		return statusQueryOption;
	}
	public void setStatusQueryOption(String statusQueryOption) {
		this.statusQueryOption = statusQueryOption;
	}
	public String getQueryOption() {
		return queryOption;
	}
	public void setQueryOption(String queryOption) {
		this.queryOption = queryOption;
	}
	public String getVehicleNo() {
		return VehicleNo;
	}
	public void setVehicleNo(String vehicleNo) {
		this.VehicleNo = vehicleNo;
	}
	public String getVehicleType() {
		return VehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.VehicleType = vehicleType;
	}
	public String getTimeStart() {
		return timeStart;
	}
	public void setTimeStart(String timeStart) {
		this.timeStart = timeStart;
	}
	public String getTimeEnd() {
		return timeEnd;
	}
	public void setTimeEnd(String timeEnd) {
		this.timeEnd = timeEnd;
	}
	public String getQueryText() {
		return queryText;
	}
	public void setQueryText(String queryText) {
		this.queryText = queryText;
	}
	public String getVehicleBelong() {
		return vehicleBelong;
	}
	public void setVehicleBelong(String vehicleBelong) {
		this.vehicleBelong = vehicleBelong;
	} 
}
