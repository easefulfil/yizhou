package com.mz3co.fleet.admin.httpModel;
/**
 * Created by liu on 2015/7/29.
 */
public class HttpFrozenVehicleSearchForm
{
	
	private String selectTime;
    private String queryOption;
    
    private String timeQueryOption;

    private String queryText;

    private String vehicleNo;

    private String clientName;

    private String loadTime;
    
    private String startTime;

    private String timeStart;

    private String timeEnd;
    
    private String businessId;

    
    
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

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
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

	public String getBusinessId() {
		return businessId;
	}

	public void setBusinessId(String businessId) {
		this.businessId = businessId;
	}



}
