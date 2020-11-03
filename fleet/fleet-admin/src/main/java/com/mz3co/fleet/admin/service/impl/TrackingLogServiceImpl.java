package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import oracle.sql.TIMESTAMP;

import com.mz3co.fleet.admin.service.TrackingLogService;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.TrackingLogExample;
import com.mz3co.fleet.dataaccess.model.TrackingLogExample.Criteria;
import com.mz3co.fleet.util.TrackingLogCode;

@Service
public class TrackingLogServiceImpl implements TrackingLogService {

	@Autowired
	private TrackingLogMapper trackingLogMapper;

	@Override
	public List<TrackingLog> getTracking(BigDecimal businessId, String type) {
		TrackingLogExample example = new TrackingLogExample();
		Criteria criteria = example.createCriteria();
		criteria.andBusinessIdEqualTo(businessId);
		if(type.contains("formal")){
			//criteria.andTagNotEqualTo(TrackingLogCode.TAG[0]);
		}else{
			criteria.andTagNotEqualTo(TrackingLogCode.TAG[1]);
		}
		List<TrackingLog> listT = trackingLogMapper.selectByExample(example);
		for (TrackingLog t : listT) {
			TIMESTAMP ts = (TIMESTAMP) t.getTime();
			try {
				Date theDate = ts.dateValue();
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				t.setTime(sdf.format(theDate));
			} catch (SQLException e) {

			}
		}
		return listT;
	}

	@Override
	public Boolean delete(BigDecimal businessId) {
		TrackingLogExample example = new TrackingLogExample();
		Criteria criteria = example.createCriteria();
		criteria.andBusinessIdEqualTo(businessId);
		trackingLogMapper.deleteByExample(example);
		return true;
	}

}
