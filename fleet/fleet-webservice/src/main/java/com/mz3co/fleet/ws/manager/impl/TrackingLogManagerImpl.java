package com.mz3co.fleet.ws.manager.impl;

import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.util.TrackingLogCode;
import com.mz3co.fleet.ws.manager.TrackingLogManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;


@Service
public class TrackingLogManagerImpl implements TrackingLogManager{
	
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

		if (trackingLogMapper.insertSelective(trackingLog) != 1)
			return false;

		return true;
	}

}
