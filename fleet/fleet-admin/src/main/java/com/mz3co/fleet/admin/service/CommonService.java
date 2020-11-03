package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;

import com.mz3co.fleet.admin.httpModel.HttpSearchForm;

/**
 * @author Best_
 * 2015年11月27日 上午10:57:44
 */
public interface CommonService<T> {
    
    public boolean insert(T t,String employeeName);
    
    public T insertNull(String employeeName,String businessType);
    
    public boolean update(T t,String employeeName);
    
    public boolean update(T t, String employeeName, boolean isReject);
    
    public boolean update2(T t, String employeeName);
    
    public boolean updateOfCheckBy(String id,String employeeName);
    
    public boolean delete(T t);
    
    public boolean delete(List<String> ids);
    
    public Map<String,Object> getByPage(HttpSearchForm httpSearchForm, Integer pageSize, Integer pageNow);
    
    public T getByPrimaryKey(BigDecimal id);
    
    public Map<String,Integer> auditCheck(String option, String businessType);
    
    public T getByBusinessKey(BigDecimal businessId);

    public BigDecimal convertIdtoBusinessId(BigDecimal id);
    
    public JSONArray getCosts(String businessIds);
    
    public boolean isCostChecked(String businessId);
    
    public String autoCalculateCost(BigDecimal ids[]);
    
  
    
}
