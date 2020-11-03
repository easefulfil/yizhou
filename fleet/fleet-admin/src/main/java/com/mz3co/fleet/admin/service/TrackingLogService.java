package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;

import com.mz3co.fleet.dataaccess.model.TrackingLog;

public interface TrackingLogService {
	public List<TrackingLog> getTracking(BigDecimal businessId,String type);
	public Boolean delete(BigDecimal businessId);
}
