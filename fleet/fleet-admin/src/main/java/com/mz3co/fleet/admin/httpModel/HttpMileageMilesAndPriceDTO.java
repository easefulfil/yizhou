package com.mz3co.fleet.admin.httpModel;


public class HttpMileageMilesAndPriceDTO {
    private Long contactId;
    private Long businessId;
    private Long vehicleId;
    private String businessType;
    private Short isFormal;
    private Long formalId;
	private String rowIndex;
	private String startAddr;
	private String endAddr;
	private String vehicleType;
	private String scatterOrTray;
	private String startTime;
	private String pieceCount;
	private String isPin;
//	String mileageDetails = "[{miles:'" + miles + "',price:'" + price
//			+ "',weightCalcualte:'" + weightCalcualte
//			+ "',priceFinal:'" + priceFinal + "'}]";
	private String miles;
	private String price;
	private String weightCalculate;
	private String priceFinal;
	
	private HttpReturnWeightAndPrice httpReturnWeightAndPrice;
	
	public Long getBusinessId() {
		return businessId;
	}
	public void setBusinessId(Long businessId) {
		this.businessId = businessId;
	}
	public Long getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
	}
	public String getBusinessType() {
		return businessType;
	}
	public void setBusinessType(String businessType) {
		this.businessType = businessType;
	}
	public Short getIsFormal() {
		return isFormal;
	}
	public void setIsFormal(Short isFormal) {
		this.isFormal = isFormal;
	}
	public Long getFormalId() {
		return formalId;
	}
	public void setFormalId(Long formalId) {
		this.formalId = formalId;
	}
	public Long getContactId() {
        return contactId;
    }
    public void setContactId(Long contactId) {
        this.contactId = contactId;
    }
    public String getRowIndex() {
		return rowIndex;
	}
	public void setRowIndex(String rowIndex) {
		this.rowIndex = rowIndex;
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
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	public String getScatterOrTray() {
		return scatterOrTray;
	}
	public void setScatterOrTray(String scatterOrTray) {
		this.scatterOrTray = scatterOrTray;
	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
	public String getPieceCount() {
		return pieceCount;
	}
	public void setPieceCount(String pieceCount) {
		this.pieceCount = pieceCount;
	}
	
	public String getMiles() {
		return miles;
	}
	public void setMiles(String miles) {
		this.miles = miles;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getWeightCalculate() {
		return weightCalculate;
	}
	public void setWeightCalculate(String weightCalculate) {
		this.weightCalculate = weightCalculate;
	}
	public String getPriceFinal() {
		return priceFinal;
	}
	public void setPriceFinal(String priceFinal) {
		this.priceFinal = priceFinal;
	}
	public HttpReturnWeightAndPrice getHttpReturnWeightAndPrice() {
		return httpReturnWeightAndPrice;
	}
	public void setHttpReturnWeightAndPrice(
			HttpReturnWeightAndPrice httpReturnWeightAndPrice) {
		this.httpReturnWeightAndPrice = httpReturnWeightAndPrice;
	}
	public String getIsPin() {
		return isPin;
	}
	public void setIsPin(String isPin) {
		this.isPin = isPin;
	}
	@Override
	public String toString() {
		return "HttpMileageMilesAndPriceDTO [rowIndex=" + rowIndex
				+ ", startAddr=" + startAddr + ", endAddr=" + endAddr
				+ ", vehicleType=" + vehicleType + ", scatterOrTray="
				+ scatterOrTray + ", startTime=" + startTime + ", pieceCount="
				+ pieceCount + ", isPin=" + isPin + ", miles=" + miles
				+ ", price=" + price + ", weightCalculate=" + weightCalculate
				+ ", priceFinal=" + priceFinal + ", httpReturnWeightAndPrice="
				+ httpReturnWeightAndPrice + "]";
	}
}
