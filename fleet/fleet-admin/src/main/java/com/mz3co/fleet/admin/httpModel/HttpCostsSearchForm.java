package com.mz3co.fleet.admin.httpModel;

public class HttpCostsSearchForm {
	private String queryOption;
	private String queryText;
	private String timeStart;
	private String timeEnd;
	private String inExp;//收付标记
	private String costName;//费用名称
	public String getQueryOption() {
		return queryOption;
	}
	public void setQueryOption(String queryOption) {
		this.queryOption = queryOption;
	}
	public String getQueryText() {
		return queryText;
	}
	public void setQueryText(String queryText) {
		this.queryText = queryText;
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
	public String getCostName() {
		return costName;
	}
	public void setCostName(String costName) {
		this.costName = costName;
	}
	public String getInExp() {
		return inExp;
	}
	public void setInExp(String inExp) {
		this.inExp = inExp;
	}
	
}
