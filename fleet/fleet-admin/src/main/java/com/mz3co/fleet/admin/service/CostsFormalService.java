package com.mz3co.fleet.admin.service;

import com.mz3co.fleet.dataaccess.model.CostsFormal;

import java.math.BigDecimal;
import java.util.List;

public interface CostsFormalService {

	/**
	 * insert a costs
	 * @param costs
	 * @return
	 */
	public CostsFormal insert(CostsFormal costs);
	
	/**
	 * update a costs
	 * @param costs
	 * @return
	 */
	public CostsFormal update(CostsFormal costs);
	
	/**
	 * delete a costs
	 * @param costs
	 * @return
	 */
	public CostsFormal delete(CostsFormal costs);
	/**
	 * 根据订单号查找费用
	 * @param businessId
	 * @return
	 */
	public List<CostsFormal> getCostsByBusinessId(BigDecimal businessId);
	
	public CostsFormal getByPrimaryKey(BigDecimal id);
}
