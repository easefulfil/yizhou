package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;


import com.mz3co.fleet.dataaccess.model.VanCosts;

public interface VanCostsService {


	public VanCosts insert(VanCosts vancosts);
	

	public VanCosts update(VanCosts vancosts);
	

	public VanCosts delete(VanCosts vancosts);
	

	public List<VanCosts> getCostsByBusinessId(BigDecimal businessId);
	
	public VanCosts getByPrimaryKey(BigDecimal id);
}
