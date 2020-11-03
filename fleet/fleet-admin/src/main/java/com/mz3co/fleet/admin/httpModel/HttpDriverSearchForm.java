package com.mz3co.fleet.admin.httpModel;

public class HttpDriverSearchForm {
	private String eCname;
	private String areaName;
	private String queryOption;
	private String timeStart;
	private String timeEnd;
	public String getQueryOption() {
		return queryOption;
	}
	public void setQueryOption(String queryOption) {
		this.queryOption = queryOption;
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
	public String geteCname() {
		return eCname;
	}
	public void seteCname(String eCname) {
		this.eCname = eCname;
	}
	public String getAreaName() {
		return areaName;
	}
	public void setAreaName(String areaName) {
		this.areaName = areaName;
	}
}
