package com.ezhen.fleet.gwms.utils;


public class HttpTransportTaskSearchForm {

	private String selectTime;
	
    private String queryOption; 
    
    private String timeQueryOption;

	private String queryText;

	private String receiveTime;
	
	private String loadTime; 
	
	private String startTime;
	
	private String timeStart; 
	
	private String timeEnd;

	private String invStatus;

	public String getInvStatus () {
		return invStatus;
	}

	public void setInvStatus ( String invStatus ) {
		this.invStatus = invStatus;
	}

	public String getTimeQueryOption() {
        return timeQueryOption;
    }

    public void setTimeQueryOption(String timeQueryOption) {
        this.timeQueryOption = timeQueryOption;
    }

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

	public String getLoadTime() {
		return loadTime;
	}

	public void setLoadTime(String loadTime) {
		this.loadTime = loadTime;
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

	public String getSelectTime() {
		return selectTime;
	}

	public void setSelectTime(String selectTime) {
		this.selectTime = selectTime;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getReceiveTime () {
		return receiveTime;
	}

	public void setReceiveTime ( String receiveTime ) {
		this.receiveTime = receiveTime;
	}



}
