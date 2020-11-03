package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import oracle.sql.TIMESTAMP;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.TrackingService;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingMapper;
import com.mz3co.fleet.dataaccess.model.Tracking;
import com.mz3co.fleet.dataaccess.model.TrackingExample;
import com.mz3co.fleet.dataaccess.model.TrackingExample.Criteria;

@Service
public class TrackingServiceImpl implements TrackingService {

	@Autowired
	private TrackingMapper trackingMapper;
	
//	@Override
//	public int insert_trackingInfo(BigDecimal businessId,String type,int oprate,BigDecimal employeeId,int status,String remark) {
//		// TODO Auto-generated method stub
//		if(type==null)
//			return 0;
//		Tracking record=new Tracking();
//		record.setBusinessId(businessId);
//		record.setEmployeeId(employeeId);
//		record.setOprate(new BigDecimal(oprate));
//		record.setRemark(remark);
//		record.setStatus(new BigDecimal(status));
//		record.setTime(new Date());
//		record.setType(type);
//		return trackingMapper.insertSelective(record);
//	}

	@Override
	public List<Tracking> getTracking(BigDecimal businessId) {
		// TODO Auto-generated method stub
		TrackingExample example = new TrackingExample();
		Criteria criteria = example.createCriteria(); 
		criteria.andBusinessIdEqualTo(businessId);
		List<Tracking> listT=trackingMapper.selectByExample(example);
		for(Tracking t:listT){
			TIMESTAMP ts=(TIMESTAMP) t.getTime();
			try{
				Date theDate =ts.dateValue();
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				t.setTime(sdf.format(theDate));
			}catch(SQLException e){
				
			}
		}
		return listT;
	}
	
	

	

}
