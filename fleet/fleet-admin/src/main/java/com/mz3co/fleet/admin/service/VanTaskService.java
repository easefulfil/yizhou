package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;


//import com.mz3co.fleet.dataaccess.model.ContainerCarry;
import com.mz3co.fleet.dataaccess.model.VanTask;

public interface VanTaskService {
	public VanTask getByPrimaryKey(BigDecimal id);

	public List<VanTask> getVanTaskByBusinessId(BigDecimal businessId);

	public boolean insert(VanTask vanTask);

	public boolean update(VanTask vanTask);

	public boolean delete(VanTask vanTask);

	void companyCal(BigDecimal id);
	
	String autoCalculateCost(BigDecimal ids[]);

}
