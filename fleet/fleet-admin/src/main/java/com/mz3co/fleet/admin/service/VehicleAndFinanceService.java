package com.mz3co.fleet.admin.service;
import java.util.List;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.dataaccess.model.Vehicle;
public interface VehicleAndFinanceService 
{
	public List<EasyuiTreeNode> getTree(String id,String queryText,Vehicle vehicle );
}
