package com.mz3co.fleet.admin.httpModel;

public class HttpSubitemSearchForm {
	private String inExp;
	private String monthAccountId;
	private String happenDate;
	private String timeStart;
	private String timeEnd;
	private String businessType;	
	private String costName;
	public String getInExp() {
		return inExp;
	}
	public void setInExp(String inExp) {
		this.inExp = inExp;
	}
	public String getMonthAccountId() {
		return monthAccountId;
	}
	public void setMonthAccountId(String monthAccountId) {
		this.monthAccountId = monthAccountId;
	}
	public String getHappenDate() {
		return happenDate;
	}
	public void setHappenDate(String happenDate) {
		this.happenDate = happenDate;
	}
	public String getCostName() {
		return costName;
	}
	public void setCostName(String costName) {
		this.costName = costName;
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
	public String getBusinessType() {
		return businessType;
	}
	public void setBusinessType(String businessType) {
		this.businessType = businessType;
	}
	
}
