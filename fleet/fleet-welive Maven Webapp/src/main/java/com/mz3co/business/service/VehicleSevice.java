package com.mz3co.business.service;

import java.util.Map;

public interface VehicleSevice {
	
//	public Vehicle delete(Vehicle vehicle);
//	public Vehicle update(Vehicle vehicle);
//	public Vehicle insert(Vehicle vehicle);
//	public Vehicle getByPrimaryKey(BigDecimal Id);
//	public Map<String,Object> getVehicleByPage(Vehicle vehicle, Integer pageSize,Integer pageNow);
	
	//for winxin    coreSrvice 
	public boolean  updateStatus(Map<String, String> requestMap);
	
}
