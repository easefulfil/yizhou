package com.mz3co.fleet.admin.service;

import java.util.List;
import java.util.Map;

import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.dataaccess.model.VehicleGps;

public interface VehicleGpsService {
	public List<VehicleGps> list(String timeStart,String timeEnd);
	public List<Vehicle> list(String businessType,String vehicleNo,String status);
	public List<Map> mapProvinceAndCity();
}
