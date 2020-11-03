package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;

import com.mz3co.fleet.admin.httpModel.HttpCostsSearchForm;
import com.mz3co.fleet.dataaccess.model.Costs;

public interface CostsService {

	/**
	 * insert a costs
	 * @param costs
	 * @return
	 */
	public Costs insert(Costs costs ,String employeeName);

    /**
     * insert a list of costs
     * @param costs
     * @return
     */
    public void insert(List<Costs> costs,String employeeName);
	
	/**
	 * update a costs
	 * @param costs
	 * @return
	 */
	public Costs update(Costs costs,String employeeName);

    /**
     * update a list of costs
     * @param costs
     * @return
     */
    public void update(List<Costs> costs,String employeeName);
	
	/**
	 * delete a costs
	 * @param costs
	 * @return
	 */
	public Costs delete(Costs costs,String employeeName);
	
	public Costs delete(Costs costs, String employeeName, boolean flag);
	
	/**
	 * ��ݶ����Ų��ҷ���
	 * @param businessId
	 * @return
	 */
	public Map<String, Object> getCostsByBusinessId(BigDecimal businessId,String businessType, String isFormal,
                                            List<BigDecimal> vehicleIds,Long contactId,
                                            Date timeStart, Date timeEnd,
                                            Integer pageSize, Integer pageNow);

	public Costs getByPrimaryKey(BigDecimal id);
	

	


    boolean delete(BigDecimal id,String employeeName);
    
    JSONArray getCostsByBusinessIds(String businessIds);
    
    boolean isCostChecked(String businessId);
    
    void insertOrUpdateCosts(Costs cost,String employeeName);

	public Map<String, Object> getVanByPage(
			HttpCostsSearchForm costsSearchForm, Integer pageSize,
			Integer pageNow);

	
}
