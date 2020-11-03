package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.mz3co.fleet.dataaccess.model.Tracking;

public interface TrackingService {
	
//	public int insert_trackingInfo(BigDecimal businessId,String type,int oprate,BigDecimal employeeId,int status,String remark);
	
	public List<Tracking> getTracking(BigDecimal businessId);
	

}
