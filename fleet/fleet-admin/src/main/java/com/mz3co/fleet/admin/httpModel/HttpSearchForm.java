package com.mz3co.fleet.admin.httpModel;

public class HttpSearchForm {
    private String queryOption;
    private String timeQueryOption;
    private String queryText;
    private String startTime;
    private String timeStart;
    private String timeEnd;
    private String businessType;
    private String businessId;//费用录入中按照业务id（总单的id）查询
    
    
    public String getQueryOption() {
        return queryOption;
    }
    public void setQueryOption(String queryOption) {
        this.queryOption = queryOption;
    }
    public String getTimeQueryOption() {
        return timeQueryOption;
    }
    public void setTimeQueryOption(String timeQueryOption) {
        this.timeQueryOption = timeQueryOption;
    }
    public String getQueryText() {
        return queryText;
    }
    public void setQueryText(String queryText) {
        this.queryText = queryText;
    }
    public String getStartTime() {
        return startTime;
    }
    public void setStartTime(String startTime) {
        this.startTime = startTime;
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
    @Override
    public String toString() {
        return "HttpSearchForm [queryOption=" + queryOption
                + ", timeQueryOption=" + timeQueryOption + ", queryText="
                + queryText + ", startTime=" + startTime + ", timeStart="
                + timeStart + ", timeEnd=" + timeEnd + ", businessType="
                + businessType + "]";
    }
	public String getBusinessId() {
		return businessId;
	}
	public void setBusinessId(String businessId) {
		this.businessId = businessId;
	}
}
