package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;



import com.mz3co.fleet.dataaccess.model.RepairAccessory;

public interface RepairAccessoryService {
	public Boolean insert(RepairAccessory repairAccessory);
	
	

	public Boolean update(RepairAccessory repairAccessory);
	
  //  public AccessoryOther getRepAccToAccOther(RepairAccessory repairAccessory,AccessoryOther accessoryOther);
	public RepairAccessory delete(RepairAccessory repairAccessory);
    
	//根据repId得到维修配件明细的记录
	public List<RepairAccessory>getByRepId(BigDecimal RepId);
	
	public RepairAccessory getByPrimaryKey(BigDecimal Id);

	public Map<String, Object> getRepairAccessoryByPage(
			RepairAccessory repairAccessory, Integer pageSize, Integer pageNow);
	
	
}
