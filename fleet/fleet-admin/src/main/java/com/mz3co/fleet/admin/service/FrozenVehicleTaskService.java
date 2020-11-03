package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;

import com.mz3co.fleet.dataaccess.model.FrozenVehicleTask;
//import com.mz3co.fleet.dataaccess.model.ContainerCarry;

public interface FrozenVehicleTaskService {
	public FrozenVehicleTask getByPrimaryKey(BigDecimal id);

	public List<FrozenVehicleTask> getFrozenVehicleTaskByBusinessId(BigDecimal businessId);

	public boolean insert(FrozenVehicleTask frozenVehicleTask, String employeeName);

	public boolean update(FrozenVehicleTask frozenVehicleTask, String employeeName);

	public boolean delete(FrozenVehicleTask frozenVehicleTask);

}
