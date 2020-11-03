package com.mz3co.business.service.impl;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.business.service.TrackingLogService;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.util.TrackingLogCode;


@Service
public class TrackingLogServiceImpl implements TrackingLogService{
	
	@Autowired
	TrackingLogMapper trackingLogMapper;
	
	public boolean insertTrackLog(TrackingLog trackingLog) {

//		 = new TrackingLog();

		//
		trackingLog.setBusinessId(trackingLog.getBusinessId());
		//
		trackingLog.setType(TrackingLogCode.TYPE[0]);
		//
		trackingLog.setEmployeeName(trackingLog.getEmployeeName());
		//
		trackingLog.setOprate(trackingLog.getOprate());
		//
		trackingLog.setStatus(trackingLog.getStatus());

		trackingLog.setTime(new Date());

		if (trackingLogMapper.insert(trackingLog) != 1)
			return false;

		return true;
	}

}
