package com.mike.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mike.dao.VehicleGpsMapper;
import com.mike.model.VehicleGps;
import com.mike.utils.Global;

@Service
public class VehicleGpsService {
	@Autowired
	VehicleGpsMapper vehicleGpsMapper;

	public void insertMap() {
//		Global.VehicleGpsMap.values();
		for (VehicleGps vehicleGps : Global.VehicleGpsMap.values()) {
			vehicleGpsMapper.insertSelective(vehicleGps);
		}
	}

	public void insert(VehicleGps gps) {
		vehicleGpsMapper.insertSelective(gps);
	}
}
