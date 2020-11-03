package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.dataaccess.model.Repair;
import com.mz3co.fleet.dataaccess.model.Vehicle;

public interface RepairService {
  public Boolean insert(Repair repair);
  public Repair delete(Repair repair);
  public Repair  getByPrimaryKey( BigDecimal Id);
  public Boolean update(Repair repair);
  public Map<String ,Object> getRepairByPage(Repair repair,Integer pageSize,Integer pageNow,String vehicleNos);
}
