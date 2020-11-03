package com.mz3co.fleet.admin.httpModel;

import java.util.Date;

public class HttpReturnWeightAndPrice 
{
	private Long id;
    private String startAddr;
    private String endAddr;
    private String province;
    private String city;
    private String inOrOut;
    private String vehicleType;
    private String isPin;
    private String baseTon;
    private String miles;
    private String zyMiles;
    private String zyPrice;
    private String scatterOrTray;
    private String scale;
    private Short delStatus;
    private String price;
    private Date startTime;
    private Date endTime;
    private Long mileageId;
   
	
	public String getZyMiles() {
		return zyMiles;
	}
	public void setZyMiles(String zyMiles) {
		this.zyMiles = zyMiles;
	}
	public String getZyPrice() {
		return zyPrice;
	}
	public void setZyPrice(String zyPrice) {
		this.zyPrice = zyPrice;
	}
	public Long getId() 
	{
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getStartAddr() {
		return startAddr;
	}
	public void setStartAddr(String startAddr) {
		this.startAddr = startAddr;
	}
	public String getEndAddr() {
		return endAddr;
	}
	public void setEndAddr(String endAddr) {
		this.endAddr = endAddr;
	}
	public String getProvince() {
		return province;
	}
	public void setProvince(String province) {
		this.province = province;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getInOrOut() {
		return inOrOut;
	}
	public void setInOrOut(String inOrOut) {
		this.inOrOut = inOrOut;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	public String getIsPin() {
		return isPin;
	}
	public void setIsPin(String isPin) {
		this.isPin = isPin;
	}
	public String getBaseTon() {
		return baseTon;
	}
	public void setBaseTon(String baseTon) {
		this.baseTon = baseTon;
	}
	public String getMiles() {
		return miles;
	}
	public void setMiles(String miles) {
		this.miles = miles;
	}
	public String getScatterOrTray() {
		return scatterOrTray;
	}
	public void setScatterOrTray(String scatterOrTray) {
		this.scatterOrTray = scatterOrTray;
	}
	public String getScale() {
		return scale;
	}
	public void setScale(String scale) {
		this.scale = scale;
	}
	public Short getDelStatus() {
		return delStatus;
	}
	public void setDelStatus(Short delStatus) {
		this.delStatus = delStatus;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public Long getMileageId() {
		return mileageId;
	}
	public void setMileageId(Long mileageId) {
		this.mileageId = mileageId;
	}
	public Date getStartTime() {
		return startTime;
	}
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}
	public Date getEndTime() {
		return endTime;
	}
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}
    
}