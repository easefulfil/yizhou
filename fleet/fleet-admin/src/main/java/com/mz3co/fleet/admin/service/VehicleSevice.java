package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.mz3co.fleet.admin.httpModel.HttpVehicleNoCombox;
import com.mz3co.fleet.admin.httpModel.HttpVehicleSearchForm;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.dataaccess.model.Vehicle;

public interface VehicleSevice extends InitResourcesService{
	
	public Vehicle delete(Vehicle vehicle);
	public Vehicle update(Vehicle vehicle);
	public Vehicle insert(Vehicle vehicle);
	public Vehicle getByPrimaryKey(BigDecimal Id);
	public List<EasyuiTreeNode> getTree(String id,Vehicle vehicle );
	public Map<String,Object> getVehicleByPage(HttpVehicleSearchForm vehicleSearchForm, Integer pageSize,Integer pageNow);
	public List<HttpVehicleNoCombox> getVehicleNoCombox(String vehicleType, String fleetName);
	
}
