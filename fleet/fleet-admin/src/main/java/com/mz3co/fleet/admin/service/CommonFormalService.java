package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.mz3co.fleet.admin.httpModel.HttpSearchForm;

public interface CommonFormalService<T> {
    boolean insert(T t, String employeeName);
    
    void insertAndCosts(T t);
    
    T insertNull(String employeeName,String businessType);
    
    T delete(T t);

    boolean update(List<T> t, String employeeName) ;
    
    boolean update(T t, String employeeName);
    
    public Map<String,Object> getByPage(HttpSearchForm httpSearchForm, Integer pageSize, Integer pageNow);
    
    T getByPrimaryKey(BigDecimal id);
}
