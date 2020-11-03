package com.mz3co.business.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.business.service.VehicleSevice;
import com.mz3co.business.service.WinxinAccountService;
import com.mz3co.business.util.CommonUtil;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.dataaccess.model.VehicleExample;
import com.mz3co.fleet.dataaccess.model.VehicleExample.Criteria;


@Service(value = "vehicleService")
public class VehicleServiceImpl implements VehicleSevice {
	@Autowired
	private VehicleMapper vehicleMapper;
	
	@Autowired
	private WinxinAccountService winxinAccountService;


	@Override
	public boolean updateStatus(Map<String, String> requestMap) {
		// TODO Auto-generated method stub

		String openId = requestMap.get("FromUserName");
		String eventKey = requestMap.get("EventKey");
		Long createtime = Long.valueOf(requestMap.get("CreateTime"));
		Date date = new Date(createtime*1000);
		
		Integer key = 0;
		//key 中获取菜单的序号,比如11,12,依次返回的是1,2
		if(eventKey == null)
			return false;
		else
		  key = Integer.parseInt( eventKey.substring(1, 2));

		String phone = winxinAccountService.getPhoneByWXOpenId(openId);
		
		if("".equals(phone) )
			return false;

		Vehicle vehicle = new Vehicle();
		VehicleExample example = new VehicleExample();
		Criteria criteria = example.createCriteria();
		
		criteria.andDriverTelEqualTo(phone);
		
		List<Vehicle> list = vehicleMapper.selectByExample(example);
		if(list.size() > 0) vehicle.setId(list.get(0).getId());
		else return false;
		vehicle.setStatus(CommonUtil.VEHICLE_STATUS[key -1]);
		//
		Vehicle v = vehicleMapper.selectByPrimaryKey(vehicle.getId());
    	if((v.getStatus()!= null && !(v.getStatus().equals(vehicle.getStatus())))||(v.getStatus() == null && vehicle.getStatus() != null)){
    		vehicle.setStatusEdittime(new Date());
    	}
		return vehicleMapper.updateByExampleSelective(vehicle, example) == 1?true:false;
	}

}
